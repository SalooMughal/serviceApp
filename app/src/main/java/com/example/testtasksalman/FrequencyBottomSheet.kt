package com.example.testtasksalman

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class FrequencyBottomSheet(
    private val selectedFrequencyId: Int = 1,
    private val onFrequencySelected: (Frequency) -> Unit
) : BottomSheetDialogFragment() {

    private lateinit var frequencyAdapter: FrequencyAdapter
    private lateinit var btnDone: TextView

    private val frequenciesList = listOf(
        Frequency(1, "Weekly"),
        Frequency(2, "Monthly"),
        Frequency(3, "Yearly")
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.bottom_sheet_frequency, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        btnDone = view.findViewById(R.id.btnFrequencyDone)
        val recyclerView: RecyclerView = view.findViewById(R.id.frequencyRecyclerView)

        // Setup RecyclerView
        frequencyAdapter = FrequencyAdapter(frequenciesList, selectedFrequencyId) { frequency ->
            onFrequencySelected(frequency)
        }
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = frequencyAdapter

        // Done button
        btnDone.setOnClickListener {
            dismiss()
        }
    }
}

