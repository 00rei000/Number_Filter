package com.example.number_filter_app

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.sqrt

class MainActivity : AppCompatActivity() {

    private lateinit var etNumber: EditText
    private lateinit var rbEven: RadioButton
    private lateinit var rbOdd: RadioButton
    private lateinit var rbSquare: RadioButton
    private lateinit var rbPrime: RadioButton
    private lateinit var rbPerfect: RadioButton
    private lateinit var rbFib: RadioButton
    private lateinit var btnShow: Button
    private lateinit var lvNumbers: ListView
    private lateinit var tvError: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNumber = findViewById(R.id.etNumber)
        rbEven = findViewById(R.id.rbEven)
        rbOdd = findViewById(R.id.rbOdd)
        rbSquare = findViewById(R.id.rbSquare)
        rbPrime = findViewById(R.id.rbPrime)
        rbPerfect = findViewById(R.id.rbPerfect)
        rbFib = findViewById(R.id.rbFib)
        btnShow = findViewById(R.id.btnShow)
        lvNumbers = findViewById(R.id.lvNumbers)
        tvError = findViewById(R.id.tvError)

        btnShow.setOnClickListener {
            tvError.visibility = android.view.View.GONE
            tvError.text = ""
            val n = etNumber.text.toString().toIntOrNull()

            if (n == null || n < 0) {
                tvError.text = "Vui lòng nhập một số nguyên dương."
                tvError.visibility = android.view.View.VISIBLE
                return@setOnClickListener
            }

            val numbersList = when {
                rbEven.isChecked -> generateEvenNumbers(n)
                rbOdd.isChecked -> generateOddNumbers(n)
                rbSquare.isChecked -> generateSquareNumbers(n)
                rbPrime.isChecked -> generatePrimeNumbers(n)
                rbPerfect.isChecked -> generatePerfectNumbers(n)
                rbFib.isChecked -> generateFibNumbers(n)
                else -> {
                    tvError.text = "Vui lòng chọn một loại số."
                    tvError.visibility = android.view.View.VISIBLE
                    emptyList()
                }
            }

            val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, numbersList)
            lvNumbers.adapter = adapter

            if (numbersList.isEmpty()) {
                tvError.text = "Không có số nào thỏa mãn."
                tvError.visibility = android.view.View.VISIBLE
            }
        }
    }

    private fun generateEvenNumbers(n: Int): List<Int> {
        return (0..n).filter { it % 2 == 0 }
    }

    private fun generateOddNumbers(n: Int): List<Int> {
        return (1..n).filter { it % 2 != 0 }
    }

    private fun generateSquareNumbers(n: Int): List<Int> {
        val squareNumbers = mutableListOf<Int>()
        var i = 0
        while (i * i <= n) {
            squareNumbers.add(i * i)
            i++
        }
        return squareNumbers
    }

    private fun generatePrimeNumbers(n: Int): List<Int> {
        val primes = mutableListOf<Int>()
        for (i in 2..n) {
            if (isPrime(i)) {
                primes.add(i)
            }
        }
        return primes
    }

    private fun isPrime(num: Int): Boolean {
        if (num < 2) return false
        for (i in 2..sqrt(num.toDouble()).toInt()) {
            if (num % i == 0) return false
        }
        return true
    }

    private fun generatePerfectNumbers(n: Int): List<Int> {
        val perfects = mutableListOf<Int>()
        for (i in 1..n) {
            if (isPerfect(i)) {
                perfects.add(i)
            }
        }
        return perfects
    }

    // Cập nhật: Loại trừ số 1 (không phải hoàn hảo)
    private fun isPerfect(num: Int): Boolean {
        if (num <= 1) return false  // Sửa: 1 không phải số hoàn hảo
        var sum = 1
        for (i in 2..num / 2) {
            if (num % i == 0) {
                sum += i
            }
        }
        return sum == num
    }

    private fun generateFibNumbers(n: Int): List<Int> {
        val fibs = mutableListOf<Int>()
        var a = 0
        var b = 1
        while (a <= n) {
            fibs.add(a)
            val next = a + b
            a = b
            b = next
        }
        return fibs
    }
}