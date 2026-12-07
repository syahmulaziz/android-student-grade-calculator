package com.example.kotlinfundamentals

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.widget.Button
import android.widget.TextView
import android.util.Log

class MainActivity : AppCompatActivity() {
    private val TAG = "LifecycleLab"

    companion object {
        private const val KEY_RESULT = "calculator_result"
    }

    //Save the state/result before the activity gets recreated.
    override fun onSaveInstanceState(outState: Bundle) {

        val tvResult = findViewById<TextView>(R.id.tvResult)

        outState.putString(
            KEY_RESULT,
            tvResult.text.toString()
        )

        super.onSaveInstanceState(outState)
    }

    // Lifecycle callbacks
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy called")
    }

    // A Bundle is a container that stores data using key-value pairs.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // writes a debug-level message to Logcat.
        Log.d(TAG, "onCreate called")

        enableEdgeToEdge()

        /*  Android generates a resource-access class named R during the build process.
            It provides identifiers for resources such as layouts, strings, images, and view IDs.

            Example:
            R.layout.activity_main
            Refers to res/layout/activity_main.xml

            R.id.btnCalculate
            android:id="@+id/btnCalculate"
        */
        setContentView(R.layout.activity_main)

        // reference your UI components.
        // must execute after setContentView() because Android needs to load the layout before searching for its views.
        val etStudentName = findViewById<EditText>(R.id.etStudentName)
        val etMathematics = findViewById<EditText>(R.id.etMathematics)
        val etEnglish = findViewById<EditText>(R.id.etEnglish)
        val etScience = findViewById<EditText>(R.id.etScience)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        //Restore the result if it gets recreated
        if (savedInstanceState != null) {
            val savedResult = savedInstanceState.getString(KEY_RESULT)

            if (savedResult != null)
                tvResult.text = savedResult
        }

        // Allow drawing behind status bar and navigation bar aka System Bars
        // insets tell your app how much space these system UI elements occupy.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val ime = insets.getInsets(WindowInsetsCompat.Type.ime())

            /*
            maxOf SystemBars, ime (keyboard)

            Selects the larger bottom inset, preventing us from simply adding two overlapping areas together.
            When the keyboard is hidden, the bottom padding normally accounts for the navigation bar.
            When the keyboard opens, the bottom padding can grow to account for the keyboard.
             */
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, maxOf(systemBars.bottom, ime.bottom))
            insets
        }

        btnCalculate.setOnClickListener {

            //Get edit text values
            val studentName = etStudentName.text.toString().trim()
            val mathematics = etMathematics.text.toString().toIntOrNull()
            val english = etEnglish.text.toString().toIntOrNull()
            val science = etScience.text.toString().toIntOrNull()

            //Check for null
            if (studentName.isBlank()) {
                etStudentName.error = getString(R.string.error_student_name)
                return@setOnClickListener
            }
            if (mathematics == null) {
                etMathematics.error = getString(R.string.error_invalid_marks)
                return@setOnClickListener
            }
            if (english == null) {
                etEnglish.error = getString(R.string.error_invalid_marks)
                return@setOnClickListener
            }
            if (science == null) {
                etScience.error = getString(R.string.error_invalid_marks)
                return@setOnClickListener
            }

            //Check for valid mark range
            if (mathematics !in 0..100) {
                etMathematics.error = getString(R.string.error_marks_range)
                return@setOnClickListener
            }
            if (english !in 0..100) {
                etEnglish.error = getString(R.string.error_marks_range)
                return@setOnClickListener
            }
            if (science !in 0..100) {
                etScience.error = getString(R.string.error_marks_range)
                return@setOnClickListener
            }

            /*
                Display calculated values.
                The triple quotation marks create a multiline string.
                trimIndent() removes common leading indentation so the text displays neatly.
             */

                val totalMarks = mathematics + english + science
                val avgMark = totalMarks / 3.0

                val grade = GradeCalculator.calculateGrade(avgMark)

                val studentText = getString(R.string.result_student, studentName)
                val totalText = getString(R.string.result_total, totalMarks)
                val averageText = getString(R.string.result_average, avgMark)
                val gradeText = getString(R.string.result_grade, grade)

                tvResult.text = """
                    $studentText
                    $totalText
                    $averageText
                    $gradeText
            """.trimIndent()
        }
    }
}