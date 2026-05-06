package com.example.machinetaskpooja.ui.list

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import com.example.machinetaskpooja.R
import com.example.machinetaskpooja.databinding.FragmentListBinding
import com.example.machinetaskpooja.ui.list.adapter.MarkerAdapter
import com.example.machinetaskpooja.ui.map.MarkerViewModel
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class ListFragment : Fragment() {
    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MarkerViewModel by activityViewModels()
    private lateinit var adapter: MarkerAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        setupRecyclerView()
        observeMarkers()
    }


    private fun setupRecyclerView() {
        adapter = MarkerAdapter { marker ->
            viewModel.deleteMarker(marker)
        }

        binding.recyclerView.adapter = adapter
    }

    private fun observeMarkers() {
        viewModel.markers.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}