package com.example.lab3

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)


        val tipId = intent.getIntExtra("tip_id", 1)


        val ivImage = findViewById<ImageView>(R.id.ivDetailImage)
        val tvDay = findViewById<TextView>(R.id.tvDetailDay)
        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvFullDescription = findViewById<TextView>(R.id.tvFullDescription)


        tvDay.text = "Day $tipId"


        when (tipId) {
            1 -> {
                tvTitle.text = getString(R.string.day1_title)
                tvFullDescription.text = getString(R.string.day1_full)
                ivImage.setImageResource(R.drawable.fitness_day1)
            }
            2 -> {
                tvTitle.text = getString(R.string.day2_title)
                tvFullDescription.text = getString(R.string.day2_full)
                ivImage.setImageResource(R.drawable.fitness_day2)
            }
            3 -> {
                tvTitle.text = getString(R.string.day3_title)
                tvFullDescription.text = getString(R.string.day3_full)
                ivImage.setImageResource(R.drawable.fitness_day3)
            }
            4 -> {
                tvTitle.text = getString(R.string.day4_title)
                tvFullDescription.text = getString(R.string.day4_full)
                ivImage.setImageResource(R.drawable.fitness_day4)
            }
            5 -> {
                tvTitle.text = getString(R.string.day5_title)
                tvFullDescription.text = getString(R.string.day5_full)
                ivImage.setImageResource(R.drawable.fitness_day5)
            }
            6 -> {
                tvTitle.text = getString(R.string.day6_title)
                tvFullDescription.text = getString(R.string.day6_full)
                ivImage.setImageResource(R.drawable.fitness_day6)
            }
            7 -> {
                tvTitle.text = getString(R.string.day7_title)
                tvFullDescription.text = getString(R.string.day7_full)
                ivImage.setImageResource(R.drawable.fitness_day7)
            }
            8 -> {
                tvTitle.text = getString(R.string.day8_title)
                tvFullDescription.text = getString(R.string.day8_full)
                ivImage.setImageResource(R.drawable.fitness_day8)
            }
            9 -> {
                tvTitle.text = getString(R.string.day9_title)
                tvFullDescription.text = getString(R.string.day9_full)
                ivImage.setImageResource(R.drawable.fitness_day9)
            }
            10 -> {
                tvTitle.text = getString(R.string.day10_title)
                tvFullDescription.text = getString(R.string.day10_full)
                ivImage.setImageResource(R.drawable.fitness_day10)
            }
            11 -> {
                tvTitle.text = getString(R.string.day11_title)
                tvFullDescription.text = getString(R.string.day11_full)
                ivImage.setImageResource(R.drawable.fitness_day11)
            }
            12 -> {
                tvTitle.text = getString(R.string.day12_title)
                tvFullDescription.text = getString(R.string.day12_full)
                ivImage.setImageResource(R.drawable.fitness_day12)
            }
            13 -> {
                tvTitle.text = getString(R.string.day13_title)
                tvFullDescription.text = getString(R.string.day13_full)
                ivImage.setImageResource(R.drawable.fitness_day13)
            }
            14 -> {
                tvTitle.text = getString(R.string.day14_title)
                tvFullDescription.text = getString(R.string.day14_full)
                ivImage.setImageResource(R.drawable.fitness_day14)
            }
            15 -> {
                tvTitle.text = getString(R.string.day15_title)
                tvFullDescription.text = getString(R.string.day15_full)
                ivImage.setImageResource(R.drawable.fitness_day15)
            }
            16 -> {
                tvTitle.text = getString(R.string.day16_title)
                tvFullDescription.text = getString(R.string.day16_full)
                ivImage.setImageResource(R.drawable.fitness_day16)
            }
            17 -> {
                tvTitle.text = getString(R.string.day17_title)
                tvFullDescription.text = getString(R.string.day17_full)
                ivImage.setImageResource(R.drawable.fitness_day17)
            }
            18 -> {
                tvTitle.text = getString(R.string.day18_title)
                tvFullDescription.text = getString(R.string.day18_full)
                ivImage.setImageResource(R.drawable.fitness_day18)
            }
            19 -> {
                tvTitle.text = getString(R.string.day19_title)
                tvFullDescription.text = getString(R.string.day19_full)
                ivImage.setImageResource(R.drawable.fitness_day19)
            }
            20 -> {
                tvTitle.text = getString(R.string.day20_title)
                tvFullDescription.text = getString(R.string.day20_full)
                ivImage.setImageResource(R.drawable.fitness_day20)
            }
            21 -> {
                tvTitle.text = getString(R.string.day21_title)
                tvFullDescription.text = getString(R.string.day21_full)
                ivImage.setImageResource(R.drawable.fitness_day21)
            }
            22 -> {
                tvTitle.text = getString(R.string.day22_title)
                tvFullDescription.text = getString(R.string.day22_full)
                ivImage.setImageResource(R.drawable.fitness_day22)
            }
            23 -> {
                tvTitle.text = getString(R.string.day23_title)
                tvFullDescription.text = getString(R.string.day23_full)
                ivImage.setImageResource(R.drawable.fitness_day23)
            }
            24 -> {
                tvTitle.text = getString(R.string.day24_title)
                tvFullDescription.text = getString(R.string.day24_full)
                ivImage.setImageResource(R.drawable.fitness_day24)
            }
            25 -> {
                tvTitle.text = getString(R.string.day25_title)
                tvFullDescription.text = getString(R.string.day25_full)
                ivImage.setImageResource(R.drawable.fitness_day25)
            }
            26 -> {
                tvTitle.text = getString(R.string.day26_title)
                tvFullDescription.text = getString(R.string.day26_full)
                ivImage.setImageResource(R.drawable.fitness_day26)
            }
            27 -> {
                tvTitle.text = getString(R.string.day27_title)
                tvFullDescription.text = getString(R.string.day27_full)
                ivImage.setImageResource(R.drawable.fitness_day27)
            }
            28 -> {
                tvTitle.text = getString(R.string.day28_title)
                tvFullDescription.text = getString(R.string.day28_full)
                ivImage.setImageResource(R.drawable.fitness_day28)
            }
            29 -> {
                tvTitle.text = getString(R.string.day29_title)
                tvFullDescription.text = getString(R.string.day29_full)
                ivImage.setImageResource(R.drawable.fitness_day29)
            }
            30 -> {
                tvTitle.text = getString(R.string.day30_title)
                tvFullDescription.text = getString(R.string.day30_full)
                ivImage.setImageResource(R.drawable.fitness_day30)
            }
            else -> {

                tvTitle.text = getString(R.string.day1_title)
                tvFullDescription.text = getString(R.string.day1_full)
                ivImage.setImageResource(R.drawable.fitness_day1)
            }
        }


        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}