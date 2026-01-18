package com.bloodbeacon.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.bloodbeacon.R
import com.bloodbeacon.network.RetrofitClient
import com.bloodbeacon.network.model.RequestBloodBody
import kotlinx.coroutines.launch

class RequestBloodFragment : Fragment(R.layout.fragment_request_blood) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etBloodType = view.findViewById<EditText>(R.id.etBloodType)
        val etQuantity = view.findViewById<EditText>(R.id.etQuantity)
        val etUrgency = view.findViewById<EditText>(R.id.etUrgency)
        val etHospital = view.findViewById<EditText>(R.id.etHospital)
        val btnSubmit = view.findViewById<Button>(R.id.btnSubmitRequest)

        btnSubmit.setOnClickListener {

            val request = RequestBloodBody(
                bloodType = etBloodType.text.toString(),
                quantity = etQuantity.text.toString().toInt(),
                urgency = etUrgency.text.toString(),
                location = etHospital.text.toString()
            )

            lifecycleScope.launch {
                try {
                    val response = RetrofitClient.api.requestBlood(request)

                    if (response.isSuccessful && response.body()?.success == true) {
                        Toast.makeText(
                            requireContext(),
                            "Blood request submitted",
                            Toast.LENGTH_LONG
                        ).show()
                    } else {
                        Toast.makeText(
                            requireContext(),
                            "Failed to submit request",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } catch (e: Exception) {
                    Toast.makeText(
                        requireContext(),
                        "Server error: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}
