package edu.ariyadi.quiz2parsingapipublik.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import edu.ariyadi.quiz2parsingapipublik.data.model.Crypto
import edu.ariyadi.quiz2parsingapipublik.databinding.ItemCryptoBinding
import java.text.NumberFormat
import java.util.Locale

class CryptoAdapter : ListAdapter<Crypto, CryptoAdapter.CryptoViewHolder>(DiffCallback) {

    class CryptoViewHolder(private val binding: ItemCryptoBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(crypto: Crypto) {
            binding.apply {
                txtName.text = crypto.name
                txtSymbol.text = crypto.symbol.uppercase()

                val format = NumberFormat.getCurrencyInstance(Locale.US)
                txtCurrentPrice.text = format.format(crypto.currentPrice)

                Glide.with(itemView.context)
                    .load(crypto.image)
                    .into(imgCrypto)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CryptoViewHolder {
        val binding = ItemCryptoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CryptoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CryptoViewHolder, position: Int) {
        val currentCrypto = getItem(position)
        holder.bind(currentCrypto)
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<Crypto>() {
            override fun areItemsTheSame(oldItem: Crypto, newItem: Crypto): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: Crypto, newItem: Crypto): Boolean {
                return oldItem == newItem
            }
        }
    }
}