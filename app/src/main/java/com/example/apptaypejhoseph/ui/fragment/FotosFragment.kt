package com.example.apptaypejhoseph.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apptaypejhoseph.databinding.FragmentFotosBinding
import com.example.apptaypejhoseph.ui.adapter.PhotoAdapter
import com.example.apptaypejhoseph.ui.viewmodel.FotosViewModel


class FotosFragment : Fragment() {

    private var _binding: FragmentFotosBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: FotosViewModel
    private lateinit var adapter: PhotoAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFotosBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = PhotoAdapter(emptyList())
        binding.recyclerFotos.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerFotos.adapter = adapter

        viewModel = ViewModelProvider(this)[FotosViewModel::class.java]

        viewModel.listaFotos.observe(viewLifecycleOwner) { lista ->
            adapter.actualizar(lista)
        }

        viewModel.cargarFotos()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}