package com.alvin.pertemuan5

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.alvin.pertemuan5.databinding.ActivityEditBinding
import com.alvin.pertemuan5.model.Post

class EditPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditBinding
    private var selectedImageUri: Uri? = null

    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                selectedImageUri = it
                binding.ivPreview.setImageURI(it)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val post = intent.getParcelableExtra<Post>("post")
        val position = intent.getIntExtra("position", -1)

        post?.let {
            binding.etUsername.setText(it.username)
            binding.etCaption.setText(it.caption)
            selectedImageUri = Uri.parse(it.imageUri)
            binding.ivPreview.setImageURI(selectedImageUri)
        }

        binding.btnPickImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.btnSave.setOnClickListener {
            val username = binding.etUsername.text.toString()
            val caption = binding.etCaption.text.toString()
            val updated = Post(username, caption, selectedImageUri?.toString() ?: post?.imageUri)

            val intent = Intent()
            intent.putExtra("post", updated)
            intent.putExtra("position", position)
            setResult(Activity.RESULT_OK, intent)
            finish()
        }
    }
}