package com.example.countriesquiz

import android.content.Intent
import android.os.Bundle
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatSeekBar

class NewQuestionsActivity : AppCompatActivity() {
    private lateinit var betterSeekbar: AppCompatSeekBar
    private lateinit var seekBarProgress: TextView
    private lateinit var startButton: AppCompatButton
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContentView(R.layout.new_questions_activity)
        betterSeekbar = findViewById(R.id.betterSeekbar)
        seekBarProgress = findViewById(R.id.betterSeekbarProgress)
        startButton = findViewById(R.id.start_quiz)

        betterSeekbar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                seekBarProgress.text = betterSeekbar.progress.toString()
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
                seekBarProgress.text = betterSeekbar.progress.toString()
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                seekBarProgress.text = betterSeekbar.progress.toString()
            }
        })
        startButton.setOnClickListener {
            val extras = intent.extras
            val choice = extras?.getInt(Constants.KEY6)
            if(choice == 0) {
                Intent(this, FlagQuestionsActivity::class.java).let {
                    it.putExtra(Constants.KEY7, betterSeekbar.progress)
                    startActivity(it)
                    finish()
                }
            }else{
                Intent(this, CapitalsActivity::class.java).let {
                    it.putExtra(Constants.KEY7, betterSeekbar.progress)
                    startActivity(it)
                    finish()
                }
            }
        }

    }
}