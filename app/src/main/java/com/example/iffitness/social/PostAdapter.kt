package com.example.iffitness.social
import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewTreeObserver
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.iffitness.R
import com.google.android.material.bottomsheet.BottomSheetDialog

class PostAdapter(private val posts: List<Post>,
                  private val onTitleClick: (Post) -> Unit) :
    RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val userIconImgView: ImageView = itemView.findViewById(R.id.userIcon)
        val userNameTextView: TextView = itemView.findViewById(R.id.userName)
        val titleTextView: TextView = itemView.findViewById(R.id.postTitle)
        val daysAgoTextView: TextView = itemView.findViewById(R.id.daysAgo)
        val firstImgView: ImageView = itemView.findViewById(R.id.firstImg)
        val imgCountTextView: TextView = itemView.findViewById(R.id.imgCount)
        val descriptionTextView: TextView = itemView.findViewById(R.id.description)
        val moreTextView: TextView = itemView.findViewById(R.id.moreText)
        val likesButton: ImageButton = itemView.findViewById(R.id.likeButton)
        val commentButton: ImageButton = itemView.findViewById(R.id.commentButton)
        val numLikesTextView: TextView = itemView.findViewById(R.id.numLike)
        val numCommentiTextView: TextView = itemView.findViewById(R.id.numCommenti)
        val optionsButton: ImageButton = itemView.findViewById(R.id.optionsButton1)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.social_item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]

        val userIconName = post.getUserIcon()
        val userIconId = holder.itemView.context.resources.getIdentifier(userIconName, "drawable", holder.itemView.context.packageName)
        if (userIconId != 0) {
            holder.userIconImgView.setImageResource(userIconId)
        } else {
            holder.userIconImgView.setImageResource(R.drawable.ic_sfide) // un'immagine di fallback
        }

        holder.userNameTextView.text = post.getUserName()
        holder.titleTextView.text = post.getTitle()
        holder.daysAgoTextView.text = String.format("%d giorni fa", post.getDaysAgo())

        val firstImageName = post.getImages().first() // Ad esempio "firstImage"
        val resID = holder.itemView.context.resources.getIdentifier(firstImageName, "drawable", holder.itemView.context.packageName)
        if (resID != 0) {
            holder.firstImgView.setImageResource(resID)
        } else {
            holder.firstImgView.setImageResource(R.drawable.ic_sfide) // un'immagine di fallback
        }

        holder.imgCountTextView.text =  String.format("+ %d", (post.getImages().count()-1))

        // Reset dello stato della descrizione e "altro"
        holder.descriptionTextView.maxLines = 1
        holder.descriptionTextView.ellipsize = TextUtils.TruncateAt.END
        holder.moreTextView.visibility = View.GONE
        holder.descriptionTextView.text = post.getDescription()
        holder.descriptionTextView.post {
            val isEllipsized = (holder.descriptionTextView.layout?.getEllipsisCount(0) ?: 0) > 0
            holder.moreTextView.visibility = if (isEllipsized) View.VISIBLE else View.GONE
        }

        holder.descriptionTextView.viewTreeObserver.addOnGlobalLayoutListener(object : ViewTreeObserver.OnGlobalLayoutListener {
            override fun onGlobalLayout() {
                // Verifica se il testo è troncato con ellipsize (maxLines=1)
                val isEllipsized = (holder.descriptionTextView.layout?.getEllipsisCount(0) ?: 0) > 0
                if (isEllipsized) {
                    holder.moreTextView.visibility = View.VISIBLE // Mostra "altro"
                } else {
                    holder.moreTextView.visibility = View.GONE // Nascondi "altro"
                }

                // Rimuovi il listener dopo la prima esecuzione
                holder.descriptionTextView.viewTreeObserver.removeOnGlobalLayoutListener(this)
            }
        })

        // Quando si clicca su "altro", espandi la descrizione
        holder.moreTextView.setOnClickListener {
            if( holder.descriptionTextView.maxLines == 1){
                // Rimuoviamo l'ellipsi e mostriamo tutto il testo
                holder.descriptionTextView.ellipsize = null // Rimuovi l'ellipsi
                holder.descriptionTextView.maxLines = Integer.MAX_VALUE
                holder.moreTextView.visibility = View.GONE
            }
        }
        // Ricliccando sulla descrizione tronco
        holder.descriptionTextView.setOnClickListener{
            if( holder.descriptionTextView.maxLines == Integer.MAX_VALUE){
                // Ritorniamo a limitare il testo con ellipsi
                holder.descriptionTextView.ellipsize = TextUtils.TruncateAt.END // Riaggiungi l'ellipsi
                holder.descriptionTextView.maxLines = 1
                holder.moreTextView.visibility = View.VISIBLE
            }
        }

        holder.numLikesTextView.text = post.getNumlikes().toString()
        holder.numCommentiTextView.text = post.getComments().size.toString()

        holder.likesButton.setOnClickListener {
            val liked = post.isLiked()
            post.setLiked(!liked)

            // Aggiorna il numero di like
            if (!liked) {
                post.setNumlikes(post.getNumlikes() + 1)
                holder.likesButton.setImageResource(R.drawable.ic_heart_filled)

                // --- Notification logic for like ---
                val currentUser = com.example.iffitness.UserManager.currentUser
                val currentUsername = currentUser?.username ?: "Anonimo"
                val userIcon = currentUser?.userIcon ?: "sfide"
                val postOwnerUsername = post.getUserName()
                val owner = com.example.iffitness.UserManager.getUser(postOwnerUsername)
                if (owner != null) {
                    if (owner.notifications == null) {
                        owner.notifications = mutableListOf()
                    }
                    owner.notifications?.add(
                        0,
                        com.example.iffitness.social.notifications.Notification(
                            username = currentUsername,
                            usericon = userIcon,
                            timestamp = 1,
                            type = "Ha messo like a un tuo post"
                        )
                    )
                    // Notify NotificationsFragment to refresh if it's visible
                    val fragmentManager = (holder.itemView.context as AppCompatActivity).supportFragmentManager
                    val notificationsFragment = fragmentManager.fragments.find { it is com.example.iffitness.social.notifications.NotificationsFragment }
                    if (notificationsFragment is com.example.iffitness.social.notifications.NotificationsFragment) {
                        notificationsFragment.refreshNotifications()
                    }
                }

            } else {
                post.setNumlikes(post.getNumlikes() - 1)
                holder.likesButton.setImageResource(R.drawable.ic_heart)
            }

            // Animazione: piccolo "pop" con scala
            holder.likesButton.animate()
                .scaleX(1.2f)
                .scaleY(1.2f)
                .setDuration(150)
                .withEndAction {
                    holder.likesButton.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(100)
                        .start()
                }
                .start()

            // Aggiorna il testo
            holder.numLikesTextView.text = post.getNumlikes().toString()
        }

        holder.commentButton.setOnClickListener {
            val fragment = CommentsFragment.newInstance(
                post.getUserName(),
                post.getComments()
            ) { notifyDataSetChanged() }
            fragment.show((holder.itemView.context as AppCompatActivity).supportFragmentManager, "commenti")
        }

        holder.titleTextView.setOnClickListener {
            onTitleClick(post) // Chiama la lambda passata dal fragment
        }

        val openProfile: (View) -> Unit = {
            val currentUser = com.example.iffitness.UserManager.currentUser
            if (currentUser != null && post.getUserName() == currentUser.username) {
                // Open personal profile
                val fragment = com.example.iffitness.profile.ProfileFragment()
                (holder.itemView.context as AppCompatActivity).supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit()
            } else {
                // Open public profile
                val fragment = com.example.iffitness.publicProfile.PublicProfileFragment()
                val args = Bundle()
                args.putString("username", post.getUserName())
                fragment.arguments = args
                (holder.itemView.context as AppCompatActivity).supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit()
            }
        }
        holder.userNameTextView.setOnClickListener(openProfile)
        holder.userIconImgView.setOnClickListener(openProfile)

        // Gestione del bottone delle opzioni, usa bottomSheetDialog
        holder.optionsButton.setOnClickListener {
            val context = holder.itemView.context
            val dialog = BottomSheetDialog(context)
            val sheetView = LayoutInflater.from(context).inflate(R.layout.social_item_post_options_sheet, null)
            dialog.setContentView(sheetView)

            sheetView.findViewById<TextView>(R.id.hidePostOption).setOnClickListener {
                // Handle hide post
                dialog.dismiss()
            }
            sheetView.findViewById<TextView>(R.id.reportPostOption).setOnClickListener {
                // Handle report post
                dialog.dismiss()
            }
            dialog.show()
        }
    }

    override fun getItemCount(): Int = posts.size
}
