package com.bloodbeacon.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.bloodbeacon.R
import com.bloodbeacon.fragments.HomeFragment
import com.bloodbeacon.utils.SessionManager
import androidx.lifecycle.lifecycleScope
import com.bloodbeacon.network.RetrofitClient
import com.bloodbeacon.network.model.LoginRequest
import kotlinx.coroutines.launch
import android.util.Log



class LoginFragment : Fragment(R.layout.fragment_login) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sessionManager = SessionManager(requireContext())
        val etEmail = view.findViewById<EditText>(R.id.etEmail)
        val etPassword = view.findViewById<EditText>(R.id.etPassword)
        val btnLogin = view.findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {

                try {
                    val response = RetrofitClient.api.login(
                        LoginRequest(email, password)
                    )

                    if (response.isSuccessful && response.body()?.success == true) {

                        Log.d("LOGIN_TEST", "Login success: ${response.body()}")

                        Toast.makeText(
                            requireContext(),
                            "Login Successful",
                            Toast.LENGTH_SHORT
                        ).show()

                        // Navigate to Home
                        parentFragmentManager.beginTransaction()
                            .replace(R.id.fragment_container, HomeFragment())
                            .commit()

                    } else {
                        Toast.makeText(
                            requireContext(),
                            "Invalid credentials",
                            Toast.LENGTH_SHORT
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
