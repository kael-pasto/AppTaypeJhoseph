package com.example.apptaypejhoseph.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.apptaypejhoseph.R
import com.example.apptaypejhoseph.databinding.ActivityLoginBinding
import com.example.apptaypejhoseph.db.PacienteRoomDatabase
import com.example.apptaypejhoseph.db.entity.PacienteEntity
import com.example.apptaypejhoseph.util.AppMensaje
import com.example.apptaypejhoseph.util.TipoMensaje


class LoginActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityLoginBinding

    private val listaPacientes = listOf(
        PacienteEntity("P001", "pass1", "García Juan", "987654321"),
        PacienteEntity("P002", "pass2", "Pérez María", "912345678"),
        PacienteEntity("P003", "pass3", "López Carlos", "956781234")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        binding.btnLogin.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        validarLogin()
    }

    private fun validarLogin() {
        val cod = binding.etCodpaciente.text.toString().trim()
        val pass = binding.etPassword.text.toString().trim()

        if (cod.isEmpty()) {
            binding.etCodpaciente.requestFocus()
            AppMensaje.enviarMensaje(
                binding.root,
                "Ingrese su código de paciente",
                TipoMensaje.ERROR
            )
            return
        }

        if (pass.isEmpty()) {
            binding.etPassword.requestFocus()
            AppMensaje.enviarMensaje(
                binding.root,
                "Ingrese su password",
                TipoMensaje.ERROR
            )
            return
        }

        val encontrado = listaPacientes.find {
            it.codpaciente == cod && it.password == pass
        }

        if (encontrado != null) {
            Thread {
                val db = PacienteRoomDatabase.getDatabase(applicationContext)
                db.pacienteDao().eliminarTodo()
                db.pacienteDao().insertar(encontrado)

                runOnUiThread {
                    val intent = Intent(this@LoginActivity, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            }.start()
        } else {
            AppMensaje.enviarMensaje(
                binding.root,
                "Codpaciente o password incorrectos",
                TipoMensaje.ERROR
            )
        }
    }
}