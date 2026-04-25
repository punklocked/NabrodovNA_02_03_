package com.example.nabrodovna_mdk_02_03

import android.content.Context.MODE_PRIVATE
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast.LENGTH_SHORT
import androidx.core.content.edit
import com.google.android.material.snackbar.Snackbar

class LoginFragment : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       var view = inflater.inflate(R.layout.fragment_login, container, false)

        var loginInput : EditText
        var passInput : EditText
        var loginButton : Button
        var viewAnchor : View
        var sharedPreferences : SharedPreferences

        loginInput = view.findViewById(R.id.loginInput)
        passInput = view.findViewById(R.id.passInput)
        loginButton = view.findViewById(R.id.loginButton)
        viewAnchor = view.findViewById(R.id.viewAnchor)

        sharedPreferences = requireActivity().getSharedPreferences("app_prefs", MODE_PRIVATE)

        var loginText = sharedPreferences.getString("login", "")
        var passText = sharedPreferences.getString("password", "")

        loginButton.setOnClickListener {

            if (!loginInput.text.toString().isNullOrEmpty() && !passInput.text.toString().isNullOrEmpty()) {

                if (loginText == "" || passText == "") {
                    sharedPreferences.edit {
                        putString("login", loginInput.text.toString())
                        putString("password", passInput.text.toString())
                        apply()
                    }

                    parentFragmentManager
                        .beginTransaction()
                        .replace(R.id.fragment_container, CalculateFragment())
                        .commit()
                }
                else if (loginInput.text.toString() == loginText && passInput.text.toString() == passText) {
                    parentFragmentManager
                        .beginTransaction()
                        .replace(R.id.fragment_container, CalculateFragment())
                        .commit()
                }
                else {
                    Snackbar.make(view, "Некорректный логин и пароль", LENGTH_SHORT).show()
                }
            }
            else {
                Snackbar.make(view, "Введите логин и пароль", LENGTH_SHORT).show()
            }
        }

        return view
    }
}