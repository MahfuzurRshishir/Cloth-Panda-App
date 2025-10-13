package com.mobileappdevelopment.clothpanda.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.mobileappdevelopment.clothpanda.AuthActivity
import com.mobileappdevelopment.clothpanda.MainActivity
import com.mobileappdevelopment.clothpanda.data.repository.AuthRepository
import com.mobileappdevelopment.clothpanda.databinding.FragmentLoginBinding
import com.mobileappdevelopment.clothpanda.viewmodel.AuthState
import com.mobileappdevelopment.clothpanda.viewmodel.AuthViewModel
import com.mobileappdevelopment.clothpanda.viewmodel.AuthViewModelFactory

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    // Use activityViewModels with a factory that provides the AuthRepository dependency.
    private val viewModel: AuthViewModel by activityViewModels {
        AuthViewModelFactory(AuthRepository())
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // All calls to viewModel are now safe
        setupListeners()
        observeViewModel()
    }


    private fun setupListeners() {
        binding.apply {
            btnLogin.setOnClickListener {
                val email = etEmail.text.toString().trim()
                val password = etPassword.text.toString().trim()

                if (email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                // Change this line
                this@LoginFragment.viewModel.signIn(email, password)
            }

            tvSignUp.setOnClickListener {
                (activity as? AuthActivity)?.openSignUpFragment()
            }

            tvForgotPassword.setOnClickListener {
                (activity as? AuthActivity)?.openForgotPasswordFragment()
            }
        }
    }

    private fun observeViewModel() {
        viewModel.state.observe(viewLifecycleOwner) { state ->
            when (state) {
                is AuthState.Loading -> binding.btnLogin.isEnabled = false
                is AuthState.Success -> {
                    binding.btnLogin.isEnabled = true
                    Toast.makeText(requireContext(), state.message, Toast.LENGTH_SHORT).show()
                    startActivity(Intent(requireContext(), MainActivity::class.java))
                    requireActivity().finish()
                }
                is AuthState.Error -> {
                    binding.btnLogin.isEnabled = true
                    Toast.makeText(requireContext(), state.error, Toast.LENGTH_LONG).show()
                }
                is AuthState.Idle -> binding.btnLogin.isEnabled = true
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
