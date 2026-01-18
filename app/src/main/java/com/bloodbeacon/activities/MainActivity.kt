package com.bloodbeacon.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bloodbeacon.R
import com.bloodbeacon.fragments.FindBloodFragment
import com.bloodbeacon.fragments.HomeFragment
import com.bloodbeacon.fragments.RequestBloodFragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.bloodbeacon.utils.SessionManager
import com.bloodbeacon.fragments.LoginFragment
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.widget.Toolbar



class MainActivity : AppCompatActivity() {
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.top_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_logout -> {
                val sessionManager = SessionManager(this)
                sessionManager.logout()

                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, LoginFragment())
                    .commit()

                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        // Default fragment
        val sessionManager = SessionManager(this)

        if (savedInstanceState == null) {
            if (sessionManager.isLoggedIn()) {
                loadFragment(HomeFragment())
            } else {
                loadFragment(LoginFragment())
            }
        }


        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> loadFragment(HomeFragment())
                R.id.nav_find -> loadFragment(FindBloodFragment())
                R.id.nav_request -> loadFragment(RequestBloodFragment())
            }
            true
        }

    }

    private fun loadFragment(fragment: androidx.fragment.app.Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}

//Email: test@gmail.com
//Password: 123456