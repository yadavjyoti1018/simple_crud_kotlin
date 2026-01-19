package com.example.simplecrudapp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.simplecrudapp.db.DatabaseHelper
import com.example.simplecrudapp.model.Note

class MainActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DatabaseHelper(this)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etDesc = findViewById<EditText>(R.id.etDesc)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {

            val title = etTitle.text.toString().trim()
            val desc = etDesc.text.toString().trim()

            if (title.isEmpty() || desc.isEmpty()) {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val note = Note(0, title, desc)
            val result = db.insertNote(note)

            Log.d("DB_TEST", "Insert result rowId = $result")

            if (result > 0) {
                Toast.makeText(this, "Note saved", Toast.LENGTH_SHORT).show()
                etTitle.text.clear()
                etDesc.text.clear()
            } else {
                Toast.makeText(this, "Insert failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
