package calculadora.model;

/**
 * Clase abstracta base para operaciones matemáticas
 * Implementa el patrón Template Method
 */
public abstract class OperacionMatematica {
    protected String funcion;
    protected String variable;

    /**
     * Constructor de la operación matemática
     * @param funcion La función matemática como cadena
     * @param variable La variable de derivación/integración (x o y)
     */
    public OperacionMatematica(String funcion, String variable) {
        this.funcion = funcion;
        this.variable = variable;
    }

    /**
     * Método abstracto que debe implementar cada operación concreta
     * @return El resultado de la operación como cadena
     */
    public abstract String calcular();

    // Getters y setters
    public String getFuncion() {
        return funcion;
    }

    public void setFuncion(String funcion) {
        this.funcion = funcion;
    }

    public String getVariable() {
        return variable;
    }

    public void setVariable(String variable) {
        this.variable = variable;
    }
}
