package com.example.machinetaskpooja.ui.login

import android.os.Bundle
import android.text.Html
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.machinetaskpooja.R
import com.example.machinetaskpooja.databinding.FragmentLoginBinding
import com.example.machinetaskpooja.databinding.FragmentMapBinding


class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    var isPasswordVisible = false


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tvPrivacyPolicy.text = Html.fromHtml(
            getString(R.string.privacyPolicy),
            Html.FROM_HTML_MODE_LEGACY
        )
        binding.tvSignupp.text = Html.fromHtml(
            getString(R.string.signUp),
            Html.FROM_HTML_MODE_LEGACY
        )


        binding.ivTogglePassword.setOnClickListener {

            if (isPasswordVisible) {

                binding.etPassword.inputType =
                    android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD

                binding.ivTogglePassword.setImageResource(R.drawable.eye_off_fill)

                isPasswordVisible = false
            } else {

                binding.etPassword.inputType =
                    android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD

                binding.ivTogglePassword.setImageResource(R.drawable.eye_fill)

                isPasswordVisible = true
            }


            binding.etPassword.setSelection(binding.etPassword.text.length)
        }

        binding.btnSignIn.setOnClickListener {
           validateLogin()
        }



    }


    private fun validateLogin(): Boolean {

        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()


        if (email.isEmpty()) {
            binding.etEmail.error = "Email is required"
            binding.etEmail.requestFocus()
            return false
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmail.error = "Enter valid email"
            binding.etEmail.requestFocus()
            return false
        }


        if (password.isEmpty()) {
            binding.etPassword.error = "Password is required"
            binding.etPassword.requestFocus()
            return false
        }

        if (password.length < 6) {
            binding.etPassword.error = "Password must be at least 6 characters"
            binding.etPassword.requestFocus()
            return false
        }

        return true
    }


}