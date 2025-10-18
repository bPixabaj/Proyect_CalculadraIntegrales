package calculadora.logic;

import calculadora.model.OperacionMatematica;

/**
 * Clase que representa el cálculo de integrales
 * Hereda de OperacionMatematica e implementa el cálculo simbólico de integrales
 */
public class Integral extends OperacionMatematica {

    /**
     * Constructor de la integral
     * @param funcion La función a integrar
     * @param variable La variable de integración
     */
    public Integral(String funcion, String variable) {
        super(funcion, variable);
    }

    /**
     * Calcula la integral de la función
     * @return La integral en formato de cadena
     */
    @Override
    public String calcular() {
        try {
            String funcionLimpia = funcion.trim().toLowerCase();
            String resultado = integrar(funcionLimpia, variable);
            return resultado + " + C";
        } catch (Exception e) {
            return "Error al calcular integral: " + e.getMessage();
        }
    }

    /**
     * Método recursivo que calcula la integral simbólica
     * @param expr Expresión a integrar
     * @param var Variable de integración
     * @return La integral como cadena
     */
    private String integrar(String expr, String var) {
        expr = expr.trim();

        // Caso 1: Constante (no contiene la variable)
        if (!expr.contains(var)) {
            if (expr.matches("[0-9]+")) {
                return expr + var;
            }
            return expr + "*" + var;
        }

        // Caso 2: Variable sola (x)
        if (expr.equals(var)) {
            return var + "^2/2";
        }

        // Caso 3: Constante multiplicada por variable (ej: 5x)
        if (expr.matches("[0-9]+\\*?" + var + "$")) {
            String coef = expr.replaceAll("[^0-9]", "");
            return coef + var + "^2/2";
        }

        // Caso 4: Potencia x^n
        if (expr.matches(var + "\\^[0-9]+")) {
            String[] partes = expr.split("\\^");
            int n = Integer.parseInt(partes[1]);
            int nuevoExp = n + 1;
            return var + "^" + nuevoExp + "/" + nuevoExp;
        }

        // Caso 5: Coeficiente con potencia (ej: 3x^2)
        if (expr.matches("[0-9]+\\*?" + var + "\\^[0-9]+")) {
            String coef = expr.replaceAll("[^0-9].*", "");
            String resto = expr.replaceAll("^[0-9]+\\*?", "");

            if (resto.matches(var + "\\^[0-9]+")) {
                String[] partes = resto.split("\\^");
                int n = Integer.parseInt(partes[1]);
                int nuevoExp = n + 1;
                return coef + var + "^" + nuevoExp + "/" + nuevoExp;
            }
        }

        // Caso 6: Funciones trigonométricas
        if (expr.startsWith("sin(" + var + ")")) {
            return "-cos(" + var + ")";
        }
        if (expr.startsWith("cos(" + var + ")")) {
            return "sin(" + var + ")";
        }
        if (expr.startsWith("tan(" + var + ")")) {
            return "-ln|cos(" + var + ")|";
        }

        // Caso 7: Función exponencial
        if (expr.startsWith("e^" + var) || expr.equals("exp(" + var + ")")) {
            return "e^" + var;
        }

        // Caso 8: 1/x (logaritmo natural)
        if (expr.equals("1/" + var)) {
            return "ln|" + var + "|";
        }

        // Caso 9: Logaritmo natural
        if (expr.startsWith("ln(" + var + ")")) {
            return var + "*ln(" + var + ") - " + var;
        }

        // Caso 10: Suma o resta (se integra término a término)
        if (expr.contains("+") || (expr.contains("-") && expr.lastIndexOf('-') > 0)) {
            return integrarSumaResta(expr, var);
        }

        // Caso por defecto: función genérica
        return "∫[" + expr + "]d" + var;
    }

    /**
     * Integra una expresión que contiene sumas y restas
     * @param expr Expresión con suma/resta
     * @param var Variable de integración
     * @return Integral de la expresión
     */
    private String integrarSumaResta(String expr, String var) {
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

            String integralTermino = integrar(termino, var);

            if (resultado.length() > 0 && signo == '+') {
                resultado.append(" + ");
            } else if (resultado.length() > 0 && signo == '-') {
                resultado.append(" - ");
            } else if (signo == '-') {
                resultado.append("-");
            }
            resultado.append(integralTermino);
        }

        return resultado.toString();
    }
}
