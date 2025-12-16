// src/main/java/com/example/modul8bottomnavigationviewfragment/KeranjangFragment.kt
package com.example.modul8bottomnavigationviewfragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.modul8bottomnavigationviewfragment.databinding.FragmentKeranjangBinding

class KeranjangFragment : Fragment() {

    private var _binding: FragmentKeranjangBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentKeranjangBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Spinner
        val kota = arrayOf("Jakarta", "Bogor", "Depok", "Tangerang", "Bekasi")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, kota)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerAlamat.adapter = adapter

        // Logika untuk tombol pesan
        binding.buttonPesan.setOnClickListener {
            val alamatTerpilih = binding.spinnerAlamat.selectedItem.toString()
            Toast.makeText(requireContext(), "Pesanan akan dikirim ke $alamatTerpilih", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
