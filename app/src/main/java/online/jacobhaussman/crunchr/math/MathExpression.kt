package online.jacobhaussman.crunchr.math

import android.util.Log
import java.util.logging.Logger
import kotlin.math.exp
import kotlin.math.pow

class ParseMathException(s: String) : Exception(s) {};

abstract class MathExpression {
     abstract fun calculate(): Double;
}

class Number(val n: Double) : MathExpression() {
    override fun calculate(): Double {
        return n;
    }
}

class Plus(val a: MathExpression, val b: MathExpression) : MathExpression() {
    override fun calculate(): Double {
        return a.calculate() + b.calculate();
    }
}
class Minus(val a: MathExpression, val b: MathExpression) : MathExpression() {
    override fun calculate(): Double {
        return a.calculate() - b.calculate();
    }
}
class Multiply(val a: MathExpression, val b: MathExpression) : MathExpression() {
    override fun calculate(): Double {
        if (b is Plus) {
            return Plus(Multiply(a,  b.a), b.b).calculate();
        }
        if (b is Minus) {
            return Minus(Multiply(a,  b.a), b.b).calculate();
        }
        return a.calculate() * b.calculate();
    }
}
class Divide(val a: MathExpression, val b: MathExpression) : MathExpression() {
    override fun calculate(): Double {
        if (b is Plus) {
            return Plus(Divide(a,  b.a), b.b).calculate();
        }
        if (b is Minus) {
            return Minus(Divide(a,  b.a), b.b).calculate();
        }

        return a.calculate() / b.calculate();
    }
}
class Exp(val a: MathExpression, val b: MathExpression) : MathExpression() {
    override fun calculate(): Double {
        if (b is Plus) {
            return Plus(Exp(a,  b.a), b.b).calculate();
        }
        if (b is Minus) {
            return Minus(Exp(a,  b.a), b.b).calculate();
        }
        if (b is Multiply) {
            return Multiply(Exp(a,  b.a), b.b).calculate();
        }
        if (b is Divide) {
            return Divide(Exp(a,  b.a), b.b).calculate();
        }
        return a.calculate().pow(b.calculate());
    }
}


data class ParseMathResult(val exp: MathExpression, val remaining: String)

public fun doMath(s: String): Double? {
    try {
        return parseMathExpression(s).exp.calculate()
    } catch (e: ParseMathException) {
        // Lets just return 0
        return null;
    }
}

public fun parseMathExpression(s: String): ParseMathResult {
    if (s.isEmpty()) {
        throw ParseMathException("Can not parse empty string");
    }

    val firstCharacter = s[0];

    var expression: ParseMathResult;
    if (firstCharacter == '(') {
        // Paren block time!
        expression = parseParenBlock(s);
    } else {
        expression = parseNumber(s);
    }

    if (expression.remaining.isEmpty()) {
        return expression;
    }

    // NOTE: Array must contain all operators
    while (arrayOf('-', '+', '*', '^', '/', '(').contains(expression.remaining[0])){
        expression = parseOperator(expression.exp, expression.remaining);

        if (expression.remaining.isEmpty()) {
            break;
        }
    }

    return expression;
}

fun parseNumber(s: String): ParseMathResult {
    if (s.length == 0) throw ParseMathException("Excepted string but got nothing");

    var isNegative = false;
    var s_ = s;
    if (s[0] == '-') {
        isNegative = true;
        s_ = s.slice(IntRange(1, s.length - 1))
    }
    val numberString = s_.takeWhile { x -> x.isDigit() or (x == '.') }
    if (numberString.length == 0) throw ParseMathException("Excepted number but got " + s);
    var number = numberString.toDouble();
    if (isNegative) number *= -1
    return ParseMathResult(Number(number), s.slice(IntRange(numberString.length, s.length - 1)));
}

fun parseOperator(left: MathExpression, s: String): ParseMathResult {
    val operatorChar = s[0];

    if (operatorChar == '(') {
        val right = parseParenBlock(s);
        val mult = Multiply(left, right.exp);
        return ParseMathResult(mult, right.remaining);
    }

    // Lets remove the operator, we expect a number
    val remaining = s.slice(IntRange(1, s.length - 1))
    val right = parseMathExpression(remaining);

    var operator: MathExpression? = null;

    if (operatorChar == '+') {
        operator = Plus(left, right.exp);
    }
    if (operatorChar == '-') {
        operator = Minus(left, right.exp);
    }
    if (operatorChar == '*') {
        operator = Multiply(left, right.exp);
    }
    if (operatorChar == '/') {
        operator = Divide(left, right.exp);
    }
    if (operatorChar == '^') {
        operator = Exp(left, right.exp);
    }

    if (operator == null) {
        throw ParseMathException("Unknown operator:" + operatorChar);
    }

    return ParseMathResult(operator, right.remaining);
}

fun parseParenBlock(s: String): ParseMathResult {
    if (s[0] != '(') {
        throw ParseMathException("Expected `(`, found " + s[0])
    }
    val expression = parseMathExpression(s.slice(IntRange(1, s.length - 1)));
    if (expression.remaining[0] != ')') {
        throw ParseMathException("Expected `)`, found " + expression.remaining[0])
    }
    return ParseMathResult(expression.exp, expression.remaining.slice(IntRange(1, expression.remaining.length - 1)));
}
