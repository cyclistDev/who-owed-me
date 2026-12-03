package com.bunseu.whoowesme.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bunseu.whoowesme.data.Debt
import com.bunseu.whoowesme.databinding.ItemDebtBinding
import com.bunseu.whoowesme.util.MoneyFormatter

class DebtAdapter(
    private val onMarkPaid: (Debt) -> Unit
) : ListAdapter<Debt, DebtAdapter.DebtViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DebtViewHolder {
        val binding = ItemDebtBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return DebtViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DebtViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class DebtViewHolder(
        private val binding: ItemDebtBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(debt: Debt) {
            binding.personName.text = debt.personName
            binding.amountText.text = MoneyFormatter.format(debt.amountCents, debt.currency)
            binding.markPaidButton.setOnClickListener { onMarkPaid(debt) }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Debt>() {
        override fun areItemsTheSame(oldItem: Debt, newItem: Debt) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Debt, newItem: Debt) = oldItem == newItem
    }
}
