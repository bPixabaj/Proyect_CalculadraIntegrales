package calculadora.logic;

import calculadora.model.OperacionMatematica;
import calculadora.utils.Evaluador;

/**
 * Clase que representa el cálculo de integrales definidas
 * Usa el Teorema Fundamental del Cálculo: ∫[a,b] f(x) dx = F(b) - F(a)
 */
public class IntegralDefinida extends OperacionMatematica {

    private double limiteInferior;
    private double limiteSuperior;

    /**
     * Constructor de la integral definida
     * @param funcion La función a integrar
     * @param variable La variable de integración
     * @param limiteInferior Límite inferior de integración (a)
     * @param limiteSuperior Límite superior de integración (b)
     */
    public IntegralDefinida(String funcion, String variable, double limiteInferior, double limiteSuperior) {
        super(funcion, variable);
        this.limiteInferior = limiteInferior;
        this.limiteSuperior = limiteSuperior;
    }

    /**
     * Calcula la integral definida de la función
     * @return El resultado numérico de la integral definida
     */
    @Override
    public String calcular() {
        try {
            // Paso 1: Calcular la antiderivada (integral indefinida)
            Integral integralIndefinida = new Integral(funcion, variable);
            String antiderivada = integralIndefinida.calcular();

            // Remover el "+ C" de la antiderivada
            antiderivada = antiderivada.replace(" + C", "").trim();

            // Paso 2: Evaluar la antiderivada en el límite superior
            double valorSuperior = evaluarAntiderivada(antiderivada, limiteSuperior);

            // Paso 3: Evaluar la antiderivada en el límite inferior
            double valorInferior = evaluarAntiderivada(antiderivada, limiteInferior);

            // Paso 4: Calcular la diferencia F(b) - F(a)
            double resultado = valorSuperior - valorInferior;

            // Construir el resultado formateado
            StringBuilder sb = new StringBuilder();
            sb.append("Función: ").append(funcion).append("\n");
            sb.append("Límites: [").append(Evaluador.formatearNumero(limiteInferior));
            sb.append(", ").append(Evaluador.formatearNumero(limiteSuperior)).append("]\n\n");
            sb.append("Antiderivada: ").append(antiderivada).append("\n\n");
            sb.append("Evaluación:\n");
            sb.append("F(").append(Evaluador.formatearNumero(limiteSuperior)).append(") = ");
            sb.append(Evaluador.formatearNumero(valorSuperior)).append("\n");
            sb.append("F(").append(Evaluador.formatearNumero(limiteInferior)).append(") = ");
            sb.append(Evaluador.formatearNumero(valorInferior)).append("\n\n");
            sb.append("Resultado:\n");
            sb.append("∫[").append(Evaluador.formatearNumero(limiteInferior));
            sb.append(" a ").append(Evaluador.formatearNumero(limiteSuperior));
            sb.append("] ").append(funcion).append(" d").append(variable);
            sb.append(" = ").append(Evaluador.formatearNumero(resultado));

            return sb.toString();

        } catch (Exception e) {
            return "Error al calcular integral definida: " + e.getMessage();
        }
    }

    /**
     * Evalúa la antiderivada en un punto específico
     * @param antiderivada La expresión de la antiderivada
     * @param punto El punto donde evaluar
     * @return El valor numérico
     */
    private double evaluarAntiderivada(String antiderivada, double punto) {
        try {
            // Procesar casos especiales antes de evaluar
            String expr = preprocesarAntiderivada(antiderivada);
            return Evaluador.evaluar(expr, variable, punto);
        } catch (Exception e) {
            throw new RuntimeException("Error al evaluar en " + punto + ": " + e.getMessage());
        }
    }

    /**
     * Preprocesa la antiderivada para facilitar la evaluación
     * Maneja casos especiales como divisiones, logaritmos, etc.
     */
    private String preprocesarAntiderivada(String expr) {
        // Convertir divisiones a multiplicaciones por decimales
        // Ejemplo: x^3/3 -> x^3*0.333333
        expr = procesarFracciones(expr);

        // Manejar e^x
        expr = expr.replaceAll("e\\^", "exp(");
        // Contar paréntesis para cerrar exp()
        int expCount = (expr.length() - expr.replace("exp(", "").length()) / 4;
        for (int i = 0; i < expCount; i++) {
            expr += ")";
        }

        // Manejar ln|x| -> ln(abs(x))
        expr = expr.replaceAll("ln\\|([^|]+)\\|", "ln(abs($1))");

        return expr;
    }

    /**
     * Procesa fracciones en la expresión
     * Ejemplo: x^3/3 -> (x^3)*(1/3)
     */
    private String procesarFracciones(String expr) {
        // Buscar patrones como "término/número"
        // Patrón simple: dividir por número al final
        if (expr.contains("/")) {
            String[] partes = expr.split("\\s*\\+\\s*|\\s*-\\s*");
            StringBuilder resultado = new StringBuilder();
            boolean primero = true;

            for (String parte : partes) {
                if (parte.trim().isEmpty()) continue;

                String parteProcesada = parte.trim();

                if (parteProcesada.contains("/")) {
                    String[] divisionPartes = parteProcesada.split("/", 2);
                    if (divisionPartes.length == 2) {
                        try {
                            double divisor = Double.parseDouble(divisionPartes[1].trim());
                            double multiplicador = 1.0 / divisor;
                            parteProcesada = "(" + divisionPartes[0].trim() + ")*" + multiplicador;
                        } catch (NumberFormatException e) {
                            // Si no es un número simple, dejar como está
                        }
                    }
                }

                if (!primero) {
                    // Detectar si necesitamos agregar signo
                    if (!expr.substring(expr.indexOf(parte) - 1, expr.indexOf(parte)).matches("[+-]")) {
                        resultado.append("+");
                    }
                }
                resultado.append(parteProcesada);
                primero = false;
            }

            return resultado.toString();
        }

        return expr;
    }

    // Getters
    public double getLimiteInferior() {
        return limiteInferior;
    }

    public double getLimiteSuperior() {
        return limiteSuperior;
    }
}
