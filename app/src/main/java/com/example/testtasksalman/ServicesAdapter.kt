package com.example.testtasksalman

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ServicesAdapter(
    private var services: List<Service>,
    private var selectedServiceId: Int?,
    private val onServiceClick: (Service) -> Unit
) : RecyclerView.Adapter<ServicesAdapter.ServiceViewHolder>() {

    private var filteredServices: List<Service> = services

    inner class ServiceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val serviceIcon: ImageView = itemView.findViewById(R.id.serviceIcon)
        val serviceName: TextView = itemView.findViewById(R.id.serviceName)
        val checkmark: ImageView = itemView.findViewById(R.id.serviceCheckmark)

        fun bind(service: Service, position: Int) {
            serviceIcon.setImageResource(service.iconRes)
            serviceName.text = service.name
            
            // Show checkmark if selected
            checkmark.visibility = if (service.id == selectedServiceId) {
                View.VISIBLE
            } else {
                View.GONE
            }
            
            itemView.setOnClickListener {
                val previousSelectedId = selectedServiceId
                selectedServiceId = service.id
                
                // Notify changes for previous and new selection
                if (previousSelectedId != null) {
                    filteredServices.indexOfFirst { it.id == previousSelectedId }.let { prevIndex ->
                        if (prevIndex != -1) notifyItemChanged(prevIndex)
                    }
                }
                notifyItemChanged(position)
                
                onServiceClick(service)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServiceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_service, parent, false)
        return ServiceViewHolder(view)
    }

    override fun onBindViewHolder(holder: ServiceViewHolder, position: Int) {
        holder.bind(filteredServices[position], position)
    }

    override fun getItemCount(): Int = filteredServices.size

    fun filter(query: String) {
        filteredServices = if (query.isEmpty()) {
            services
        } else {
            services.filter { service ->
                service.name.contains(query, ignoreCase = true)
            }
        }
        notifyDataSetChanged()
    }
}

