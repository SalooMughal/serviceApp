package com.example.testtasksalman

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class CategoryBottomSheet(
    private val selectedCategoryId: Int = 1,
    private val onCategorySelected: (Category) -> Unit
) : BottomSheetDialogFragment() {

    private lateinit var categoriesAdapter: CategoriesAdapter
    private lateinit var btnDone: TextView

    private val categoriesList = listOf(
        Category(1, "Subscription", R.drawable.ic_category_subscription, isDefault = true),
        Category(2, "Utility", R.drawable.ic_category_utility),
        Category(3, "Card Payment", R.drawable.ic_category_card),
        Category(4, "Loan", R.drawable.ic_category_loan),
        Category(5, "Rent", R.drawable.ic_category_rent)
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.bottom_sheet_category, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        btnDone = view.findViewById(R.id.btnCategoryDone)
        val recyclerView: RecyclerView = view.findViewById(R.id.categoriesRecyclerView)

        // Setup RecyclerView
        categoriesAdapter = CategoriesAdapter(categoriesList, selectedCategoryId) { category ->
            onCategorySelected(category)
        }
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = categoriesAdapter

        // Done button
        btnDone.setOnClickListener {
            dismiss()
        }
    }
}

