package calculadora.utils;

/**
 * Clase para evaluar expresiones matemáticas numéricamente
 * Sustituye variables por valores y calcula el resultado
 */
public class Evaluador {

    /**
     * Evalúa una expresión matemática sustituyendo la variable por un valor
     * @param expresion La expresión matemática (ej: "2x^2 + 3x - 1")
     * @param variable La variable a sustituir (ej: "x")
     * @param valor El valor numérico a sustituir
     * @return El resultado numérico de la evaluación
     */
    public static double evaluar(String expresion, String variable, double valor) {
        try {
            // Limpiar la expresión
            expresion = expresion.trim().toLowerCase();

            // Sustituir la variable por el valor entre paréntesis para evitar ambigüedades
            expresion = expresion.replaceAll(variable, "(" + valor + ")");

            // Normalizar operadores
            expresion = normalizarExpresion(expresion);

            // Evaluar la expresión
            return evaluarExpresion(expresion);
        } catch (Exception e) {
            throw new RuntimeException("Error al evaluar la expresión: " + e.getMessage());
        }
    }

    /**
     * Normaliza la expresión para facilitar la evaluación
     */
    private static String normalizarExpresion(String expr) {
        // Reemplazar funciones por sus equivalentes
        expr = expr.replaceAll("\\s+", ""); // Eliminar espacios

        // Convertir multiplicación implícita: 2(3) -> 2*(3)
        expr = expr.replaceAll("(\\d)\\(", "$1*(");
        expr = expr.replaceAll("\\)(\\d)", ")*$1");
        expr = expr.replaceAll("\\)\\(", ")*(");

        return expr;
    }

    /**
     * Evalúa una expresión matemática que contiene números y operadores
     */
    private static double evaluarExpresion(String expr) {
        return new Object() {
            int pos = -1, ch;

            void nextChar() {
                ch = (++pos < expr.length()) ? expr.charAt(pos) : -1;
            }

            boolean eat(int charToEat) {
                while (ch == ' ') nextChar();
                if (ch == charToEat) {
                    nextChar();
                    return true;
                }
                return false;
            }

            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < expr.length()) {
                    throw new RuntimeException("Error de sintaxis: carácter inesperado '" + (char) ch + "'");
                }
                return x;
            }

            double parseExpression() {
                double x = parseTerm();
                for (;;) {
                    if (eat('+')) x += parseTerm();
                    else if (eat('-')) x -= parseTerm();
                    else return x;
                }
            }

            double parseTerm() {
                double x = parseFactor();
                for (;;) {
                    if (eat('*')) x *= parseFactor();
                    else if (eat('/')) x /= parseFactor();
                    else return x;
                }
            }

            double parseFactor() {
                if (eat('+')) return parseFactor();
                if (eat('-')) return -parseFactor();

                double x;
                int startPos = this.pos;

                if (eat('(')) {
                    x = parseExpression();
                    eat(')');
                } else if ((ch >= '0' && ch <= '9') || ch == '.') {
                    while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                    x = Double.parseDouble(expr.substring(startPos, this.pos));
                } else if (ch >= 'a' && ch <= 'z') {
                    while (ch >= 'a' && ch <= 'z') nextChar();
                    String func = expr.substring(startPos, this.pos);
                    x = parseFactor();
                    x = evaluarFuncion(func, x);
                } else {
                    throw new RuntimeException("Error de sintaxis: carácter inesperado '" + (char) ch + "'");
                }

                if (eat('^')) x = Math.pow(x, parseFactor());

                return x;
            }

            double evaluarFuncion(String func, double arg) {
                switch (func) {
                    case "sin":
                        return Math.sin(arg);
                    case "cos":
                        return Math.cos(arg);
                    case "tan":
                        return Math.tan(arg);
                    case "ln":
                        return Math.log(arg);
                    case "log":
                        return Math.log10(arg);
                    case "sqrt":
                        return Math.sqrt(arg);
                    case "exp":
                        return Math.exp(arg);
                    case "abs":
                        return Math.abs(arg);
                    default:
                        throw new RuntimeException("Función desconocida: " + func);
                }
            }
        }.parse();
    }

    /**
     * Evalúa si una expresión contiene la variable especificada
     */
    public static boolean contieneVariable(String expresion, String variable) {
        return expresion.toLowerCase().contains(variable.toLowerCase());
    }

    /**
     * Formatea un número decimal eliminando decimales innecesarios
     */
    public static String formatearNumero(double numero) {
        if (numero == (long) numero) {
            return String.format("%d", (long) numero);
        } else {
            // Redondear a 6 decimales para evitar errores de precisión
            String formatted = String.format("%.6f", numero);
            // Eliminar ceros finales
            formatted = formatted.replaceAll("0+$", "").replaceAll("\\.$", "");
            return formatted;
        }
    }

    /**
     * Verifica si una expresión es numérica (sin variables)
     */
    public static boolean esNumerico(String expresion) {
        try {
            Double.parseDouble(expresion.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
