package com.example.apptaypejhoseph.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.apptaypejhoseph.R
import com.example.apptaypejhoseph.databinding.ActivityMainBinding
import com.example.apptaypejhoseph.ui.fragment.FotosFragment
import com.example.apptaypejhoseph.ui.fragment.PerfilFragment


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, PerfilFragment())
            .commit()

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_fotos -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, FotosFragment())
                        .commit()
                    true
                }

                R.id.nav_perfil -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, PerfilFragment())
                        .commit()
                    true
                }

                else -> false
            }
        }
    }
}