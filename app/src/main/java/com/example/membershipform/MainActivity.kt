package com.example.membershipform

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val database = FirebaseDatabase.getInstance("https://membershipform-c7b85-default-rtdb.asia-southeast1.firebasedatabase.app")
        val myRef = database.getReference("users")

        val name = findViewById<EditText>(R.id.name)
        val weight = findViewById<EditText>(R.id.weight)
        val height = findViewById<EditText>(R.id.height)
        val age = findViewById<EditText>(R.id.age)
        val goalweight = findViewById<EditText>(R.id.goalweight)
        val address = findViewById<EditText>(R.id.address)
        val phone = findViewById<EditText>(R.id.phone)
        val agreement = findViewById<CheckBox>(R.id.agreement)
        val female = findViewById<RadioButton>(R.id.radioButton)
        val male = findViewById<RadioButton>(R.id.radioButton2)
        val submit = findViewById<Button>(R.id.submit)

        submit.setOnClickListener {

            var valid = true

            val gender = when {
                female.isChecked -> "Female"
                male.isChecked -> "Male"
                else -> ""
            }

            // ✅ proper validation
            if (name.text.toString().trim().isEmpty()) {
                name.error = "Required"
                valid = false
            }

            if (weight.text.toString().trim().isEmpty()) {
                weight.error = "Required"
                valid = false
            }

            if (height.text.toString().trim().isEmpty()) {
                height.error = "Required"
                valid = false
            }

            if (age.text.toString().trim().isEmpty()) {
                age.error = "Required"
                valid = false
            }

            if (goalweight.text.toString().trim().isEmpty()) {
                goalweight.error = "Required"
                valid = false
            }

            if (address.text.toString().trim().isEmpty()) {
                address.error = "Required"
                valid = false
            }

            if (phone.text.toString().trim().isEmpty()) {
                phone.error = "Required"
                valid = false
            }

            if (gender.isEmpty()) {
                Toast.makeText(this, "Select gender", Toast.LENGTH_SHORT).show()
                valid = false
            }

            if (!agreement.isChecked) {
                Toast.makeText(this, "Accept agreement", Toast.LENGTH_SHORT).show()
                valid = false
            }

            // ✅ if all valid → save + go next
            if (valid) {

                val user = User(
                    name.text.toString(),
                    weight.text.toString(),
                    height.text.toString(),
                    age.text.toString(),
                    goalweight.text.toString(),
                    address.text.toString(),
                    phone.text.toString(),
                    gender
                )

                val userId = myRef.push().key

                if (userId != null) {
                    myRef.child(userId).setValue(user)
                        .addOnSuccessListener {
                            Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show()
                            
                            val intent = Intent(this, MainActivity2::class.java)
                            intent.putExtra("userId", userId)
                            startActivity(intent)
                        }
                        .addOnFailureListener { e ->
                            Toast.makeText(this, "Failed: ${e.message}", Toast.LENGTH_SHORT).show()
                        }
                }
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}