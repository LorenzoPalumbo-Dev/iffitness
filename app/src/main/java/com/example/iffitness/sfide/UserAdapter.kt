package com.example.iffitness.sfide
import android.util.Log
import com.example.iffitness.R
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.iffitness.UserManager
import kotlin.collections.get

class UserAdapter(
    private val users: MutableList<UserManager.User>,
    private val partecipanti: List<UserManager.User>,
    private val onUserAdded: (UserManager.User) -> Unit
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    class UserViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val username: TextView = view.findViewById(R.id.username)
        val userImage: ImageView = view.findViewById(R.id.userImage)
        val addIcon: ImageView = view.findViewById(R.id.addIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.challenges_item_user, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        holder.username.text = user.username
        holder.addIcon.visibility = View.VISIBLE

        // Gestione icona utente
        if (!user.userIcon.isNullOrEmpty() && user.userIcon!!.startsWith("http")) {
            Thread {
                try {
                    val url = java.net.URL(user.userIcon)
                    val bitmap = android.graphics.BitmapFactory.decodeStream(url.openConnection().getInputStream())
                    holder.userImage.post {
                        holder.userImage.setImageBitmap(bitmap)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    holder.userImage.post {
                        holder.userImage.setImageResource(R.drawable.ic_sfide)
                    }
                }
            }.start()
        } else if (!user.userIcon.isNullOrEmpty()) {
            val resId = holder.userImage.context.resources.getIdentifier(
                user.userIcon, "drawable", holder.userImage.context.packageName
            )
            if (resId != 0) {
                holder.userImage.setImageResource(resId)
            } else {
                holder.userImage.setImageResource(R.drawable.ic_sfide)
            }
        } else {
            holder.userImage.setImageResource(R.drawable.ic_sfide)
        }

        holder.itemView.setOnClickListener {
            onUserAdded(user)
            if (position >= 0 && position < users.size) {
                users.removeAt(position)
                notifyItemRemoved(position)
                notifyItemRangeChanged(position, users.size)
            }
        }
    }

    override fun getItemCount(): Int = users.size
}