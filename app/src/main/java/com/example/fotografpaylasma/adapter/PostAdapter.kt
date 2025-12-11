package com.example.fotografpaylasma.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fotografpaylasma.databinding.FragmentFeedBinding
import com.example.fotografpaylasma.databinding.RecyclerRowBinding
import com.example.fotografpaylasma.model.Posts
import com.squareup.picasso.Picasso

class PostAdapter(private val postListesi: ArrayList<Posts>): RecyclerView.Adapter<PostAdapter.PostHolder>() {
    class PostHolder(val binding: RecyclerRowBinding) : RecyclerView.ViewHolder(binding.root){

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostHolder {
        val recyclerRowBinding = RecyclerRowBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return PostHolder(recyclerRowBinding)
    }

    override fun getItemCount(): Int { //Bize kaç tane row oluşturulacağını sorar
        return postListesi.size
    }

    override fun onBindViewHolder(holder: PostHolder, position: Int) {
        holder.binding.recyclerEmailText.text = postListesi[position].email
        holder.binding.recyclerCommentText.text = postListesi[position].comment
        Picasso.get().load(postListesi[position].downloadUrl).into(holder.binding.recyclerImageView)
    }
}