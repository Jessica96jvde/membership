package com.example.membershipform

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.FirebaseDatabase

class MainActivity2 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        val userId = intent.getStringExtra("userId")

        val database = FirebaseDatabase.getInstance("https://membershipform-c7b85-default-rtdb.asia-southeast1.firebasedatabase.app")
        val myRef = database.getReference("users")

        val nameText = findViewById<TextView>(R.id.namedis)
        val genderText = findViewById<TextView>(R.id.genderdis)
        val weightText = findViewById<TextView>(R.id.weightdis)
        val phoneText = findViewById<TextView>(R.id.phonedis)
        val addressText = findViewById<TextView>(R.id.addressdis)
        val ageText = findViewById<TextView>(R.id.agedis)
        val goalWeightText = findViewById<TextView>(R.id.goalweightdis)
        val heightText = findViewById<TextView>(R.id.heightdis)

        if (userId != null) {
            myRef.child(userId).get().addOnSuccessListener { snapshot ->

                val user = snapshot.getValue(User::class.java)

                if (user != null) {
                    nameText.text = "Name: ${user.name}"
                    weightText.text = "Weight: ${user.weight}"
                    heightText.text = "Height: ${user.height}"
                    ageText.text = "Age: ${user.age}"
                    goalWeightText.text = "Goal Weight: ${user.goalWeight}"
                    addressText.text = "Address: ${user.address}"
                    phoneText.text = "Phone: ${user.phone}"
                    genderText.text = "Gender: ${user.gender}"
                }
            }.addOnFailureListener {
                // Handle failure
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}