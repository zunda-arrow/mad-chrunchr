package online.jacobhaussman.crunchr.context

import android.widget.TextView
import online.jacobhaussman.crunchr.math.doMath

/* Make the calculator do the things
* The idea is that we do something on calc context for each button.
* */

class CalcContext(textView: TextView) {
    private var currentInput = "";
    private var textView = textView;

   public fun addCharacter(c: Char) {
       this.currentInput += c;
       this.displayText()
    }

    public fun backspace() {
        this.currentInput = this.currentInput.slice(IntRange(0, this.currentInput.length - 1));
        this.displayText()
    }

    fun displayText() {
        this.textView.text = this.currentInput;
    }

    fun calculate() {
        val res = doMath(this.textView.text.toString()).toString();
        this.textView.text = res;
        this.currentInput = res;
    }

    fun clear() {
        this.currentInput = "";
        this.displayText();
    }
}