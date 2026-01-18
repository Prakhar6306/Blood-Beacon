package com.bloodbeacon.fragments

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.bloodbeacon.R

class FindBloodFragment : Fragment(R.layout.fragment_find_blood) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val spinner = view.findViewById<Spinner>(R.id.spBloodGroup)
        val btnSearch = view.findViewById<Button>(R.id.btnSearch)

        val bloodGroups = arrayOf("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")

        spinner.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            bloodGroups
        )

        btnSearch.setOnClickListener {
            val selectedGroup = spinner.selectedItem.toString()
            Toast.makeText(
                requireContext(),
                "Searching blood group: $selectedGroup",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
