package calculadora.utils;

/**
 * Clase auxiliar para validar y procesar expresiones matemáticas
 */
public class AnalizadorMatematico {

    /**
     * Valida si una expresión matemática tiene sintaxis básica correcta
     * @param expresion La expresión a validar
     * @return true si la expresión es válida, false en caso contrario
     */
    public static boolean validarExpresion(String expresion) {
        if (expresion == null || expresion.trim().isEmpty()) {
            return false;
        }

        // Verificar que no tenga caracteres inválidos
        if (!expresion.matches("[a-zA-Z0-9+\\-*/^().\\s]+")) {
            return false;
        }

        // Verificar que los paréntesis estén balanceados
        return verificarParentesis(expresion);
    }

    /**
     * Verifica que los paréntesis estén balanceados en la expresión
     * @param expresion La expresión a verificar
     * @return true si están balanceados, false en caso contrario
     */
    private static boolean verificarParentesis(String expresion) {
        int contador = 0;
        for (char c : expresion.toCharArray()) {
            if (c == '(') {
                contador++;
            } else if (c == ')') {
                contador--;
            }
            if (contador < 0) {
                return false;
            }
        }
        return contador == 0;
    }

    /**
     * Limpia y normaliza una expresión matemática
     * @param expresion La expresión a limpiar
     * @return La expresión limpia y normalizada
     */
    public static String limpiarExpresion(String expresion) {
        // Eliminar espacios
        expresion = expresion.replaceAll("\\s+", "");

        // Convertir a minúsculas
        expresion = expresion.toLowerCase();

        // Normalizar potencias: x2 -> x^2
        expresion = expresion.replaceAll("([a-z])(\\d+)", "$1^$2");

        // Normalizar multiplicación implícita: 2x -> 2*x
        expresion = expresion.replaceAll("(\\d)([a-z])", "$1*$2");

        return expresion;
    }

    /**
     * Convierte nombres de funciones a formato estándar
     * @param expresion La expresión con funciones
     * @return La expresión con funciones en formato estándar
     */
    public static String normalizarFunciones(String expresion) {
        // sen -> sin
        expresion = expresion.replaceAll("sen", "sin");

        // exp(x) ya está en formato correcto

        // log -> ln (logaritmo natural)
        expresion = expresion.replaceAll("log", "ln");

        return expresion;
    }

    /**
     * Obtiene un mensaje de ayuda sobre la sintaxis de funciones
     * @return Mensaje de ayuda
     */
    public static String obtenerAyudaSintaxis() {
        return "Sintaxis soportada:\n\n" +
               "Potencias: x^2, x^3, etc.\n" +
               "Multiplicación: 2*x, 3*x^2\n" +
               "Suma/Resta: x^2 + 2x - 1\n\n" +
               "Funciones:\n" +
               "- sin(x), cos(x), tan(x)\n" +
               "- e^x o exp(x)\n" +
               "- ln(x)\n" +
               "- 1/x\n\n" +
               "Variables: x o y";
    }
}
