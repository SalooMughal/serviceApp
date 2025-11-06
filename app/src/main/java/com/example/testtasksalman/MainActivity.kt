package com.example.testtasksalman

import android.app.DatePickerDialog
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.testtasksalman.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private var selectedService: Service? = null
    private var selectedCategory: Category? = null
    private var selectedFrequency: Frequency? = null
    private var selectedDate: Calendar = Calendar.getInstance()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Set defaults
        selectedCategory = Category(1, "Subscription", R.drawable.ic_category_subscription, true)
        selectedFrequency = Frequency(1, "Weekly")
        
        // Set default date to current date
        updateDateDisplay()
        
        // Set up click listeners
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        binding.btnClose.setOnClickListener {
            // Handle close action
            finish()
        }
        
        binding.btnSave.setOnClickListener {
            // Handle save action
            // TODO: Implement save subscription functionality
            if (selectedService != null) {
                // Save subscription logic here
                finish()
            }
        }
        
        binding.switchActive.setOnCheckedChangeListener { _, isChecked ->
            // Handle active toggle
            // TODO: Update subscription active status
        }
        
        // Service selection card click
        binding.root.findViewById<androidx.cardview.widget.CardView>(R.id.serviceSelectionCard)?.setOnClickListener {
            showServicesBottomSheet()
        }
        
        // Also make the add service icon clickable
        binding.imgAddService.setOnClickListener {
            showServicesBottomSheet()
        }
        
        // Category field click - find the category row and make it clickable
        binding.root.findViewById<android.widget.LinearLayout>(R.id.categoryRow)?.setOnClickListener {
            showCategoryBottomSheet()
        }
        
        // Frequency field click
        binding.root.findViewById<android.widget.LinearLayout>(R.id.frequencyRow)?.setOnClickListener {
            showFrequencyBottomSheet()
        }
        
        // Start Date field click
        binding.root.findViewById<android.widget.LinearLayout>(R.id.startDateRow)?.setOnClickListener {
            showDatePicker()
        }
    }
    
    private fun showServicesBottomSheet() {
        val bottomSheet = ServicesBottomSheet(selectedService?.id) { service ->
            selectedService = service
            updateUIWithService(service)
        }
        bottomSheet.show(supportFragmentManager, "ServicesBottomSheet")
    }
    
    private fun showCategoryBottomSheet() {
        val bottomSheet = CategoryBottomSheet(selectedCategory?.id ?: 1) { category ->
            selectedCategory = category
            updateUIWithCategory(category)
        }
        bottomSheet.show(supportFragmentManager, "CategoryBottomSheet")
    }
    
    private fun updateUIWithService(service: Service) {
        // Update the service icon
        binding.imgAddService.setImageResource(service.iconRes)
        
        // Update service name and amount in the top card
        binding.txtServiceName.text = service.name
        binding.txtServiceAmount.text = service.defaultPrice
        
        // Update name field
        binding.txtNameValue.text = service.name
        
        // Update amount field
        binding.txtAmountValue.text = service.defaultPrice
        
        // Enable save button
        binding.btnSave.isEnabled = true
        binding.btnSave.setTextColor(getColor(android.R.color.holo_blue_dark))
    }
    
    private fun updateUIWithCategory(category: Category) {
        // Update category value in the form
        binding.txtCategoryValue.text = category.name
    }
    
    private fun showFrequencyBottomSheet() {
        val bottomSheet = FrequencyBottomSheet(selectedFrequency?.id ?: 1) { frequency ->
            selectedFrequency = frequency
            updateUIWithFrequency(frequency)
        }
        bottomSheet.show(supportFragmentManager, "FrequencyBottomSheet")
    }
    
    private fun updateUIWithFrequency(frequency: Frequency) {
        // Update frequency value in the form
        binding.txtFrequencyValue.text = frequency.name
    }
    
    private fun showDatePicker() {
        val year = selectedDate.get(Calendar.YEAR)
        val month = selectedDate.get(Calendar.MONTH)
        val day = selectedDate.get(Calendar.DAY_OF_MONTH)
        
        val datePickerDialog = DatePickerDialog(
            this,
            { _, selectedYear, selectedMonth, selectedDay ->
                selectedDate.set(selectedYear, selectedMonth, selectedDay)
                updateDateDisplay()
            },
            year,
            month,
            day
        )
        
        datePickerDialog.show()
    }
    
    private fun updateDateDisplay() {
        val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        binding.txtStartDateValue.text = dateFormat.format(selectedDate.time)
    }
}

