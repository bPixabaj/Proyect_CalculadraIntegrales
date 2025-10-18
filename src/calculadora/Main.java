package calculadora;

import calculadora.ui.InterfazCalculadoraMejorada;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/**
 * Clase principal del proyecto
 * Punto de entrada de la aplicación
 *
 * @author Byron
 * @version 2.0 - Versión Completa
 */
public class Main {

    /**
     * Método principal que inicia la aplicación
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        // Configurar el Look and Feel del sistema
        configurarLookAndFeel();

        // Ejecutar la interfaz gráfica en el hilo de eventos de Swing
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                InterfazCalculadoraMejorada interfaz = new InterfazCalculadoraMejorada();
                interfaz.setVisible(true);
            }
        });
    }

    /**
     * Configura el Look and Feel de la aplicación
     * Intenta usar el Look and Feel nativo del sistema operativo
     */
    private static void configurarLookAndFeel() {
        try {
            // Intentar usar el Look and Feel del sistema
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException |
                 IllegalAccessException | UnsupportedLookAndFeelException ex) {
            // Si falla, usar el Look and Feel por defecto
            System.err.println("No se pudo configurar el Look and Feel del sistema");
            System.err.println("Usando Look and Feel por defecto");
        }
    }
}
