package com.example.samopoczuciexml

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.time.LocalDate
import java.util.Random

class MainActivity : AppCompatActivity() {

    private var counter = 0
    private lateinit var prefs: SharedPreferences

    private val tips = listOf(
        "Pij wodę regularnie małymi łykami.",
        "Krótki spacer poprawia krążenie.",
        "Uśmiech poprawia nastrój.",
        "Oddychaj głęboko przez minutę.",
        "Unikaj telefonu przed snem."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = getSharedPreferences("waterApp", MODE_PRIVATE)
        counter = prefs.getInt("counter", 0)

        val tvDate = findViewById<TextView>(R.id.tvDate)
        val tvCounter = findViewById<TextView>(R.id.tvCounter)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val tvTip = findViewById<TextView>(R.id.tvTip)

        tvDate.text = LocalDate.now().toString()
        // Using java.util.Random for broader API level compatibility
        tvTip.text = tips[Random().nextInt(tips.size)]

        updateUI(tvCounter, progressBar)

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            if (counter < 8) counter++
            updateUI(tvCounter, progressBar)
        }

        findViewById<Button>(R.id.btnRemove).setOnClickListener {
            if (counter > 0) counter--
            updateUI(tvCounter, progressBar)
        }

        findViewById<Button>(R.id.btnReset).setOnClickListener {
            counter = 0
            updateUI(tvCounter, progressBar)
        }

        findViewById<Button>(R.id.btnNewTip).setOnClickListener {
            // Using java.util.Random for broader API level compatibility
            tvTip.text = tips[Random().nextInt(tips.size)]
        }

        // The following line is commented out because HistoryActivity does not exist yet.
        // findViewById<Button>(R.id.btnHistory).setOnClickListener {
        //     startActivity(Intent(this, HistoryActivity::class.java))
        // }
    }

    private fun updateUI(tv: TextView, pb: ProgressBar) {
        tv.text = "$counter/8"
        pb.progress = counter
    }

    override fun onPause() {
        super.onPause()
        prefs.edit().putInt("counter", counter).apply()
    }
}
