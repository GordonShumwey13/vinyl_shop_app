package com.example.vinylstore

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.vinylstore.databinding.FragmentArtistsBinding

class ArtistsFragment : Fragment() {

    private var _binding: FragmentArtistsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentArtistsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Тестові дані
        val artists = listOf(
            Artist(1, "Nirvana", "Grunge", 3),
            Artist(2, "Michael Jackson", "Pop", 10),
            Artist(3, "AC/DC", "Rock", 18),
            Artist(4, "Pink Floyd", "Progressive Rock", 15)
        )

        binding.rvArtists.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = ArtistAdapter(artists)
        }

        binding.btnBackToHome.setOnClickListener {
            findNavController().navigate(R.id.action_artists_to_home)
        }

        binding.btnToVinyls.setOnClickListener {
            findNavController().navigate(R.id.action_artists_to_vinyls)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}