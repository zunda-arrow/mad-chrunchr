package online.jacobhaussman.crunchr.context

import online.jacobhaussman.crunchr.math.allParens
import online.jacobhaussman.crunchr.math.doMath

/* Make the calculator do the things
* This class doesn't update the visual components or anything, just the logic.
*/

class CalcContext() {
    private var currentInput = "";
    private var history: ArrayList<String> = ArrayList<String>();
    private var clearInputIfNextInputIsNotOperator = false

    public fun addString(s: String) {
        // If we crunched, or took from history then do a new number we probably want to clear.
        if (clearInputIfNextInputIsNotOperator and !"+-/*^(".contains(s)) {
            clear()
        }
        clearInputIfNextInputIsNotOperator = false
        this.currentInput += s;
    }

    public fun backspace() {
        clearInputIfNextInputIsNotOperator = false
        this.currentInput = this.currentInput.slice(IntRange(0, this.currentInput.length - 2));
    }

    fun setExpressionFromHistory(e: String) {
        this.clearInputIfNextInputIsNotOperator = true
        this.currentInput = e;
    }

    fun calculate() {
        if (this.currentInput.isEmpty()) return

        val res = doMath(this.currentInput.toString());

        if (res == null) {
            return;
        }

        this.history.add(0, allParens(this.currentInput.toString())!! + " = " + res);
        clearInputIfNextInputIsNotOperator = true

        var strVal = res.toString();
        // If the answer is probably an int, make it an int
        if (res - res.toInt() < 0.0000001) {
            strVal = res.toInt().toString();
        }

        this.currentInput = strVal;
    }

    public fun getContent(): String {
        return this.currentInput;
    }

    fun clear() {
        this.currentInput = "";
    }

    fun getHistory(): ArrayList<String> {
        return history;
    }
}