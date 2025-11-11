package com.example.vinylstore

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.vinylstore.databinding.FragmentVinylsBinding

class VinylsFragment : Fragment() {

    private var _binding: FragmentVinylsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVinylsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val vinyls = listOf(
            Vinyl(1, "Nevermind", "Nirvana", 850.0),
            Vinyl(2, "Thriller", "Michael Jackson", 1200.0),
            Vinyl(3, "Back in Black", "AC/DC", 950.0),
            Vinyl(4, "The Dark Side of the Moon", "Pink Floyd", 1100.0)
        )

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = VinylAdapter(vinyls) { vinyl ->
                val action = VinylsFragmentDirections.actionVinylsToDetail(vinyl)
                findNavController().navigate(action)
            }
        }

        binding.btnBackToHome.setOnClickListener {
            findNavController().navigate(R.id.action_vinyls_to_home)
        }

        binding.btnToArtists.setOnClickListener {
            findNavController().navigate(R.id.action_vinyls_to_artists)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}