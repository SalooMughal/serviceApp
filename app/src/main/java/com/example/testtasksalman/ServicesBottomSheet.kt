package com.example.testtasksalman

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class ServicesBottomSheet(
    private val selectedServiceId: Int?,
    private val onServiceSelected: (Service) -> Unit
) : BottomSheetDialogFragment() {

    private lateinit var servicesAdapter: ServicesAdapter
    private lateinit var searchInput: EditText
    private lateinit var btnDone: TextView
    private var tempSelectedService: Service? = null

    private val servicesList = listOf(
        Service(1, "Netflix", R.drawable.ic_service_netflix, "$15"),
        Service(2, "Hulu", R.drawable.ic_service_hulu, "$8"),
        Service(3, "Spotify", R.drawable.ic_service_spotify, "$10"),
        Service(4, "PlayStation+", R.drawable.ic_service_playstation, "$10"),
        Service(5, "Paramount+", R.drawable.ic_service_paramount, "$5"),
        Service(6, "YouTube Music", R.drawable.ic_service_youtube_music, "$10")
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.bottom_sheet_services, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        searchInput = view.findViewById(R.id.searchInput)
        btnDone = view.findViewById(R.id.btnDone)
        val recyclerView: RecyclerView = view.findViewById(R.id.servicesRecyclerView)

        // Find currently selected service if any
        tempSelectedService = servicesList.find { it.id == selectedServiceId }

        // Setup RecyclerView
        servicesAdapter = ServicesAdapter(servicesList, selectedServiceId) { service ->
            tempSelectedService = service
        }
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = servicesAdapter

        // Setup search
        searchInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                servicesAdapter.filter(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Done button
        btnDone.setOnClickListener {
            tempSelectedService?.let { service ->
                onServiceSelected(service)
            }
            dismiss()
        }
    }
}

