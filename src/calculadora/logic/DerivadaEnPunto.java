package calculadora.logic;

import calculadora.model.OperacionMatematica;
import calculadora.utils.Evaluador;

/**
 * Clase que representa el cálculo de derivadas evaluadas en un punto específico
 * Primero calcula la derivada simbólica y luego la evalúa en el punto dado
 */
public class DerivadaEnPunto extends OperacionMatematica {

    private double puntoEvaluacion;

    /**
     * Constructor de la derivada en un punto
     * @param funcion La función a derivar
     * @param variable La variable de derivación
     * @param puntoEvaluacion El punto donde evaluar la derivada
     */
    public DerivadaEnPunto(String funcion, String variable, double puntoEvaluacion) {
        super(funcion, variable);
        this.puntoEvaluacion = puntoEvaluacion;
    }

    /**
     * Calcula la derivada y la evalúa en el punto especificado
     * @return El resultado con la derivada simbólica y su valor numérico
     */
    @Override
    public String calcular() {
        try {
            // Paso 1: Calcular la derivada simbólica
            Derivada derivadaSimbolica = new Derivada(funcion, variable);
            String derivada = derivadaSimbolica.calcular();

            // Paso 2: Evaluar la función original en el punto
            double valorFuncion = Evaluador.evaluar(funcion, variable, puntoEvaluacion);

            // Paso 3: Evaluar la derivada en el punto
            double valorDerivada = evaluarDerivada(derivada, puntoEvaluacion);

            // Construir el resultado formateado
            StringBuilder sb = new StringBuilder();
            sb.append("Función: f(").append(variable).append(") = ").append(funcion).append("\n");
            sb.append("Punto de evaluación: ").append(variable).append(" = ");
            sb.append(Evaluador.formatearNumero(puntoEvaluacion)).append("\n\n");

            sb.append("Derivada simbólica:\n");
            sb.append("f'(").append(variable).append(") = ").append(derivada).append("\n\n");

            sb.append("Evaluación en ").append(variable).append(" = ");
            sb.append(Evaluador.formatearNumero(puntoEvaluacion)).append(":\n");

            sb.append("f(").append(Evaluador.formatearNumero(puntoEvaluacion)).append(") = ");
            sb.append(Evaluador.formatearNumero(valorFuncion)).append("\n");

            sb.append("f'(").append(Evaluador.formatearNumero(puntoEvaluacion)).append(") = ");
            sb.append(Evaluador.formatearNumero(valorDerivada));

            return sb.toString();

        } catch (Exception e) {
            return "Error al calcular derivada en punto: " + e.getMessage();
        }
    }

    /**
     * Evalúa la derivada en un punto específico
     * @param derivada La expresión de la derivada
     * @param punto El punto donde evaluar
     * @return El valor numérico
     */
    private double evaluarDerivada(String derivada, double punto) {
        try {
            // Preprocesar la derivada para facilitar la evaluación
            String expr = preprocesarDerivada(derivada);
            return Evaluador.evaluar(expr, variable, punto);
        } catch (Exception e) {
            throw new RuntimeException("Error al evaluar derivada en " + punto + ": " + e.getMessage());
        }
    }

    /**
     * Preprocesa la expresión de la derivada para facilitar la evaluación
     */
    private String preprocesarDerivada(String expr) {
        // Remover espacios
        expr = expr.replaceAll("\\s+", "");

        // Manejar coeficientes sin asterisco: 2x -> 2*x
        expr = expr.replaceAll("(\\d)([a-z])", "$1*$2");

        // Manejar sec^2(x) -> 1/cos^2(x)
        expr = expr.replaceAll("sec\\^2\\(([^)]+)\\)", "(1/cos($1)^2)");

        // Manejar -sin -> 0-sin para que el parser lo interprete correctamente
        if (expr.startsWith("-")) {
            expr = "0" + expr;
        }

        // Manejar e^x
        expr = expr.replaceAll("e\\^", "exp(");
        // Contar cuántos exp( hay para cerrarlos
        int expCount = (expr.length() - expr.replace("exp(", "").length()) / 4;
        for (int i = 0; i < expCount; i++) {
            expr += ")";
        }

        // Manejar d/d[variable][expresión] - extraer solo la expresión
        String patron = "d/d" + variable + "\\[";
        if (expr.startsWith(patron)) {
            expr = expr.substring(patron.length());
            if (expr.endsWith("]")) {
                expr = expr.substring(0, expr.length() - 1);
            }
        }

        return expr;
    }

    // Getter
    public double getPuntoEvaluacion() {
        return puntoEvaluacion;
    }
}
