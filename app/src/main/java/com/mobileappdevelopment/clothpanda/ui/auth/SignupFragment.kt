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
// Import the AuthRepository
import com.mobileappdevelopment.clothpanda.data.repository.AuthRepository
import com.mobileappdevelopment.clothpanda.databinding.FragmentSignupBinding
import com.mobileappdevelopment.clothpanda.viewmodel.AuthState
import com.mobileappdevelopment.clothpanda.viewmodel.AuthViewModel
import com.mobileappdevelopment.clothpanda.viewmodel.AuthViewModelFactory

class SignUpFragment : Fragment() {

    private var _binding: FragmentSignupBinding? = null
    private val binding get() = _binding!!

    // Provide the AuthRepository to the factory
    private val viewModel: AuthViewModel by activityViewModels {
        AuthViewModelFactory(AuthRepository())
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSignupBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {
        binding.apply {
            btnSignUp.setOnClickListener {
                val name = etName.text.toString().trim()
                val email = etEmail.text.toString().trim()
                val password = etPassword.text.toString().trim()
                val confirmPassword = etConfirmPassword.text.toString().trim()

                if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                    Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                if (password != confirmPassword) {
                    Toast.makeText(requireContext(), "Passwords do not match", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                // The viewModel is now correctly initialized
                viewModel.signUp(email, password, name)
            }

            tvLogin.setOnClickListener {
                (activity as? AuthActivity)?.openLoginFragment()
            }
        }
    }

    private fun observeViewModel() {
        viewModel.state.observe(viewLifecycleOwner) { state ->
            when (state) {
                is AuthState.Loading -> binding.btnSignUp.isEnabled = false
                is AuthState.Success -> {
                    binding.btnSignUp.isEnabled = true
                    Toast.makeText(requireContext(), state.message, Toast.LENGTH_SHORT).show()
                    startActivity(Intent(requireContext(), MainActivity::class.java))
                    requireActivity().finish()
                }
                is AuthState.Error -> {
                    binding.btnSignUp.isEnabled = true
                    Toast.makeText(requireContext(), state.error, Toast.LENGTH_LONG).show()
                }
                is AuthState.Idle -> binding.btnSignUp.isEnabled = true
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
