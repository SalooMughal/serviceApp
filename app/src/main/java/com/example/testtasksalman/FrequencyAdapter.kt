package com.example.testtasksalman

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FrequencyAdapter(
    private val frequencies: List<Frequency>,
    private var selectedFrequencyId: Int,
    private val onFrequencyClick: (Frequency) -> Unit
) : RecyclerView.Adapter<FrequencyAdapter.FrequencyViewHolder>() {

    inner class FrequencyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val frequencyName: TextView = itemView.findViewById(R.id.frequencyName)
        val checkmark: ImageView = itemView.findViewById(R.id.frequencyCheckmark)
        val divider: View = itemView.findViewById(R.id.frequencyDivider)

        fun bind(frequency: Frequency, position: Int) {
            frequencyName.text = frequency.name
            
            // Show checkmark if selected
            checkmark.visibility = if (frequency.id == selectedFrequencyId) {
                View.VISIBLE
            } else {
                View.GONE
            }
            
            // Hide divider for last item
            if (position == frequencies.size - 1) {
                divider.visibility = View.GONE
            } else {
                divider.visibility = View.VISIBLE
            }
            
            itemView.setOnClickListener {
                val previousSelectedId = selectedFrequencyId
                selectedFrequencyId = frequency.id
                
                // Notify changes for previous and new selection
                frequencies.indexOfFirst { it.id == previousSelectedId }.let { prevIndex ->
                    if (prevIndex != -1) notifyItemChanged(prevIndex)
                }
                notifyItemChanged(position)
                
                onFrequencyClick(frequency)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FrequencyViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_frequency, parent, false)
        return FrequencyViewHolder(view)
    }

    override fun onBindViewHolder(holder: FrequencyViewHolder, position: Int) {
        holder.bind(frequencies[position], position)
    }

    override fun getItemCount(): Int = frequencies.size
}

