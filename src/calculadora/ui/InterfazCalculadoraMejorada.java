package calculadora.ui;

import calculadora.logic.Derivada;
import calculadora.logic.DerivadaEnPunto;
import calculadora.logic.Integral;
import calculadora.logic.IntegralDefinida;
import calculadora.model.OperacionMatematica;
import calculadora.utils.AnalizadorMatematico;
import javax.swing.*;
import java.awt.*;

/**
 * Interfaz gráfica mejorada de la calculadora de derivadas e integrales
 * Incluye funcionalidad completa: derivadas simples y en puntos, integrales indefinidas y definidas
 */
public class InterfazCalculadoraMejorada extends javax.swing.JFrame {

    /**
     * Constructor de la interfaz
     */
    public InterfazCalculadoraMejorada() {
        initComponents();
        setLocationRelativeTo(null); // Centrar ventana
        configurarEstilos();
    }

    /**
     * Configura estilos adicionales de la interfaz
     */
    private void configurarEstilos() {
        txtResultado.setEditable(false);
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);

        // Configurar campos numéricos con valores por defecto
        txtPunto.setText("0");
        txtLimiteInferior.setText("0");
        txtLimiteSuperior.setText("1");
    }

    /**
     * Inicializa los componentes de la interfaz
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        // Panel de función
        panelFuncion = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtFuncion = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cmbVariable = new javax.swing.JComboBox<>();
        btnAyuda = new javax.swing.JButton();

        // Panel de parámetros
        panelParametros = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        txtPunto = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtLimiteInferior = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtLimiteSuperior = new javax.swing.JTextField();

        // Panel de botones de operaciones
        panelOperaciones = new javax.swing.JPanel();
        btnDerivar = new javax.swing.JButton();
        btnDerivarPunto = new javax.swing.JButton();
        btnIntegrarIndefinida = new javax.swing.JButton();
        btnIntegrarDefinida = new javax.swing.JButton();

        // Panel de botones de control
        panelControl = new javax.swing.JPanel();
        btnLimpiar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();

        // Panel de resultado
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtResultado = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Calculadora de Derivadas e Integrales - Versión Completa");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(240, 240, 240));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 22));
        jLabel1.setForeground(new java.awt.Color(0, 102, 204));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Calculadora de Derivadas e Integrales - Completa");

        // Panel de función
        panelFuncion.setBackground(new java.awt.Color(250, 250, 250));
        panelFuncion.setBorder(javax.swing.BorderFactory.createTitledBorder(
            javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 102, 204)),
            "Función",
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
            javax.swing.border.TitledBorder.DEFAULT_POSITION,
            new java.awt.Font("Segoe UI", 1, 12),
            new java.awt.Color(0, 102, 204)));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 13));
        jLabel2.setText("f(x) =");

        txtFuncion.setFont(new java.awt.Font("Consolas", 0, 14));
        txtFuncion.setText("x^2");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 13));
        jLabel3.setText("Variable:");

        cmbVariable.setFont(new java.awt.Font("Segoe UI", 0, 13));
        cmbVariable.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "x", "y" }));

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

        javax.swing.GroupLayout panelFuncionLayout = new javax.swing.GroupLayout(panelFuncion);
        panelFuncion.setLayout(panelFuncionLayout);
        panelFuncionLayout.setHorizontalGroup(
            panelFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFuncionLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtFuncion, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbVariable, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnAyuda, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelFuncionLayout.setVerticalGroup(
            panelFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFuncionLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelFuncionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtFuncion, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(cmbVariable, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAyuda, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        // Panel de parámetros
        panelParametros.setBackground(new java.awt.Color(250, 250, 250));
        panelParametros.setBorder(javax.swing.BorderFactory.createTitledBorder(
            javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 51)),
            "Parámetros",
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
            javax.swing.border.TitledBorder.DEFAULT_POSITION,
            new java.awt.Font("Segoe UI", 1, 12),
            new java.awt.Color(0, 153, 51)));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 13));
        jLabel4.setText("Punto (para derivada):");

        txtPunto.setFont(new java.awt.Font("Consolas", 0, 13));
        txtPunto.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 13));
        jLabel5.setText("Límite inferior:");

        txtLimiteInferior.setFont(new java.awt.Font("Consolas", 0, 13));
        txtLimiteInferior.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 13));
        jLabel6.setText("Límite superior:");

        txtLimiteSuperior.setFont(new java.awt.Font("Consolas", 0, 13));
        txtLimiteSuperior.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        javax.swing.GroupLayout panelParametrosLayout = new javax.swing.GroupLayout(panelParametros);
        panelParametros.setLayout(panelParametrosLayout);
        panelParametrosLayout.setHorizontalGroup(
            panelParametrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelParametrosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPunto, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtLimiteInferior, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtLimiteSuperior, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelParametrosLayout.setVerticalGroup(
            panelParametrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelParametrosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelParametrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtPunto, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(txtLimiteInferior, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(txtLimiteSuperior, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        // Panel de operaciones
        panelOperaciones.setBackground(new java.awt.Color(240, 240, 240));

        btnDerivar.setBackground(new java.awt.Color(0, 153, 51));
        btnDerivar.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnDerivar.setForeground(new java.awt.Color(255, 255, 255));
        btnDerivar.setText("<html><center>Derivar<br/>(Simbólica)</center></html>");
        btnDerivar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDerivar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDerivarActionPerformed(evt);
            }
        });

        btnDerivarPunto.setBackground(new java.awt.Color(0, 120, 40));
        btnDerivarPunto.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnDerivarPunto.setForeground(new java.awt.Color(255, 255, 255));
        btnDerivarPunto.setText("<html><center>Derivar en<br/>Punto</center></html>");
        btnDerivarPunto.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDerivarPunto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDerivarPuntoActionPerformed(evt);
            }
        });

        btnIntegrarIndefinida.setBackground(new java.awt.Color(0, 102, 204));
        btnIntegrarIndefinida.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnIntegrarIndefinida.setForeground(new java.awt.Color(255, 255, 255));
        btnIntegrarIndefinida.setText("<html><center>Integrar<br/>(Indefinida)</center></html>");
        btnIntegrarIndefinida.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnIntegrarIndefinida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIntegrarIndefinidaActionPerformed(evt);
            }
        });

        btnIntegrarDefinida.setBackground(new java.awt.Color(0, 80, 160));
        btnIntegrarDefinida.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnIntegrarDefinida.setForeground(new java.awt.Color(255, 255, 255));
        btnIntegrarDefinida.setText("<html><center>Integrar<br/>(Definida)</center></html>");
        btnIntegrarDefinida.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnIntegrarDefinida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIntegrarDefinidaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelOperacionesLayout = new javax.swing.GroupLayout(panelOperaciones);
        panelOperaciones.setLayout(panelOperacionesLayout);
        panelOperacionesLayout.setHorizontalGroup(
            panelOperacionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOperacionesLayout.createSequentialGroup()
                .addComponent(btnDerivar, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnDerivarPunto, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnIntegrarIndefinida, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnIntegrarDefinida, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        panelOperacionesLayout.setVerticalGroup(
            panelOperacionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOperacionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnDerivar, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnDerivarPunto, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnIntegrarIndefinida, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnIntegrarDefinida, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        // Panel de control
        panelControl.setBackground(new java.awt.Color(240, 240, 240));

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

        javax.swing.GroupLayout panelControlLayout = new javax.swing.GroupLayout(panelControl);
        panelControl.setLayout(panelControlLayout);
        panelControlLayout.setHorizontalGroup(
            panelControlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelControlLayout.createSequentialGroup()
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        panelControlLayout.setVerticalGroup(
            panelControlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelControlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        // Resultado
        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel7.setText("Resultado:");

        txtResultado.setColumns(20);
        txtResultado.setFont(new java.awt.Font("Consolas", 0, 13));
        txtResultado.setRows(5);
        txtResultado.setText("Bienvenido a la Calculadora Completa de Derivadas e Integrales\n\nFuncionalidades:\n• Derivadas simbólicas\n• Derivadas en un punto específico\n• Integrales indefinidas\n• Integrales definidas\n\nSelecciona una operación para comenzar.");
        jScrollPane1.setViewportView(txtResultado);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelFuncion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelParametros, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelOperaciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelControl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel7)
                    .addComponent(jScrollPane1))
                .addGap(20, 20, 20))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGap(15, 15, 15)
                .addComponent(panelFuncion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(panelParametros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(panelOperaciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(panelControl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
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

    // Event handlers

    private void btnDerivarActionPerformed(java.awt.event.ActionEvent evt) {
        String funcion = txtFuncion.getText().trim();
        String variable = cmbVariable.getSelectedItem().toString();

        if (funcion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese una función", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!AnalizadorMatematico.validarExpresion(funcion)) {
            JOptionPane.showMessageDialog(this, "La expresión ingresada no es válida", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        OperacionMatematica derivada = new Derivada(funcion, variable);
        String resultado = derivada.calcular();

        txtResultado.setText("═══ DERIVADA SIMBÓLICA ═══\n\n" +
                            "Función: f(" + variable + ") = " + funcion + "\n" +
                            "Variable: " + variable + "\n\n" +
                            "Derivada:\n" +
                            "f'(" + variable + ") = " + resultado);
    }

    private void btnDerivarPuntoActionPerformed(java.awt.event.ActionEvent evt) {
        String funcion = txtFuncion.getText().trim();
        String variable = cmbVariable.getSelectedItem().toString();
        String puntoStr = txtPunto.getText().trim();

        if (funcion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese una función", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!AnalizadorMatematico.validarExpresion(funcion)) {
            JOptionPane.showMessageDialog(this, "La expresión ingresada no es válida", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double punto = Double.parseDouble(puntoStr);
            OperacionMatematica derivada = new DerivadaEnPunto(funcion, variable, punto);
            String resultado = derivada.calcular();

            txtResultado.setText("═══ DERIVADA EN PUNTO ═══\n\n" + resultado);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El punto debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnIntegrarIndefinidaActionPerformed(java.awt.event.ActionEvent evt) {
        String funcion = txtFuncion.getText().trim();
        String variable = cmbVariable.getSelectedItem().toString();

        if (funcion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese una función", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!AnalizadorMatematico.validarExpresion(funcion)) {
            JOptionPane.showMessageDialog(this, "La expresión ingresada no es válida", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        OperacionMatematica integral = new Integral(funcion, variable);
        String resultado = integral.calcular();

        txtResultado.setText("═══ INTEGRAL INDEFINIDA ═══\n\n" +
                            "Función: f(" + variable + ") = " + funcion + "\n" +
                            "Variable: " + variable + "\n\n" +
                            "Integral:\n" +
                            "∫ " + funcion + " d" + variable + " = " + resultado);
    }

    private void btnIntegrarDefinidaActionPerformed(java.awt.event.ActionEvent evt) {
        String funcion = txtFuncion.getText().trim();
        String variable = cmbVariable.getSelectedItem().toString();
        String limInfStr = txtLimiteInferior.getText().trim();
        String limSupStr = txtLimiteSuperior.getText().trim();

        if (funcion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese una función", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!AnalizadorMatematico.validarExpresion(funcion)) {
            JOptionPane.showMessageDialog(this, "La expresión ingresada no es válida", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double limiteInferior = Double.parseDouble(limInfStr);
            double limiteSuperior = Double.parseDouble(limSupStr);

            if (limiteInferior >= limiteSuperior) {
                JOptionPane.showMessageDialog(this, "El límite inferior debe ser menor que el superior", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            OperacionMatematica integral = new IntegralDefinida(funcion, variable, limiteInferior, limiteSuperior);
            String resultado = integral.calcular();

            txtResultado.setText("═══ INTEGRAL DEFINIDA ═══\n\n" + resultado);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Los límites deben ser números válidos", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {
        txtFuncion.setText("");
        txtPunto.setText("0");
        txtLimiteInferior.setText("0");
        txtLimiteSuperior.setText("1");
        txtResultado.setText("Bienvenido a la Calculadora Completa de Derivadas e Integrales\n\nFuncionalidades:\n• Derivadas simbólicas\n• Derivadas en un punto específico\n• Integrales indefinidas\n• Integrales definidas\n\nSelecciona una operación para comenzar.");
        cmbVariable.setSelectedIndex(0);
        txtFuncion.requestFocus();
    }

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {
        int opcion = JOptionPane.showConfirmDialog(this, "¿Está seguro que desea salir?", "Confirmar salida", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private void btnAyudaActionPerformed(java.awt.event.ActionEvent evt) {
        String ayuda = AnalizadorMatematico.obtenerAyudaSintaxis() + "\n\n" +
                       "OPERACIONES DISPONIBLES:\n\n" +
                       "1. Derivar (Simbólica):\n" +
                       "   Calcula f'(x) de forma simbólica\n\n" +
                       "2. Derivar en Punto:\n" +
                       "   Calcula f'(a) = valor numérico\n" +
                       "   Usa el campo 'Punto'\n\n" +
                       "3. Integrar (Indefinida):\n" +
                       "   Calcula ∫f(x)dx = F(x) + C\n\n" +
                       "4. Integrar (Definida):\n" +
                       "   Calcula ∫[a,b]f(x)dx = F(b) - F(a)\n" +
                       "   Usa los campos 'Límite inferior' y 'superior'";
        JOptionPane.showMessageDialog(this, ayuda, "Ayuda - Sintaxis y Operaciones", JOptionPane.INFORMATION_MESSAGE);
    }

    // Variables de la interfaz
    private javax.swing.JButton btnAyuda;
    private javax.swing.JButton btnDerivar;
    private javax.swing.JButton btnDerivarPunto;
    private javax.swing.JButton btnIntegrarDefinida;
    private javax.swing.JButton btnIntegrarIndefinida;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JComboBox<String> cmbVariable;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelControl;
    private javax.swing.JPanel panelFuncion;
    private javax.swing.JPanel panelOperaciones;
    private javax.swing.JPanel panelParametros;
    private javax.swing.JTextField txtFuncion;
    private javax.swing.JTextField txtLimiteInferior;
    private javax.swing.JTextField txtLimiteSuperior;
    private javax.swing.JTextField txtPunto;
    private javax.swing.JTextArea txtResultado;
}
