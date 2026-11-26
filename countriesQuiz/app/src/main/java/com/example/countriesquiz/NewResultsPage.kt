package com.example.countriesquiz

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.progressindicator.CircularProgressIndicator

class NewResultsPage : AppCompatActivity() {
    private lateinit var scoreBar: CircularProgressIndicator
    private lateinit var total: TextView
    private lateinit var scoreView: TextView
    private lateinit var playAgainButton: AppCompatButton
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.alt_results)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val extras = intent.extras
        val scoreValue = extras?.getInt(Constants.KEY7)
        val max = extras?.getInt(Constants.KEY8)
        scoreBar = findViewById(R.id.progressBar2)
        playAgainButton = findViewById(R.id.play_again_button)
        scoreView = findViewById(R.id.score_display2)
        total = findViewById(R.id.total)
        scoreBar.max = max!!
        scoreBar.progress = (max - scoreValue!!)
        total.text = "/${max.toString()}"
        scoreView.text = scoreValue.toString()
        playAgainButton.setOnClickListener {
            Intent(this, NewMainActivity::class.java).also{
                startActivity(it)
                finish()
            }
        }
    }
}