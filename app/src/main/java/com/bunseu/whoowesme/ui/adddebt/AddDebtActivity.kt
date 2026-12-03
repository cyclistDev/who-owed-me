package com.bunseu.whoowesme.ui.adddebt

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.bunseu.whoowesme.databinding.ActivityAddDebtBinding
import kotlinx.coroutines.launch

class AddDebtActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddDebtBinding
    private val viewModel: AddDebtViewModel by viewModels { AddDebtViewModel.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddDebtBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.nameEditText.doAfterTextChanged {
            binding.nameInputLayout.error = null
        }
        binding.amountEditText.doAfterTextChanged {
            binding.amountInputLayout.error = null
        }

        binding.currencyToggle.check(binding.currencyUsd.id)

        binding.saveButton.setOnClickListener {
            val currency = if (binding.currencyKhr.isChecked) "KHR" else "USD"
            viewModel.save(
                name = binding.nameEditText.text?.toString().orEmpty(),
                amountInput = binding.amountEditText.text?.toString().orEmpty(),
                currency = currency
            )
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    state.nameError?.let {
                        binding.nameInputLayout.error = getString(it)
                    }
                    state.amountError?.let {
                        binding.amountInputLayout.error = getString(it)
                    }
                    if (state.saved) finish()
                }
            }
        }
    }
}
