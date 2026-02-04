package online.jacobhaussman.crunchr

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import online.jacobhaussman.crunchr.context.CalcContext


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val textView = findViewById<TextView>(R.id.calculator_input);
        val context = CalcContext(textView);

        // Setup the buttons!
        findViewById<Button>(R.id.button_1).setOnClickListener { context.addCharacter('1') };
        findViewById<Button>(R.id.button_2).setOnClickListener { context.addCharacter('2') };
        findViewById<Button>(R.id.button_3).setOnClickListener { context.addCharacter('3') };
        findViewById<Button>(R.id.button_4).setOnClickListener { context.addCharacter('4') };
        findViewById<Button>(R.id.button_5).setOnClickListener { context.addCharacter('5') };
        findViewById<Button>(R.id.button_6).setOnClickListener { context.addCharacter('6') };
        findViewById<Button>(R.id.button_7).setOnClickListener { context.addCharacter('7') };
        findViewById<Button>(R.id.button_8).setOnClickListener { context.addCharacter('8') };
        findViewById<Button>(R.id.button_9).setOnClickListener { context.addCharacter('9') };
        findViewById<Button>(R.id.button_0).setOnClickListener { context.addCharacter('0') };

        findViewById<Button>(R.id.button_plus).setOnClickListener { context.addCharacter('+') };
        findViewById<Button>(R.id.button_minus).setOnClickListener { context.addCharacter('-') };
        findViewById<Button>(R.id.button_times).setOnClickListener { context.addCharacter('*') };
        findViewById<Button>(R.id.button_divide).setOnClickListener { context.addCharacter('/') };
        findViewById<Button>(R.id.button_exponential).setOnClickListener { context.addCharacter('^') };

        findViewById<Button>(R.id.button_open_paren).setOnClickListener { context.addCharacter('(') };
        findViewById<Button>(R.id.button_close_paren).setOnClickListener { context.addCharacter(')') };

        findViewById<Button>(R.id.button_calc).setOnClickListener { context.calculate() };
        findViewById<Button>(R.id.button_clear).setOnClickListener { context.clear() };

    }
}