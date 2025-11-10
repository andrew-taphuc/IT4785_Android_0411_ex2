package com.example.it4785_android_0411_ex2

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var etNumber: EditText
    private lateinit var rgNumberType: RadioGroup
    private lateinit var rbOdd: RadioButton
    private lateinit var rbEven: RadioButton
    private lateinit var rbPrime: RadioButton
    private lateinit var rbPerfect: RadioButton
    private lateinit var rbSquare: RadioButton
    private lateinit var rbFibonacci: RadioButton
    private lateinit var listView: ListView
    private lateinit var tvNoData: TextView

    private var selectedType = "odd" // Mặc định là số lẻ

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupListeners()
        updateList()
    }

    private fun initViews() {
        etNumber = findViewById(R.id.etNumber)
        rgNumberType = findViewById(R.id.rgNumberType)
        rbOdd = findViewById(R.id.rbOdd)
        rbEven = findViewById(R.id.rbEven)
        rbPrime = findViewById(R.id.rbPrime)
        rbPerfect = findViewById(R.id.rbPerfect)
        rbSquare = findViewById(R.id.rbSquare)
        rbFibonacci = findViewById(R.id.rbFibonacci)
        listView = findViewById(R.id.listView)
        tvNoData = findViewById(R.id.tvNoData)
    }

    private fun setupListeners() {
        // Lắng nghe thay đổi text
        etNumber.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                updateList()
            }
        })

        // Set mặc định chọn số lẻ
        rbOdd.isChecked = true

        // Tạo danh sách tất cả RadioButton
        val allRadioButtons = listOf(rbOdd, rbEven, rbPrime, rbPerfect, rbSquare, rbFibonacci)

        // Thiết lập listener cho từng RadioButton
        rbOdd.setOnClickListener { handleRadioButtonClick(rbOdd, allRadioButtons, "odd") }
        rbEven.setOnClickListener { handleRadioButtonClick(rbEven, allRadioButtons, "even") }
        rbPrime.setOnClickListener { handleRadioButtonClick(rbPrime, allRadioButtons, "prime") }
        rbPerfect.setOnClickListener { handleRadioButtonClick(rbPerfect, allRadioButtons, "perfect") }
        rbSquare.setOnClickListener { handleRadioButtonClick(rbSquare, allRadioButtons, "square") }
        rbFibonacci.setOnClickListener { handleRadioButtonClick(rbFibonacci, allRadioButtons, "fibonacci") }
    }

    private fun handleRadioButtonClick(
        selectedButton: RadioButton,
        allButtons: List<RadioButton>,
        type: String
    ) {
        // Bỏ chọn tất cả các button khác
        allButtons.forEach { button ->
            if (button != selectedButton) {
                button.isChecked = false
            }
        }
        // Đảm bảo button được click luôn được chọn
        selectedButton.isChecked = true
        // Cập nhật loại số
        selectedType = type
        // Cập nhật danh sách
        updateList()
    }

    private fun updateList() {
        val inputText = etNumber.text.toString()
        if (inputText.isEmpty()) {
            showNoData()
            return
        }

        val maxNumber = inputText.toIntOrNull() ?: 0
        if (maxNumber <= 0) {
            showNoData()
            return
        }

        val numbers = when (selectedType) {
            "odd" -> getOddNumbers(maxNumber)
            "even" -> getEvenNumbers(maxNumber)
            "prime" -> getPrimeNumbers(maxNumber)
            "perfect" -> getPerfectNumbers(maxNumber)
            "square" -> getSquareNumbers(maxNumber)
            "fibonacci" -> getFibonacciNumbers(maxNumber)
            else -> emptyList()
        }

        if (numbers.isEmpty()) {
            showNoData()
        } else {
            showList(numbers)
        }
    }

    private fun showList(numbers: List<Int>) {
        tvNoData.visibility = View.GONE
        listView.visibility = View.VISIBLE

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            numbers
        )
        listView.adapter = adapter
    }

    private fun showNoData() {
        tvNoData.visibility = View.VISIBLE
        listView.visibility = View.GONE
    }

    // Số lẻ
    private fun getOddNumbers(max: Int): List<Int> {
        return (1 until max step 2).toList()
    }

    // Số chẵn
    private fun getEvenNumbers(max: Int): List<Int> {
        return (2 until max step 2).toList()
    }

    // Số nguyên tố
    private fun getPrimeNumbers(max: Int): List<Int> {
        return (2 until max).filter { isPrime(it) }
    }

    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        if (n == 2) return true
        if (n % 2 == 0) return false

        var i = 3
        while (i * i <= n) {
            if (n % i == 0) return false
            i += 2
        }
        return true
    }

    // Số hoàn hào
    private fun getPerfectNumbers(max: Int): List<Int> {
        return (1 until max).filter { isPerfect(it) }
    }

    private fun isPerfect(n: Int): Boolean {
        if (n < 2) return false
        var sum = 1
        var i = 2
        while (i * i <= n) {
            if (n % i == 0) {
                sum += i
                if (i * i != n) {
                    sum += n / i
                }
            }
            i++
        }
        return sum == n
    }

    // Số chính phương
    private fun getSquareNumbers(max: Int): List<Int> {
        val result = mutableListOf<Int>()
        var i = 1
        while (i * i < max) {
            result.add(i * i)
            i++
        }
        return result
    }

    // Số Fibonacci
    private fun getFibonacciNumbers(max: Int): List<Int> {
        val result = mutableListOf<Int>()
        var a = 0
        var b = 1

        while (a < max) {
            if (a > 0) result.add(a)
            val temp = a + b
            a = b
            b = temp
        }
        return result
    }
}