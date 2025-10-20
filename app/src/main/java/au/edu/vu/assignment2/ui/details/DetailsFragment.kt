package au.edu.vu.assignment2.ui.details

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import au.edu.vu.assignment2.R
import au.edu.vu.assignment2.data.repository.Repository
import au.edu.vu.assignment2.databinding.FragmentDetailsBinding

class DetailsFragment : Fragment(R.layout.fragment_details) {

    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentDetailsBinding.bind(view)

        // ✅ Working back arrow
        binding.toolbar.setNavigationIcon(R.drawable.ic_back_24)
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigate(R.id.action_detailsFragment_to_dashboardFragment)
        }
        binding.toolbar.title = "Details"

        // ✅ Load and show formatted details
        val tickerArg = arguments?.getString("ticker")
        val entity = tickerArg?.let { Repository.getEntityByTicker(it) }
            ?: Repository.getEntities().firstOrNull()

        entity?.let { e ->
            val formattedText = """
                Asset Type: ${e.assetType}
                Ticker: ${e.ticker}
                Current Price: $${"%.2f".format(e.currentPrice)}
                Dividend Yield: ${e.dividendYield}%
                
                Description: ${e.description}
            """.trimIndent()

            binding.tvDescription.text = formattedText
            binding.ivBanner.setImageResource(e.imageResId)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
