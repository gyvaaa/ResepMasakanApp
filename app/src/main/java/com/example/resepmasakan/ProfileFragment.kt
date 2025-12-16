package com.example.resepmasakan

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.resepmasakan.R

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<ImageView>(R.id.btnBack)
        val menuMyProfile = view.findViewById<LinearLayout>(R.id.menuMyProfile)
        val menuSaved = view.findViewById<LinearLayout>(R.id.menuSaved)
        val menuAbout = view.findViewById<LinearLayout>(R.id.menuAbout)
        val menuSettings = view.findViewById<LinearLayout>(R.id.menuSettings)

        btnBack.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        menuMyProfile.setOnClickListener {
            Toast.makeText(requireContext(), "My Profile clicked", Toast.LENGTH_SHORT).show()
        }

        menuSaved.setOnClickListener {
            Toast.makeText(requireContext(), "Saved clicked", Toast.LENGTH_SHORT).show()
        }

        menuAbout.setOnClickListener {
            Toast.makeText(requireContext(), "About Us clicked", Toast.LENGTH_SHORT).show()
        }

        menuSettings.setOnClickListener {
            Toast.makeText(requireContext(), "Settings clicked", Toast.LENGTH_SHORT).show()
        }
    }
}