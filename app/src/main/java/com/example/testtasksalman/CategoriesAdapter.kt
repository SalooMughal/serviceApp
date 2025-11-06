package com.example.testtasksalman

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CategoriesAdapter(
    private val categories: List<Category>,
    private var selectedCategoryId: Int,
    private val onCategoryClick: (Category) -> Unit
) : RecyclerView.Adapter<CategoriesAdapter.CategoryViewHolder>() {

    inner class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val categoryIcon: ImageView = itemView.findViewById(R.id.categoryIcon)
        val categoryName: TextView = itemView.findViewById(R.id.categoryName)
        val checkmarkIcon: ImageView = itemView.findViewById(R.id.checkmarkIcon)
        val divider: View = itemView.findViewById(R.id.divider)
        val dottedDivider: View = itemView.findViewById(R.id.dottedDivider)

        fun bind(category: Category, position: Int) {
            categoryIcon.setImageResource(category.iconRes)
            categoryName.text = category.name
            
            // Show checkmark if selected
            checkmarkIcon.visibility = if (category.id == selectedCategoryId) {
                View.VISIBLE
            } else {
                View.GONE
            }
            
            // Show dotted divider after "Utility" (position 1)
            if (position == 1) {
                divider.visibility = View.GONE
                dottedDivider.visibility = View.VISIBLE
            } else {
                divider.visibility = View.VISIBLE
                dottedDivider.visibility = View.GONE
            }
            
            itemView.setOnClickListener {
                val previousSelectedId = selectedCategoryId
                selectedCategoryId = category.id
                
                // Notify changes for previous and new selection
                categories.indexOfFirst { it.id == previousSelectedId }.let { prevIndex ->
                    if (prevIndex != -1) notifyItemChanged(prevIndex)
                }
                notifyItemChanged(position)
                
                onCategoryClick(category)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(categories[position], position)
    }

    override fun getItemCount(): Int = categories.size
}

