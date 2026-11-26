package com.example.countriesquiz

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.RecyclerView

class AnswersAdapter(val context: Context, val options: MutableList<Answer>, private val onAnswerSelected: (Boolean)-> Unit): RecyclerView.Adapter<AnswersAdapter.AnswerHolder>() {
    private var score = 0
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AnswerHolder {
        LayoutInflater.from(context).inflate(R.layout.answers_adapter, parent, false).also {
            return AnswerHolder(it)
        }
    }

    override fun onBindViewHolder(
        holder: AnswerHolder,
        position: Int
    ) {
        holder.option.text = options[position].text
        holder.itemView.setOnClickListener {
            if (options[position].isActive){
                if(options[position].correct){
                    holder.itemView.background = AppCompatResources.getDrawable(context, R.drawable.correct_answer_bg)
                    score++
                }else{
                    holder.itemView.background = AppCompatResources.getDrawable(context, R.drawable.wrong_answer_bg)
                    val correctIndex = options.indexOfFirst { it.correct }
                    val recyclerView = holder.itemView.parent as? RecyclerView
                    val correctHolder = recyclerView?.findViewHolderForAdapterPosition(correctIndex)
                    correctHolder?.itemView?.background = AppCompatResources.getDrawable(context, R.drawable.correct_answer_bg)
                }
                holder.option.setTextColor(Color.WHITE)
                disableButtons()
                onAnswerSelected(options[position].correct)
            }
        }
    }

    override fun getItemCount(): Int {
        return options.size
    }

    fun disableButtons(){
        for(option in options){
            option.isActive = false
        }
    }
    fun getScore(): Int{
        return score
    }

    inner class AnswerHolder(view: View): RecyclerView.ViewHolder(view){
        val option: TextView = view.findViewById(R.id.option)

    }
}