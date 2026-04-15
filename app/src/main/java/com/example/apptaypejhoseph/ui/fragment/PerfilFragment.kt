package com.example.apptaypejhoseph.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.apptaypejhoseph.databinding.FragmentPerfilBinding
import com.example.apptaypejhoseph.db.PacienteRoomDatabase

class PerfilFragment : Fragment() {

    private var _binding: FragmentPerfilBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPerfilBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val db = PacienteRoomDatabase.getDatabase(requireContext())

        db.pacienteDao().obtener().observe(viewLifecycleOwner) { paciente ->
            if (paciente != null) {
                binding.tvNombreapellido.text = paciente.nombreapellido
                binding.tvCelular.text = paciente.celular
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}