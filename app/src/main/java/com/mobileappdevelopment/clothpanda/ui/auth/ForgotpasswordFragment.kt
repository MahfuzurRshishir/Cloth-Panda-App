package com.mobileappdevelopment.clothpanda.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import com.mobileappdevelopment.clothpanda.databinding.FragmentForgotpasswordBinding
import com.mobileappdevelopment.clothpanda.viewmodel.AuthState
import com.mobileappdevelopment.clothpanda.viewmodel.AuthViewModel
import com.mobileappdevelopment.clothpanda.AuthActivity


class ForgotPasswordFragment : Fragment() {

    private var _binding: FragmentForgotpasswordBinding? = null
    private val binding get() = _binding!!

    private val authViewModel: AuthViewModel by viewModels() // Scoped to this fragment

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentForgotpasswordBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnResetPassword.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            if (email.isEmpty()) {
                Toast.makeText(requireContext(), "Enter your email", Toast.LENGTH_SHORT).show()
            } else {
                authViewModel.resetPassword(email)
            }
        }

        // ✅ FIXED: Back to Login button now navigates correctly
        binding.btnBackToLogin.setOnClickListener {
            (activity as? AuthActivity)?.openLoginFragment()
        }

        // Observe AuthViewModel state
        authViewModel.state.observe(viewLifecycleOwner, Observer { state ->
            when (state) {
                is AuthState.Loading -> {
                    // Optional: show a progress bar
                }
                is AuthState.Success -> {
                    Toast.makeText(requireContext(), state.message, Toast.LENGTH_LONG).show()
                    binding.etEmail.text?.clear()
                }
                is AuthState.Error -> {
                    Toast.makeText(requireContext(), state.error, Toast.LENGTH_LONG).show()
                }
                else -> {}
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
