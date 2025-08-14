package com.example.higherorderfuntion

import android.R
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter

import androidx.appcompat.app.AppCompatActivity

import com.example.higherorderfuntion.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // Function to perform multiplication
    fun mul(a: Int, b: Int): Int {
        return a * b
    }

    // Function to perform addition
    fun add(a: Int, b: Int): Int {
        return a + b
    }
    fun divi(a: Int,b: Int): Int{
        return a-b
    }
    fun sub (a: Int,b: Int): Int{
       return a/b
    }
    fun mod(a: Int,b: Int): Int{
        return a%b
    }

    // Higher-order function to return selected operation
    fun higherfunc(operation: String): (Int, Int) -> Int {
        return when (operation) {
            "Add" -> ::add
            "Multiply" -> ::mul
            "Divition"-> ::divi
            "Subtraction"->::sub
            "Modulus" -> ::mod
            else -> ::mul // default to multiplication
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up Spinner with operations
        val operations = arrayOf("Multiply", "Add" , "Divition" ,"Subtraction" ,"Modulus")
        val adapter = ArrayAdapter(this, R.layout.simple_spinner_dropdown_item, operations)
        binding.spinnerOperation.adapter = adapter

        var selectedOperation = "Multiply" // Default

        // Handle spinner selection
        binding.spinnerOperation.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: android.view.View,
                position: Int,
                id: Long
            ) {
                selectedOperation = operations[position]
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        // Handle button click
        binding.btnMultiply.setOnClickListener {
            val input1 = binding.etFirstNumber.text.toString().toIntOrNull()
            val input2 = binding.etSecondNumber.text.toString().toIntOrNull()

            if (input1 != null && input2 != null) {
                val operationFunc = higherfunc(selectedOperation)
                val result = operationFunc(input1, input2)
                binding.tvResult.text = "$result"
            } else {
                binding.tvResult.text = "Please enter valid numbers."
            }
        }
    }
}