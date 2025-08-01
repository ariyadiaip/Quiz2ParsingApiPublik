package edu.ariyadi.quiz2parsingapipublik.view

import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import dagger.hilt.android.AndroidEntryPoint
import edu.ariyadi.quiz2parsingapipublik.R
import edu.ariyadi.quiz2parsingapipublik.adapter.CryptoAdapter
import edu.ariyadi.quiz2parsingapipublik.adapter.DividerItemDecoration
import edu.ariyadi.quiz2parsingapipublik.databinding.ActivityMainBinding
import edu.ariyadi.quiz2parsingapipublik.util.Resource
import edu.ariyadi.quiz2parsingapipublik.viewmodel.MainViewModel
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: MainViewModel by viewModels()
    private lateinit var cryptoAdapter: CryptoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.insetsController?.setSystemBarsAppearance(
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
            )
        }

        setupRecyclerView()
        observeCryptoData()

    }

    private fun setupRecyclerView() {
        cryptoAdapter = CryptoAdapter()
        binding.rvCrypto.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = cryptoAdapter
            addItemDecoration(DividerItemDecoration(this@MainActivity))
        }
    }

    private fun observeCryptoData() {
        lifecycleScope.launch {
            viewModel.cryptoList.collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        showLoading(true)
                        Log.d("MainActivity", "Loading data...")
                    }
                    is Resource.Success -> {
                        showLoading(false)
                        resource.data?.let { cryptoList ->
                            cryptoAdapter.submitList(cryptoList)
                            Log.d("MainActivity", "Data loaded successfully. Found ${cryptoList.size} items.")
                        }
                    }
                    is Resource.Error -> {
                        showLoading(false)
                        Log.e("MainActivity", "Error: ${resource.message}")
                    }
                }
            }
        }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }

}