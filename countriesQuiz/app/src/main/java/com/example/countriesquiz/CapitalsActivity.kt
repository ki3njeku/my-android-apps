package com.example.countriesquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlin.random.Random

class CapitalsActivity : AppCompatActivity() {
    private lateinit var optionsRecyclerView: RecyclerView
    private lateinit var nextButton: Button
    private lateinit var flag: ImageView
    internal var score = 0
    private lateinit var countryNameLabel: TextView
    private lateinit var progressBar: ProgressBar
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_capitals)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        nextButton = findViewById(R.id.flag_questions_next)
        progressBar = findViewById(R.id.quiz_progress)
        countryNameLabel = findViewById(R.id.country_name_label)
        var rounds: Int = 0
        var currentRound = 1
        intent.extras?.let{
            rounds = it.getInt(Constants.KEY7)
        }
        progressBar.max = rounds
        flag = findViewById(R.id.better_flag)
        populateRecyclerView()
        progressBar.progress = currentRound - 1
        nextButton.setOnClickListener {
            if(rounds > currentRound){
                populateRecyclerView()
                currentRound++
                progressBar.progress = currentRound
            }else{
                Intent(this, NewResultsPage::class.java).also{
                    it.putExtra(Constants.KEY7, score)
                    it.putExtra(Constants.KEY8, rounds)
                    startActivity(it)
                    finish()
                }
            }
        }
    }
    @Suppress("DiscouragedApi")
    fun populateRecyclerView() {
        val selectedCountries: MutableList<Country> = mutableListOf()
        val countryArrayCopy = CountryFlagMap.countryArray.toMutableList()
        var rand: Int
        var resId: Int
        for (i in 1..4) {
            rand = Random.nextInt(countryArrayCopy.size)
            resId = resources.getIdentifier(countryArrayCopy[rand][0].substringAfter('/'), "drawable", packageName)
            selectedCountries.add(
                Country(
                    countryArrayCopy[rand][1],
                    resId,
                    countryArrayCopy[rand][2]
                )
            )
            countryArrayCopy.removeAt(rand)
        }
        val correctAnswer = selectedCountries[Random.nextInt(selectedCountries.size)]
        val answers = mutableListOf<Answer>()
        for (country in selectedCountries) {
            answers.add(Answer(country.capital, country == correctAnswer))
        }
        optionsRecyclerView = findViewById(R.id.answers_recycle_view)
        optionsRecyclerView.layoutManager = LinearLayoutManager(this)
        optionsRecyclerView.hasFixedSize()
        optionsRecyclerView.adapter = AnswersAdapter(this, answers,) { isCorrect ->
            if (isCorrect) {
                score++
            }
            for(answer in answers){
                println(answer.text + " " + answer.correct + " " + answer.isActive)
            }
        }
        countryNameLabel.text = correctAnswer.name
        flag.background = AppCompatResources.getDrawable(this, correctAnswer.flagId)
    }
}