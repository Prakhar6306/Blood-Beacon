package com.bloodbeacon.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import com.bloodbeacon.R
import com.bloodbeacon.fragments.FindBloodFragment
import com.bloodbeacon.fragments.RequestBloodFragment


class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnFindBlood = view.findViewById<Button>(R.id.btnFindBlood)

        btnFindBlood.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, FindBloodFragment())
                .addToBackStack(null)
                .commit()
        }
        val btnRequestBlood = view.findViewById<Button>(R.id.btnRequestBlood)

        btnRequestBlood.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, RequestBloodFragment())
                .addToBackStack(null)
                .commit()
        }

    }
}
