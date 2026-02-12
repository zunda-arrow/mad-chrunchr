package online.jacobhaussman.crunchr

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.HorizontalScrollView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import online.jacobhaussman.crunchr.context.CalcContext


class MainActivity : AppCompatActivity() {
    var context: CalcContext? = null
    var historyActivity: ActivityResultLauncher<Intent>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val calculatorInputTextView = findViewById<TextView>(R.id.calculator_input);
        val scrollView = findViewById<HorizontalScrollView>(R.id.calc_scroll_view);
        context = CalcContext();

        // Buttons make the scroll bar go to the right so the user can always see what they just typed
        fun setupCalculatorButton(button: Button, callback: () -> Unit) {
            button.setOnClickListener {
                callback()
                calculatorInputTextView.text = context?.getContent()
                scrollView.post {
                    scrollView.fullScroll(View.FOCUS_RIGHT)
                }
            }
        }

        // The user can click on an item in history to bring it back to the calculator
        historyActivity = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode != Activity.RESULT_OK) return@registerForActivityResult
            val content = result.data?.getStringExtra("expression");
            if (content == null) return@registerForActivityResult
            context?.setExpressionFromHistory(content);
            calculatorInputTextView.text = context?.getContent()
        }

        // Setup the buttons!
        setupCalculatorButton(findViewById(R.id.button_1)) { context?.addCharacter('1') };
        setupCalculatorButton(findViewById(R.id.button_2)) { context?.addCharacter('2') };
        setupCalculatorButton(findViewById(R.id.button_3)) { context?.addCharacter('3') };
        setupCalculatorButton(findViewById(R.id.button_4)) { context?.addCharacter('4') };
        setupCalculatorButton(findViewById(R.id.button_5)) { context?.addCharacter('5') };
        setupCalculatorButton(findViewById(R.id.button_6)) { context?.addCharacter('6') };
        setupCalculatorButton(findViewById(R.id.button_7)) { context?.addCharacter('7') };
        setupCalculatorButton(findViewById(R.id.button_8)) { context?.addCharacter('8') };
        setupCalculatorButton(findViewById(R.id.button_9)) { context?.addCharacter('9') };
        setupCalculatorButton(findViewById(R.id.button_0)) { context?.addCharacter('0') };

        setupCalculatorButton(findViewById(R.id.button_plus)) { context?.addCharacter('+') };
        setupCalculatorButton(findViewById(R.id.button_minus)) { context?.addCharacter('-') };
        setupCalculatorButton(findViewById(R.id.button_times)) { context?.addCharacter('*') };
        setupCalculatorButton(findViewById(R.id.button_divide)) { context?.addCharacter('/') };
        setupCalculatorButton(findViewById(R.id.button_exponential)) { context?.addCharacter('^') };
        setupCalculatorButton(findViewById(R.id.button_square)) { context?.addCharacter('^'); context?.addCharacter('2') };

        setupCalculatorButton(findViewById(R.id.button_open_paren)) { context?.addCharacter('(') };
        setupCalculatorButton(findViewById(R.id.button_close_paren)) { context?.addCharacter(')') };
        setupCalculatorButton(findViewById(R.id.button_decimal)) { context?.addCharacter('.') };

        setupCalculatorButton(findViewById(R.id.button_clear  )) { context?.clear() };
        setupCalculatorButton(findViewById(R.id.button_calc)) { context?.calculate() };
        setupCalculatorButton(findViewById(R.id.button_backspace)) { context?.backspace() };

        findViewById<Button>(R.id.history).setOnClickListener { openHistory(context!!.getHistory()) };
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
    }

    fun openHistory(history: ArrayList<String>) {
        val intent = Intent(applicationContext, History::class.java)
        intent.putExtra("history", history)
        historyActivity?.launch(intent)
    }
}