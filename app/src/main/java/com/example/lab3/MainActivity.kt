package com.example.lab3

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tipAdapter: TipAdapter
    private val tipsList = mutableListOf<Tip>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupRecyclerView()
        loadTips()
    }

    private fun setupRecyclerView() {
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)


        tipAdapter = TipAdapter(tipsList) { tip ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("tip_id", tip.id)
            startActivity(intent)
        }

        recyclerView.adapter = tipAdapter
    }

    private fun loadTips() {
        tipsList.addAll(listOf(
            Tip(1, 1, getString(R.string.day1_title), getString(R.string.day1_short), getString(R.string.day1_full), R.drawable.fitness_day1),
            Tip(2, 2, getString(R.string.day2_title), getString(R.string.day2_short), getString(R.string.day2_full), R.drawable.fitness_day2),
            Tip(3, 3, getString(R.string.day3_title), getString(R.string.day3_short), getString(R.string.day3_full), R.drawable.fitness_day3),
            Tip(4, 4, getString(R.string.day4_title), getString(R.string.day4_short), getString(R.string.day4_full), R.drawable.fitness_day4),
            Tip(5, 5, getString(R.string.day5_title), getString(R.string.day5_short), getString(R.string.day5_full), R.drawable.fitness_day5),
            Tip(6, 6, getString(R.string.day6_title), getString(R.string.day6_short), getString(R.string.day6_full), R.drawable.fitness_day6),
            Tip(7, 7, getString(R.string.day7_title), getString(R.string.day7_short), getString(R.string.day7_full), R.drawable.fitness_day7),
            Tip(8, 8, getString(R.string.day8_title), getString(R.string.day8_short), getString(R.string.day8_full), R.drawable.fitness_day8),
            Tip(9, 9, getString(R.string.day9_title), getString(R.string.day9_short), getString(R.string.day9_full), R.drawable.fitness_day9),
            Tip(10, 10, getString(R.string.day10_title), getString(R.string.day10_short), getString(R.string.day10_full), R.drawable.fitness_day10),
            Tip(11, 11, getString(R.string.day11_title), getString(R.string.day11_short), getString(R.string.day11_full), R.drawable.fitness_day11),
            Tip(12, 12, getString(R.string.day12_title), getString(R.string.day12_short), getString(R.string.day12_full), R.drawable.fitness_day12),
            Tip(13, 13, getString(R.string.day13_title), getString(R.string.day13_short), getString(R.string.day13_full), R.drawable.fitness_day13),
            Tip(14, 14, getString(R.string.day14_title), getString(R.string.day14_short), getString(R.string.day14_full), R.drawable.fitness_day14),
            Tip(15, 15, getString(R.string.day15_title), getString(R.string.day15_short), getString(R.string.day15_full), R.drawable.fitness_day15),
            Tip(16, 16, getString(R.string.day16_title), getString(R.string.day16_short), getString(R.string.day16_full), R.drawable.fitness_day16),
            Tip(17, 17, getString(R.string.day17_title), getString(R.string.day17_short), getString(R.string.day17_full), R.drawable.fitness_day17),
            Tip(18, 18, getString(R.string.day18_title), getString(R.string.day18_short), getString(R.string.day18_full), R.drawable.fitness_day18),
            Tip(19, 19, getString(R.string.day19_title), getString(R.string.day19_short), getString(R.string.day19_full), R.drawable.fitness_day19),
            Tip(20, 20, getString(R.string.day20_title), getString(R.string.day20_short), getString(R.string.day20_full), R.drawable.fitness_day20),
            Tip(21, 21, getString(R.string.day21_title), getString(R.string.day21_short), getString(R.string.day21_full), R.drawable.fitness_day21),
            Tip(22, 22, getString(R.string.day22_title), getString(R.string.day22_short), getString(R.string.day22_full), R.drawable.fitness_day22),
            Tip(23, 23, getString(R.string.day23_title), getString(R.string.day23_short), getString(R.string.day23_full), R.drawable.fitness_day23),
            Tip(24, 24, getString(R.string.day24_title), getString(R.string.day24_short), getString(R.string.day24_full), R.drawable.fitness_day24),
            Tip(25, 25, getString(R.string.day25_title), getString(R.string.day25_short), getString(R.string.day25_full), R.drawable.fitness_day25),
            Tip(26, 26, getString(R.string.day26_title), getString(R.string.day26_short), getString(R.string.day26_full), R.drawable.fitness_day26),
            Tip(27, 27, getString(R.string.day27_title), getString(R.string.day27_short), getString(R.string.day27_full), R.drawable.fitness_day27),
            Tip(28, 28, getString(R.string.day28_title), getString(R.string.day28_short), getString(R.string.day28_full), R.drawable.fitness_day28),
            Tip(29, 29, getString(R.string.day29_title), getString(R.string.day29_short), getString(R.string.day29_full), R.drawable.fitness_day29),
            Tip(30, 30, getString(R.string.day30_title), getString(R.string.day30_short), getString(R.string.day30_full), R.drawable.fitness_day30)
        ))


        tipAdapter.notifyDataSetChanged()
    }
}