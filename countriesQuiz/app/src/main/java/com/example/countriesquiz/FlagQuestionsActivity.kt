package com.example.countriesquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlin.random.Random

class FlagQuestionsActivity : AppCompatActivity() {
    private lateinit var optionsRecyclerView: RecyclerView
    private lateinit var nextButton: Button
    private lateinit var flag: ImageView
    internal var score = 0
    private lateinit var progressBar: ProgressBar
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_flag_questions)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        nextButton = findViewById(R.id.flag_questions_next)
        progressBar = findViewById(R.id.quiz_progress)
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
    fun populateRecyclerView(){
        val selectedCountries = mutableListOf<Country>()
        val countryFlagIds = createFlagIdArray()
        var randoms: Int
        repeat(4){
            do {
                randoms = Random.nextInt(CountryNameObj.countryNames.size)
            }while (Country(CountryNameObj.countryNames[randoms], countryFlagIds[randoms], "") in selectedCountries)
            selectedCountries.add(Country(
                CountryNameObj.countryNames[randoms],
                countryFlagIds[randoms],
                ""
            ))
        }
        val correctAnswer = selectedCountries[Random.nextInt(selectedCountries.size)]
        val answers = mutableListOf<Answer>()
        for(country in selectedCountries){
            answers.add(Answer(country.name, country==correctAnswer))
        }
        optionsRecyclerView = findViewById(R.id.answers_recycle_view)
        optionsRecyclerView.adapter = AnswersAdapter(this, answers,){ isCorrect->
            if(isCorrect){
                score++
            }
        }
        optionsRecyclerView.layoutManager = LinearLayoutManager(this)
        optionsRecyclerView.hasFixedSize()
        for(answer in answers){
            println(answer.text + " " + answer.correct + " " + answer.isActive)
        }
        flag.background = AppCompatResources.getDrawable(this, correctAnswer.flagId)
    }
    fun createFlagIdArray(): IntArray{
        val typedArray = resources.obtainTypedArray(R.array.country_array)
        val drawableIds = IntArray(typedArray.length()) { i ->
            typedArray.getResourceId(i, 0)
        }
        typedArray.recycle()
        return drawableIds
    }
}