package com.example.chat_app

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class UserAdapter(val context: Context, val userList: ArrayList<User>):
    RecyclerView.Adapter<UserAdapter.UserViewFolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewFolder {
        val view: View = LayoutInflater.from(context).inflate(R.layout.user_layout, parent, false)
        return UserViewFolder(view)
    }

    override fun onBindViewHolder(holder: UserViewFolder, position: Int) {
        val currentUser = userList[position]
        holder.textname.text = currentUser.name

        holder.itemView.setOnClickListener {
            // Only proceed if the user has a valid UID to prevent crashes
            currentUser.uid?.let {
                val intent = Intent(context, ChatActivity::class.java)
                intent.putExtra("name", currentUser.name)
                intent.putExtra("uid", it) // Pass the non-null uid

                // This flag is needed if starting an activity from a non-activity context
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

                context.startActivity(intent)
            }
        }
    }

    override fun getItemCount(): Int {
        return userList.size
    }

    class UserViewFolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textname = itemView.findViewById<TextView>(R.id.txt_name)
    }
}