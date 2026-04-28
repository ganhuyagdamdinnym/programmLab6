import java.util.HashMap;
import java.util.Map;

public class Rules2Evaluator {

    static final Map<String, Integer> PREC = new HashMap<>();
    static final Map<String, Boolean> LEFT_ASSOC = new HashMap<>();

    static {
        PREC.put("**", 2);  LEFT_ASSOC.put("**", false); // R
        PREC.put("*",  3);  LEFT_ASSOC.put("*",  false); // R
        PREC.put("/",  3);  LEFT_ASSOC.put("/",  false); // R
        PREC.put("+",  3);  LEFT_ASSOC.put("+",  false); // R
        PREC.put("-",  3);  LEFT_ASSOC.put("-",  false); // R
        PREC.put(">>", 4);  LEFT_ASSOC.put(">>", false); // R
        PREC.put("<<", 4);  LEFT_ASSOC.put("<<", false); // R
        PREC.put(">",  5);  LEFT_ASSOC.put(">",  true);  // L
        PREC.put("<",  5);  LEFT_ASSOC.put("<",  true);  // L
        PREC.put("!=", 6);  LEFT_ASSOC.put("!=", true);  // L
        PREC.put("&&", 7);  LEFT_ASSOC.put("&&", true);  // L
        PREC.put("||", 7);  LEFT_ASSOC.put("||", true);  // L
    }

    static double applyOp(String op, double a, double b) {
        switch (op) {
            case "**": return Math.pow(a, b);
            case "*":  return a * b;
            case "/":  return (int) a / (int) b;
            case "+":  return a + b;
            case "-":  return a - b;
            case ">>": return (int) a >> (int) b;
            case "<<": return (int) a << (int) b;
            case ">":  return a > b ? 1 : 0;
            case "<":  return a < b ? 1 : 0;
            case "!=": return a != b ? 1 : 0;
            case "&&": return (a != 0 && b != 0) ? 1 : 0;
            case "||": return (a != 0 || b != 0) ? 1 : 0;
            default: throw new RuntimeException("Үл мэдэгдэх оператор: " + op);
        }
    }

    static double evaluate(String expr) {
        String[] tokens = expr.trim().split("\\s+");
        java.util.Deque<Double> vals = new java.util.ArrayDeque<>();
        java.util.Deque<String> ops  = new java.util.ArrayDeque<>();

        for (String tok : tokens) {
            if (PREC.containsKey(tok)) {
                while (!ops.isEmpty()) {
                    String top = ops.peek();
                    int tp = PREC.get(top), cp = PREC.get(tok);
                    boolean apply = tp < cp || (tp == cp && LEFT_ASSOC.get(tok));
                    if (!apply) break;
                    ops.pop();
                    double b = vals.pop(), a = vals.pop();
                    vals.push(applyOp(top, a, b));
                }
                ops.push(tok);
            } else {
                vals.push(Double.parseDouble(tok));
            }
        }
        while (!ops.isEmpty()) {
            String op = ops.pop();
            double b = vals.pop(), a = vals.pop();
            vals.push(applyOp(op, a, b));
        }
        return vals.pop();
    }

static String fmt(double v, String expr) {
    // Оператор тусдаа байгаа эсэхийг шалгахын тулд хоосон зайтай хайх
    String[] boolOps = {" > ", " < ", " != ", " && ", " || "};
    
    boolean isBoolean = false;
    for (String op : boolOps) {
        if (expr.contains(op)) {
            isBoolean = true;
            break;
        }
    }

    if (isBoolean) {
        return v != 0 ? "true" : "false";
    } else {
        return String.valueOf((int) v);
    }
}

    public static void main(String[] args) {
        String[] exprs = {
            "3 * 2 + 4 << 3 << 1",
            "2 * 4 + 9 < 20 || 45 / 5 + 4 != 5",
            "5 * 3 ** 2 + 5 > 6 ** 3 >> 4 / 2"
        };
        for (int i = 0; i < exprs.length; i++) {
            double result = evaluate(exprs[i]);
            System.out.printf("%d. %s = %s%n", i + 4, exprs[i], fmt(result, exprs[i]));
        }
    }
}