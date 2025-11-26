package com.storegamer.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.storegamer.databinding.ItemUserBinding
import com.storegamer.model.User

class UserAdapter(
    private var users: List<User>,
    private val onEditClick: (User) -> Unit,
    private val onBanClick: (User) -> Unit
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        holder.bind(user)
    }

    override fun getItemCount(): Int = users.size

    fun updateData(newUsers: List<User>) {
        users = newUsers
        notifyDataSetChanged()
    }

    inner class UserViewHolder(private val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(user: User) {
            binding.tvUserName.text = user.name
            binding.tvUserEmail.text = user.email

            val isBanned = user.estado == "bloqueado"

            // Visual feedback for banned status
            itemView.alpha = if (isBanned) 0.5f else 1.0f

            // Click listeners
            binding.btnEditUser.setOnClickListener {
                onEditClick(user)
            }

            binding.btnBanUser.text = if (isBanned) "Desbloquear" else "Bloquear"
            binding.btnBanUser.setOnClickListener {
                onBanClick(user)
            }
        }
    }
}