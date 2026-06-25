package com.example.registrationform4

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment

class Fragment3 : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(
            R.layout.fragment_3,
            container,
            false
        )

        val submit = view.findViewById<Button>(R.id.btnSubmit)
        val reset = view.findViewById<Button>(R.id.btnReset)
        val exit = view.findViewById<Button>(R.id.btnExit)

        submit.setOnClickListener {

            Toast.makeText(
                requireContext(),
                "Registration Successful!\nThank You",
                Toast.LENGTH_LONG
            ).show()
        }

        reset.setOnClickListener {

            Toast.makeText(
                requireContext(),
                "Form Reset",
                Toast.LENGTH_SHORT
            ).show()
        }
        exit.setOnClickListener {
            requireActivity().finish()
        }

        return view
    }
}