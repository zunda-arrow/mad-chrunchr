package online.jacobhaussman.crunchr

import android.view.View
import android.widget.Button
import android.widget.HorizontalScrollView
import android.widget.TextView
import online.jacobhaussman.crunchr.context.CalcContext


class EnterpriseButtonSetupFactory(
    val calculatorInputTextView: TextView,
    val scrollView: HorizontalScrollView,
    val context: CalcContext?,
) {
    public fun setupCalculatorButton(button: Button, callback: () -> Unit) {
        button.setOnClickListener {
            callback()
            calculatorInputTextView.text = context?.getContent()
            // Buttons make the scroll bar go to the right so the user can always see what they just typed
            scrollView.post {
                scrollView.fullScroll(View.FOCUS_RIGHT)
            }
        }
    }
}
