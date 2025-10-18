package calculadora.logic;

import calculadora.model.OperacionMatematica;
import calculadora.utils.AnalizadorMatematico;

/**
 * Clase que representa el cálculo de derivadas
 * Hereda de OperacionMatematica e implementa el cálculo simbólico de derivadas
 */
public class Derivada extends OperacionMatematica {

    /**
     * Constructor de la derivada
     * @param funcion La función a derivar
     * @param variable La variable de derivación
     */
    public Derivada(String funcion, String variable) {
        super(funcion, variable);
    }

    /**
     * Calcula la derivada de la función
     * @return La derivada en formato de cadena
     */
    @Override
    public String calcular() {
        try {
            String funcionLimpia = funcion.trim().toLowerCase();
            String resultado = derivar(funcionLimpia, variable);
            return resultado;
        } catch (Exception e) {
            return "Error al calcular derivada: " + e.getMessage();
        }
    }

    /**
     * Método recursivo que calcula la derivada simbólica
     * @param expr Expresión a derivar
     * @param var Variable de derivación
     * @return La derivada como cadena
     */
    private String derivar(String expr, String var) {
        expr = expr.trim();

        // Caso 1: Constante (no contiene la variable)
        if (!expr.contains(var)) {
            return "0";
        }

        // Caso 2: Variable sola
        if (expr.equals(var)) {
            return "1";
        }

        // Caso 3: Potencia x^n
        if (expr.matches(var + "\\^[0-9]+")) {
            String[] partes = expr.split("\\^");
            int n = Integer.parseInt(partes[1]);
            if (n == 0) return "0";
            if (n == 1) return "1";
            if (n == 2) return "2" + var;
            return n + var + "^" + (n - 1);
        }

        // Caso 4: Coeficiente con potencia (ej: 3x^2)
        if (expr.matches("[0-9]+\\*?" + var + "(\\^[0-9]+)?")) {
            String coef = expr.replaceAll("[^0-9].*", "");
            String resto = expr.replaceAll("^[0-9]+\\*?", "");
            String derivadaResto = derivar(resto, var);
            if (derivadaResto.equals("0")) return "0";
            if (derivadaResto.equals("1")) return coef;
            return coef + "*" + derivadaResto;
        }

        // Caso 5: Funciones trigonométricas
        if (expr.startsWith("sin(" + var + ")")) {
            return "cos(" + var + ")";
        }
        if (expr.startsWith("cos(" + var + ")")) {
            return "-sin(" + var + ")";
        }
        if (expr.startsWith("tan(" + var + ")")) {
            return "sec^2(" + var + ")";
        }

        // Caso 6: Función exponencial
        if (expr.startsWith("e^" + var) || expr.equals("exp(" + var + ")")) {
            return "e^" + var;
        }

        // Caso 7: Logaritmo natural
        if (expr.startsWith("ln(" + var + ")")) {
            return "1/" + var;
        }

        // Caso 8: Suma o resta (se deriva término a término)
        if (expr.contains("+") || (expr.contains("-") && expr.lastIndexOf('-') > 0)) {
            return derivarSumaResta(expr, var);
        }

        // Caso por defecto: función genérica
        return "d/d" + var + "[" + expr + "]";
    }

    /**
     * Deriva una expresión que contiene sumas y restas
     * @param expr Expresión con suma/resta
     * @param var Variable de derivación
     * @return Derivada de la expresión
     */
    private String derivarSumaResta(String expr, String var) {
        // Separar términos por + y -
        String[] terminos = expr.split("(?=[+-])");
        StringBuilder resultado = new StringBuilder();

        for (String termino : terminos) {
            termino = termino.trim();
            if (termino.isEmpty()) continue;

            char signo = '+';
            if (termino.startsWith("+") || termino.startsWith("-")) {
                signo = termino.charAt(0);
                termino = termino.substring(1).trim();
            }

            String derivadaTermino = derivar(termino, var);

            if (!derivadaTermino.equals("0")) {
                if (resultado.length() > 0 && signo == '+') {
                    resultado.append(" + ");
                } else if (resultado.length() > 0 && signo == '-') {
                    resultado.append(" - ");
                } else if (signo == '-') {
                    resultado.append("-");
                }
                resultado.append(derivadaTermino);
            }
        }

        return resultado.length() > 0 ? resultado.toString() : "0";
    }
}
