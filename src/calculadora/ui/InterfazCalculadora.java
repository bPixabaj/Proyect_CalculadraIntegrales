package calculadora.ui;

import calculadora.logic.Derivada;
import calculadora.logic.Integral;
import calculadora.model.OperacionMatematica;
import calculadora.utils.AnalizadorMatematico;
import javax.swing.*;
import java.awt.*;

/**
 * Interfaz gráfica principal de la calculadora de derivadas e integrales
 */
public class InterfazCalculadora extends javax.swing.JFrame {

    /**
     * Constructor de la interfaz
     */
    public InterfazCalculadora() {
        initComponents();
        setLocationRelativeTo(null); // Centrar ventana
        configurarEstilos();
    }

    /**
     * Configura estilos adicionales de la interfaz
     */
    private void configurarEstilos() {
        // Configurar área de texto como no editable
        txtResultado.setEditable(false);
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);
    }

    /**
     * Inicializa los componentes de la interfaz
     * Este método es generado automáticamente por NetBeans Form Editor
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtFuncion = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cmbVariable = new javax.swing.JComboBox<>();
        btnDerivar = new javax.swing.JButton();
        btnIntegrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtResultado = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        btnAyuda = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Calculadora de Derivadas e Integrales");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(240, 240, 240));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24));
        jLabel1.setForeground(new java.awt.Color(0, 102, 204));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Calculadora de Derivadas e Integrales");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14));
        jLabel2.setText("Ingrese la función:");

        txtFuncion.setFont(new java.awt.Font("Consolas", 0, 14));
        txtFuncion.setText("x^2");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14));
        jLabel3.setText("Variable:");

        cmbVariable.setFont(new java.awt.Font("Segoe UI", 0, 14));
        cmbVariable.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "x", "y" }));

        btnDerivar.setBackground(new java.awt.Color(0, 153, 51));
        btnDerivar.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnDerivar.setForeground(new java.awt.Color(255, 255, 255));
        btnDerivar.setText("Derivar");
        btnDerivar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDerivar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDerivarActionPerformed(evt);
            }
        });

        btnIntegrar.setBackground(new java.awt.Color(0, 102, 204));
        btnIntegrar.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnIntegrar.setForeground(new java.awt.Color(255, 255, 255));
        btnIntegrar.setText("Integrar");
        btnIntegrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnIntegrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIntegrarActionPerformed(evt);
            }
        });

        btnLimpiar.setBackground(new java.awt.Color(255, 153, 0));
        btnLimpiar.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnSalir.setBackground(new java.awt.Color(204, 0, 0));
        btnSalir.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnSalir.setForeground(new java.awt.Color(255, 255, 255));
        btnSalir.setText("Salir");
        btnSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });

        txtResultado.setColumns(20);
        txtResultado.setFont(new java.awt.Font("Consolas", 0, 13));
        txtResultado.setRows(5);
        txtResultado.setText("Resultado aparecerá aquí...");
        jScrollPane1.setViewportView(txtResultado);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14));
        jLabel4.setText("Resultado:");

        btnAyuda.setBackground(new java.awt.Color(102, 102, 102));
        btnAyuda.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnAyuda.setForeground(new java.awt.Color(255, 255, 255));
        btnAyuda.setText("?");
        btnAyuda.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAyuda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAyudaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtFuncion)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(cmbVariable, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnAyuda, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnDerivar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnIntegrar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnSalir, javax.swing.GroupLayout.DEFAULT_SIZE, 129, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1))
                .addGap(20, 20, 20))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtFuncion, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cmbVariable, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAyuda, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDerivar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnIntegrar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }

    /**
     * Acción del botón Derivar
     */
    private void btnDerivarActionPerformed(java.awt.event.ActionEvent evt) {
        String funcion = txtFuncion.getText().trim();
        String variable = cmbVariable.getSelectedItem().toString();

        if (funcion.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Por favor ingrese una función",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!AnalizadorMatematico.validarExpresion(funcion)) {
            JOptionPane.showMessageDialog(this,
                "La expresión ingresada no es válida",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        OperacionMatematica derivada = new Derivada(funcion, variable);
        String resultado = derivada.calcular();

        txtResultado.setText("Función: " + funcion + "\n" +
                            "Variable: " + variable + "\n\n" +
                            "Derivada:\n" +
                            "d/d" + variable + "[" + funcion + "] = " + resultado);
    }

    /**
     * Acción del botón Integrar
     */
    private void btnIntegrarActionPerformed(java.awt.event.ActionEvent evt) {
        String funcion = txtFuncion.getText().trim();
        String variable = cmbVariable.getSelectedItem().toString();

        if (funcion.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Por favor ingrese una función",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!AnalizadorMatematico.validarExpresion(funcion)) {
            JOptionPane.showMessageDialog(this,
                "La expresión ingresada no es válida",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        OperacionMatematica integral = new Integral(funcion, variable);
        String resultado = integral.calcular();

        txtResultado.setText("Función: " + funcion + "\n" +
                            "Variable: " + variable + "\n\n" +
                            "Integral:\n" +
                            "∫[" + funcion + "]d" + variable + " = " + resultado);
    }

    /**
     * Acción del botón Limpiar
     */
    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {
        txtFuncion.setText("");
        txtResultado.setText("Resultado aparecerá aquí...");
        cmbVariable.setSelectedIndex(0);
        txtFuncion.requestFocus();
    }

    /**
     * Acción del botón Salir
     */
    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {
        int opcion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro que desea salir?",
            "Confirmar salida",
            JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    /**
     * Acción del botón Ayuda
     */
    private void btnAyudaActionPerformed(java.awt.event.ActionEvent evt) {
        String ayuda = AnalizadorMatematico.obtenerAyudaSintaxis();
        JOptionPane.showMessageDialog(this,
            ayuda,
            "Ayuda - Sintaxis",
            JOptionPane.INFORMATION_MESSAGE);
    }

    // Variables de la interfaz
    private javax.swing.JButton btnAyuda;
    private javax.swing.JButton btnDerivar;
    private javax.swing.JButton btnIntegrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JComboBox<String> cmbVariable;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtFuncion;
    private javax.swing.JTextArea txtResultado;
}
