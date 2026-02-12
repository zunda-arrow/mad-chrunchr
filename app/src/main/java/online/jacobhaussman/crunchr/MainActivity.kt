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

        // The user can click on an item in history to bring it back to the calculator
        historyActivity = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode != Activity.RESULT_OK) return@registerForActivityResult
            val content = result.data?.getStringExtra("expression");
            if (content == null) return@registerForActivityResult
            context?.setExpressionFromHistory(content.slice(IntRange(0, content.indexOf('=') - 2)));
            calculatorInputTextView.text = context?.getContent()
        }

        val buttonSetupFactory =
            EnterpriseButtonSetupFactory(calculatorInputTextView, scrollView, context);

        // Setup the buttons!
        for (id in arrayOf(
            R.id.button_1,
            R.id.button_2,
            R.id.button_3,
            R.id.button_4,
            R.id.button_5,
            R.id.button_6,
            R.id.button_7,
            R.id.button_8,
            R.id.button_9,
            R.id.button_0,
            R.id.button_plus,
            R.id.button_minus,
            R.id.button_times,
            R.id.button_divide,
            R.id.button_exponential,
            R.id.button_square,
            R.id.button_open_paren,
            R.id.button_close_paren,
            R.id.button_decimal,
        )) {
            val b = findViewById<Button>(id);
            buttonSetupFactory.setupCalculatorButton(b) { context?.addString(b.text.toString()) };
        }

        buttonSetupFactory.setupCalculatorButton(findViewById(R.id.button_clear)) { context?.clear() };
        buttonSetupFactory.setupCalculatorButton(findViewById(R.id.button_calc)) { context?.calculate() };
        buttonSetupFactory.setupCalculatorButton(findViewById(R.id.button_backspace)) { context?.backspace() };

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