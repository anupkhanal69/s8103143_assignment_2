package au.edu.vu.assignment2.ui.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import au.edu.vu.assignment2.R
import au.edu.vu.assignment2.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        // Optional: default selection or listener (not required if using entries in XML)
        binding.spLocation.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>, view: View?, position: Int, id: Long
            ) {
                // no-op
            }
            override fun onNothingSelected(parent: AdapterView<*>) { /* no-op */ }
        }

        binding.btnLogin.setOnClickListener {
            val username = binding.etUsername.text?.toString()?.trim().orEmpty()
            val password = binding.etPassword.text?.toString()?.trim().orEmpty()
            val location = binding.spLocation.selectedItem?.toString()?.trim().orEmpty()

            val isUserOk = username.equals("Anup", ignoreCase = true)
            val isPassOk = password == "8103143"
            val isLocationOk = location == "Sydney"

            if (isUserOk && isPassOk && isLocationOk) {
                // go to dashboard
                findNavController().navigate(R.id.action_loginFragment_to_dashboardFragment)
            } else {
                val msg = when {
                    !isUserOk -> "Username must be Anup"
                    !isPassOk -> "Password must be 8103143"
                    !isLocationOk -> "Only Sydney is allowed"
                    else -> "Invalid credentials"
                }
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
