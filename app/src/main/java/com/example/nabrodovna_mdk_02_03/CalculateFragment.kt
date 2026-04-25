package com.example.nabrodovna_mdk_02_03

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar

class CalculateFragment : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        var view = inflater.inflate(R.layout.fragment_calculate, container, false)

        val types = arrayOf("1-о комнатная квартира", "2-х комнатная квартира", "3-х комнатная квартира", "Студия")

        var spinner : Spinner
        var meterInput : EditText
        var calculateButton : Button

        spinner = view.findViewById(R.id.houseSpinner)
        meterInput = view.findViewById(R.id.meterInput)
        calculateButton = view.findViewById(R.id.calculateButton)

        calculateButton.setOnClickListener {
            if (!meterInput.text.toString().isNullOrEmpty()) {
                parentFragmentManager
                    .beginTransaction()
                    .replace(R.id.fragment_container, ResultFragment())
                    .commit()
            }
            else {
                Snackbar.make(view, "Введите количество метров", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }
}