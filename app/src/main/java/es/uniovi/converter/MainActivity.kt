
package es.uniovi.converter

import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels

class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()

    private lateinit var editTextEuros: EditText
    private lateinit var editTextDollars: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextEuros = findViewById(R.id.editTextEuros)
        editTextDollars = findViewById(R.id.editTextDollars)

        viewModel.fetchExchangeRate()
    }

    fun onClickToDollars(view: View) {
        val factor = viewModel.euroToDollar
        convert(editTextEuros, editTextDollars, factor)
    }

    fun onClickToEuros(view: View) {
        val factor = 1 / viewModel.euroToDollar
        convert(editTextDollars, editTextEuros, factor)
    }

    private fun convert(
        source: EditText,
        destination: EditText,
        factor: Double
    ) {
        val text = source.text.toString()
        val value = text.toDoubleOrNull()

        if (value == null) {
            destination.setText("")
            return
        }

        destination.setText(
            String.format("%.2f", value * factor)
        )
    }
}
