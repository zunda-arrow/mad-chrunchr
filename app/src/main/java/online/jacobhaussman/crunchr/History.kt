package online.jacobhaussman.crunchr

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Adapter
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class History : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val list = findViewById<ListView>(R.id.list_history)
        val history = intent.getStringArrayListExtra("history")!!.map { x -> x!! }
        val adapter = ArrayAdapter<String>(
            applicationContext,
            android.R.layout.simple_list_item_1,
            history
        );
        list.adapter = adapter;

        list.setOnItemClickListener { _, _, position, _ ->
            val selectedItem = history[position]
            returnToMain(selectedItem)
        }
    }

    fun returnToMain(expression: String? = null) {
        intent.putExtra("expression", expression)
        setResult(RESULT_OK, intent)
        finish()
    }
}