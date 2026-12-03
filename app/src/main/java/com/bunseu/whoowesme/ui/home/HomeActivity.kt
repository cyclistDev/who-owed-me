package com.bunseu.whoowesme.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.bunseu.whoowesme.R
import com.bunseu.whoowesme.databinding.ActivityMainBinding
import com.bunseu.whoowesme.ui.adddebt.AddDebtActivity
import com.bunseu.whoowesme.util.MoneyFormatter
import kotlinx.coroutines.launch

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: HomeViewModel by viewModels { HomeViewModel.Factory }
    private lateinit var adapter: DebtAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = DebtAdapter { debt -> viewModel.markPaid(debt.id) }
        binding.debtsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.debtsRecyclerView.adapter = adapter

        binding.addDebtFab.setOnClickListener {
            startActivity(Intent(this, AddDebtActivity::class.java))
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state -> render(state) }
            }
        }
    }

    private fun render(state: HomeUiState) {
        adapter.submitList(state.debts)

        binding.totalUsd.text = MoneyFormatter.format(state.summary.totalUsdCents, "USD")
        binding.totalKhr.text =
            if (state.summary.totalKhrCents > 0) MoneyFormatter.format(state.summary.totalKhrCents, "KHR") else ""

        binding.debtsCount.text = resources.getQuantityString(
            R.plurals.debts_count, state.summary.unpaidCount, state.summary.unpaidCount
        )
        binding.emptyView.visibility =
            if (state.isEmpty) android.view.View.VISIBLE else android.view.View.GONE
        binding.debtsRecyclerView.visibility =
            if (state.isEmpty) android.view.View.GONE else android.view.View.VISIBLE
    }
}
