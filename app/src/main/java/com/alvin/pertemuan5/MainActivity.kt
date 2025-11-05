package com.alvin.pertemuan5

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.alvin.pertemuan5.databinding.ActivityMainBinding
import com.alvin.pertemuan5.model.Post
import com.alvin.pertemuan5.model.Story

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val posts = mutableListOf<Post>()
    private lateinit var adapter: PostAdapter

    // Menerima hasil dari AddPostActivity
    private val addPostLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val newPost = result.data?.getParcelableExtra<Post>("post")
            newPost?.let {
                posts.add(0, it)
                adapter.notifyItemInserted(0)
                binding.rvPosts.scrollToPosition(0)
                Toast.makeText(this, "Postingan ditambahkan!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // Menerima hasil dari EditPostActivity
    private val editPostLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val updatedPost = result.data?.getParcelableExtra<Post>("post")
            val position = result.data?.getIntExtra("position", -1) ?: -1

            if (updatedPost != null && position != -1) {
                posts[position] = updatedPost
                adapter.notifyItemChanged(position)
                Toast.makeText(this, "Postingan diperbarui!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Story section
        val stories = listOf(
            Story("intan_dwi", R.drawable.ic_person),
            Story("minda_04", R.drawable.ic_person1),
            Story("rubi_community", R.drawable.ic_person4),
            Story("Deva", R.drawable.ic_person3),
            Story("Rafli77", R.drawable.ic_person2)
        )

        val storyAdapter = StoryAdapter(stories)
        binding.rvStories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvStories.adapter = storyAdapter


        posts.add(Post("intan_dwi", "Liburan ke pantai 🌊", getDrawableUri(R.drawable.surga)))
        posts.add(Post("minda_04", "Hari yang menyenangkan! ☀️", getDrawableUri(R.drawable.ml   )))
        posts.add(Post("minda_04", "Hari yang menyenangkan! ☀️", getDrawableUri(R.drawable.drift)))

        adapter = PostAdapter(posts)
        binding.rvPosts.layoutManager = LinearLayoutManager(this)
        binding.rvPosts.adapter = adapter


        binding.fabAdd.setOnClickListener {
            val intent = Intent(this, AddPostActivity::class.java)
            addPostLauncher.launch(intent)
        }


        adapter.onEditClick = { post, position ->
            val intent = Intent(this, EditPostActivity::class.java)
            intent.putExtra("post", post)
            intent.putExtra("position", position)
            editPostLauncher.launch(intent)
        }


        adapter.onDeleteClick = { position ->
            posts.removeAt(position)
            adapter.notifyItemRemoved(position)
        }
    }


    private fun getDrawableUri(resourceId: Int): String {
        return "android.resource://$packageName/$resourceId"
    }
}
