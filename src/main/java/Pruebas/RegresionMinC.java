/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Pruebas;

import Implementaciones.RegresionMinCuad;
import Implementaciones.SolucionEcuaciones;
import java.awt.Color;
import javax.swing.JOptionPane;
import static javax.swing.SwingConstants.CENTER;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Emma
 */
public class RegresionMinC extends javax.swing.JFrame {

    private RegresionMinCuad regresion;
   
    public RegresionMinC() {
        
        initComponents();
   
        personalizarTabla2();
         personalizarTabla1();
        
        regresion = new RegresionMinCuad();
        cmbMetodo.addItem("Seleccione tipo de regresión");
        cmbMetodo.addItem("Regresión Lineal (grado 1)");
        cmbMetodo.addItem("Regresión Polinomial (grado 2)");
        cmbMetodo.addItem("Regresión Lineal Múltiple");
        
         
    }
private void personalizarTabla1() {
    javax.swing.table.JTableHeader header = tblpuntos.getTableHeader();
    header.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table,
                                                               Object value,
                                                               boolean isSelected,
                                                               boolean hasFocus,
                                                               int row,
                                                               int column) {
            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            c.setBackground(new java.awt.Color(102, 0, 153)); 
            c.setForeground(java.awt.Color.WHITE);
            setHorizontalAlignment(CENTER);
            setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
            return c;
        }
    });

    tblpuntos.setBackground(java.awt.Color.WHITE);
    tblpuntos.setGridColor(new java.awt.Color(220, 220, 220));
    tblpuntos.setRowHeight(28);
    tblpuntos.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

    tblpuntos.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table,
                                                               Object value,
                                                               boolean isSelected,
                                                               boolean hasFocus,
                                                               int row,
                                                               int column) {
            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            if (!isSelected) {
                c.setBackground(row % 2 == 0 ? java.awt.Color.WHITE : new java.awt.Color(245, 245, 245));
            } else {
                c.setBackground(new java.awt.Color(204, 229, 255));
            }
            setHorizontalAlignment(CENTER);
            return c;
        }
    });
}
private void personalizarTabla2() {
    javax.swing.table.JTableHeader header = tblResultadosP.getTableHeader();
    header.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table,
                                                               Object value,
                                                               boolean isSelected,
                                                               boolean hasFocus,
                                                               int row,
                                                               int column) {
            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            c.setBackground(new java.awt.Color(102, 0, 153)); 
            c.setForeground(java.awt.Color.WHITE);
            setHorizontalAlignment(CENTER);
            setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
            return c;
        }
    });

    tblResultadosP.setBackground(java.awt.Color.WHITE);
    tblResultadosP.setGridColor(new java.awt.Color(220, 220, 220));
    tblResultadosP.setRowHeight(28);
    tblResultadosP.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

    tblResultadosP.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table,
                                                               Object value,
                                                               boolean isSelected,
                                                               boolean hasFocus,
                                                               int row,
                                                               int column) {
            java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            if (!isSelected) {
                c.setBackground(row % 2 == 0 ? java.awt.Color.WHITE : new java.awt.Color(245, 245, 245));
            } else {
                c.setBackground(new java.awt.Color(204, 229, 255));
            }
            setHorizontalAlignment(CENTER);
            return c;
        }
    });
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        cmbMetodo = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblpuntos = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblResultadosP = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtResultado = new javax.swing.JTextArea();
        Pcalcular = new javax.swing.JPanel();
        btnCalcular = new javax.swing.JButton();
        Plimpiar = new javax.swing.JPanel();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(102, 0, 102));

        jLabel5.setFont(new java.awt.Font("Rockwell Condensed", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/java/Other sources/maths (4).png"))); // NOI18N
        jLabel5.setText("Metodos de Regresion de Minimos Cuadrados");
        jLabel5.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        jLabel5.setIconTextGap(15);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(167, 167, 167))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(35, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(32, 32, 32))
        );

        jLabel1.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        jLabel1.setText("Seleccionar Metodo:");

        cmbMetodo.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        cmbMetodo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbMetodoActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        jLabel2.setText("Ingresar los puntos X Y:");

        tblpuntos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "X", "Y"
            }
        ));
        jScrollPane1.setViewportView(tblpuntos);

        tblResultadosP.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Xi", "Yi", "Xi2", "Xi * Yi"
            }
        ));
        jScrollPane2.setViewportView(tblResultadosP);

        jLabel4.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        jLabel4.setText("Resultados:");

        txtResultado.setColumns(20);
        txtResultado.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtResultado.setRows(5);
        jScrollPane3.setViewportView(txtResultado);

        Pcalcular.setBackground(new java.awt.Color(102, 0, 102));

        btnCalcular.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        btnCalcular.setForeground(new java.awt.Color(255, 255, 255));
        btnCalcular.setIcon(new javax.swing.ImageIcon(getClass().getResource("/java/Other sources/calculator (1).png"))); // NOI18N
        btnCalcular.setText("Calcular");
        btnCalcular.setBorder(null);
        btnCalcular.setBorderPainted(false);
        btnCalcular.setContentAreaFilled(false);
        btnCalcular.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCalcular.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        btnCalcular.setIconTextGap(10);
        btnCalcular.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnCalcularMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnCalcularMouseExited(evt);
            }
        });
        btnCalcular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalcularActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PcalcularLayout = new javax.swing.GroupLayout(Pcalcular);
        Pcalcular.setLayout(PcalcularLayout);
        PcalcularLayout.setHorizontalGroup(
            PcalcularLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnCalcular, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE)
        );
        PcalcularLayout.setVerticalGroup(
            PcalcularLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PcalcularLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnCalcular, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        Plimpiar.setBackground(new java.awt.Color(102, 0, 102));

        btnLimpiar.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/java/Other sources/trash (2).png"))); // NOI18N
        btnLimpiar.setText("Limpiar");
        btnLimpiar.setBorder(null);
        btnLimpiar.setBorderPainted(false);
        btnLimpiar.setContentAreaFilled(false);
        btnLimpiar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLimpiar.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        btnLimpiar.setIconTextGap(10);
        btnLimpiar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnLimpiarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLimpiarMouseExited(evt);
            }
        });
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PlimpiarLayout = new javax.swing.GroupLayout(Plimpiar);
        Plimpiar.setLayout(PlimpiarLayout);
        PlimpiarLayout.setHorizontalGroup(
            PlimpiarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnLimpiar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
        );
        PlimpiarLayout.setVerticalGroup(
            PlimpiarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PlimpiarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbMetodo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel2)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                            .addComponent(Pcalcular, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Plimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 646, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(cmbMetodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(Pcalcular, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Plimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(jLabel2)
                        .addGap(45, 45, 45)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(23, 23, 23))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalcularActionPerformed
                                                 
    
        try {
            String metodo = cmbMetodo.getSelectedItem().toString();
            DefaultTableModel model = (DefaultTableModel) tblpuntos.getModel();

            int filas = model.getRowCount();
            int columnas = model.getColumnCount();
            double[][] puntos = new double[filas][columnas];

            for (int i = 0; i < filas; i++) {
                for (int j = 0; j < columnas; j++) {
                    Object val = model.getValueAt(i, j);
                    if (val != null && !val.toString().isEmpty())
                        puntos[i][j] = Double.parseDouble(val.toString());
                }
            }

            txtResultado.setText("");
            DefaultTableModel tablaRes = new DefaultTableModel();

            if (metodo.contains("Lineal (grado 1)")) {
                double[] coef = regresion.regresionPolinomial(puntos, 1);
                txtResultado.append("REGRESION LINEAL (GRADO 1)\n");
               llenarTablaLineal(puntos, tablaRes);
                txtResultado.append("\nEcuacion: y = %.4f + %.4f*x\n"
                        .formatted(coef[0], coef[1]));

            } else if (metodo.contains("Polinomial (grado 2)")) {
                double[] coef = regresion.regresionPolinomial(puntos, 2);
                txtResultado.append("REGRESION POLINOMIAL (GRADO 2)\n");
               llenarTablaPolinomial(puntos, tablaRes);
                txtResultado.append("\nEcuacion: y = %.4f + %.4f*x + %.4f*x²\n"
                        .formatted(coef[0], coef[1], coef[2]));

            } else if (metodo.contains("Lineal Multiple")) {
                double[] coef = regresion.regresionLinealMultiple(puntos);
                txtResultado.append("REGRESION LINEAL MULTIPLE ==\n");
                txtResultado.append("\nEcuacion: y = %.4f + %.4f*x1 + %.4f*x2\n"
                        .formatted(coef[0], coef[1], coef[2]));
                llenarTablaRLM(puntos, tablaRes);

            } else {
                JOptionPane.showMessageDialog(this, "Selecciona un tipo de regresion valido.");
                return;
            }

            tblResultadosP.setModel(tablaRes);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    
    }//GEN-LAST:event_btnCalcularActionPerformed
 

      
    private void cmbMetodoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbMetodoActionPerformed
    
        String metodo = cmbMetodo.getSelectedItem().toString();
        DefaultTableModel model = new DefaultTableModel();

        if (metodo.contains("Lineal (grado 1)")) {
            model.setColumnIdentifiers(new String[]{"x", "y"});
            double[][] puntos = {
                {1, 9.9}, {2, 9.0}, {3, 8.1}, {4, 7.1}, {5, 6.2},
                {6, 5.3}, {7, 4.4}, {8, 3.6}, {9, 2.7}, {10, 1.8},
                {11, 1.0}, {12, -0.7}, {13, -1.5}, {14, -2.3}
            };
            for (double[] p : puntos) model.addRow(new Object[]{p[0], p[1]});

        } else if (metodo.contains("Polinomial (grado 2)")) {
            model.setColumnIdentifiers(new String[]{"x", "y"});
            double[][] puntos = {
                {0, 1.2}, {2, 0.6}, {4, 0.4}, {6, -0.2}, {9, 0},
                {11, -0.6}, {13, -0.4}, {15, -0.2}, {17, -0.4},
                {19, 0.2}, {23, 0.4}, {25, 1.2}
            };
            for (double[] p : puntos) model.addRow(new Object[]{p[0], p[1]});

        } else if (metodo.contains("Lineal Multiple")) {
            model.setColumnIdentifiers(new String[]{"x1", "x2", "y"});
            double[][] puntos = {
                {1, 1, 18}, {1, 2, 12.8}, {2, 1, 25.7}, {2, 2, 20.6},
                {3, 1, 35.0}, {3, 2, 29.8}, {4, 1, 45.5}, {4, 2, 40.3}
            };
            for (double[] p : puntos) model.addRow(new Object[]{p[0], p[1], p[2]});
        }

        tblpuntos.setModel(model);
    
    
    }//GEN-LAST:event_cmbMetodoActionPerformed

private void llenarTablaLineal(double[][] puntos, DefaultTableModel model) {
    model.setColumnIdentifiers(new String[]{"xi", "yi", "xi²", "xi*yi"});
    model.setRowCount(0);

    double sumX = 0, sumY = 0, sumX2 = 0, sumXY = 0;

    for (double[] p : puntos) {
        double x = p[0];
        double y = p[1];
        double x2 = x * x;
        double xy = x * y;

        model.addRow(new Object[]{
            String.format("%.4f", x),
            String.format("%.4f", y),
            String.format("%.4f", x2),
            String.format("%.4f", xy)
        });

        sumX += x;
        sumY += y;
        sumX2 += x2;
        sumXY += xy;
    }

    model.addRow(new Object[]{
        "Σ = " + String.format("%.4f", sumX),
        String.format("%.4f", sumY),
        String.format("%.4f", sumX2),
        String.format("%.4f", sumXY)
    });

    txtResultado.append("\nREGRESION LINEAL SIMPLE\n\n");
    txtResultado.append("Sumas:\n");
    txtResultado.append(String.format("Σx   = %.6f\n", sumX));
    txtResultado.append(String.format("Σy   = %.6f\n", sumY));
    txtResultado.append(String.format("Σx²  = %.6f\n", sumX2));
    txtResultado.append(String.format("Σxy  = %.6f\n", sumXY));

    double n = puntos.length;
    double[][] M = {
        {n, sumX, sumY},
        {sumX, sumX2, sumXY}
    };

    txtResultado.append("\nMatriz Ampliada:\n");
    for (double[] fila : M) {
        for (double val : fila)
            txtResultado.append(String.format("%10.6f ", val));
        txtResultado.append("\n");
    }

    SolucionEcuaciones solver = new SolucionEcuaciones();
    double[] x = new double[M.length];
    solver.gaussJordan(M, x);

    txtResultado.append("\nPasos Gauss-Jordan:\n");
    for (String paso : solver.obtenerPasos())
        txtResultado.append(paso + "\n");

    txtResultado.append("\nEcuacion final:\n");
    txtResultado.append(String.format("ŷ = %.6f + (%.6f)x\n", x[0], x[1]));
}


private void llenarTablaPolinomial(double[][] puntos, DefaultTableModel model) {
    model.setColumnIdentifiers(new String[]{"xi", "yi", "xi²", "xi³", "xi⁴", "xi*yi", "xi²*yi"});
    model.setRowCount(0);

    double sumX = 0, sumY = 0, sumX2 = 0, sumX3 = 0, sumX4 = 0;
    double sumXY = 0, sumX2Y = 0;

    for (double[] p : puntos) {
        double x = p[0];
        double y = p[1];
        double x2 = x * x;
        double x3 = x2 * x;
        double x4 = x3 * x;
        double xy = x * y;
        double x2y = x2 * y;

        model.addRow(new Object[]{
            String.format("%.4f", x),
            String.format("%.4f", y),
            String.format("%.4f", x2),
            String.format("%.4f", x3),
            String.format("%.4f", x4),
            String.format("%.4f", xy),
            String.format("%.4f", x2y)
        });

        sumX += x;
        sumY += y;
        sumX2 += x2;
        sumX3 += x3;
        sumX4 += x4;
        sumXY += xy;
        sumX2Y += x2y;
    }

    model.addRow(new Object[]{
        "Σ = " + String.format("%.4f", sumX),
        String.format("%.4f", sumY),
        String.format("%.4f", sumX2),
        String.format("%.4f", sumX3),
        String.format("%.4f", sumX4),
        String.format("%.4f", sumXY),
        String.format("%.4f", sumX2Y)
    });

    txtResultado.append("\nREGRESION POLINOMIAL (PARABOLICA)\n\n");
    txtResultado.append("Sumas:\n");
    txtResultado.append(String.format("Σx   = %.6f\n", sumX));
    txtResultado.append(String.format("Σy   = %.6f\n", sumY));
    txtResultado.append(String.format("Σx²  = %.6f\n", sumX2));
    txtResultado.append(String.format("Σx³  = %.6f\n", sumX3));
    txtResultado.append(String.format("Σx⁴  = %.6f\n", sumX4));
    txtResultado.append(String.format("Σxy  = %.6f\n", sumXY));
    txtResultado.append(String.format("Σx²y = %.6f\n", sumX2Y));

    double n = puntos.length;
    double[][] M = {
        {n, sumX, sumX2, sumY},
        {sumX, sumX2, sumX3, sumXY},
        {sumX2, sumX3, sumX4, sumX2Y}
    };

    txtResultado.append("\n\nMatriz Ampliada:\n");
    for (double[] fila : M) {
        for (double val : fila)
            txtResultado.append(String.format("%10.6f ", val));
        txtResultado.append("\n");
    }

    SolucionEcuaciones solver = new SolucionEcuaciones();
    double[] x = new double[M.length];
    solver.gaussJordan(M, x);

    txtResultado.append("\nPasos Gauss-Jordan:\n");
    for (String paso : solver.obtenerPasos())
        txtResultado.append(paso + "\n");

    txtResultado.append("\nEcuacion final:\n");
    txtResultado.append(String.format("ŷ = %.6f + (%.6f)x + (%.6f)x²\n", x[0], x[1], x[2]));
}


private void llenarTablaRLM(double[][] puntos, DefaultTableModel model) {
    model.setColumnIdentifiers(new String[]{
        "x1i", "x2i", "yi", "x1i²", "x2i²", "x1i*x2i", "x1i*yi", "x2i*yi"
    });
    model.setRowCount(0);

    double sumX1 = 0, sumX2 = 0, sumY = 0;
    double sumX1_2 = 0, sumX2_2 = 0, sumX1X2 = 0, sumX1Y = 0, sumX2Y = 0;

    for (double[] p : puntos) {
        double x1 = p[0];
        double x2 = p[1];
        double y = p[2];

        double x1_2 = x1 * x1;
        double x2_2 = x2 * x2;
        double x1x2 = x1 * x2;
        double x1y = x1 * y;
        double x2y = x2 * y;

        model.addRow(new Object[]{
            String.format("%.4f", x1),
            String.format("%.4f", x2),
            String.format("%.4f", y),
            String.format("%.4f", x1_2),
            String.format("%.4f", x2_2),
            String.format("%.4f", x1x2),
            String.format("%.4f", x1y),
            String.format("%.4f", x2y)
        });

        sumX1 += x1;
        sumX2 += x2;
        sumY += y;
        sumX1_2 += x1_2;
        sumX2_2 += x2_2;
        sumX1X2 += x1x2;
        sumX1Y += x1y;
        sumX2Y += x2y;
    }

    txtResultado.append("\nREGRESION LINEAL MULTIPLE\n\n");
    txtResultado.append("Sumas:\n");
    txtResultado.append(String.format("Σx1    = %.6f\n", sumX1));
    txtResultado.append(String.format("Σx2    = %.6f\n", sumX2));
    txtResultado.append(String.format("Σy     = %.6f\n", sumY));
    txtResultado.append(String.format("Σx1²   = %.6f\n", sumX1_2));
    txtResultado.append(String.format("Σx2²   = %.6f\n", sumX2_2));
    txtResultado.append(String.format("Σx1x2  = %.6f\n", sumX1X2));
    txtResultado.append(String.format("Σx1y   = %.6f\n", sumX1Y));
    txtResultado.append(String.format("Σx2y   = %.6f\n", sumX2Y));

    double[][] M = {
        {puntos.length, sumX1, sumX2, sumY},
        {sumX1, sumX1_2, sumX1X2, sumX1Y},
        {sumX2, sumX1X2, sumX2_2, sumX2Y}
    };

    txtResultado.append("\n\nMatriz Ampliada:\n");
    for (double[] fila : M) {
        for (double val : fila)
            txtResultado.append(String.format("%10.6f ", val));
        txtResultado.append("\n");
    }

    SolucionEcuaciones solver = new SolucionEcuaciones();
    double[] x = new double[M.length];
    solver.gaussJordan(M, x);

    txtResultado.append("\nPasos Gauss-Jordan:\n");
    for (String paso : solver.obtenerPasos())
        txtResultado.append(paso + "\n");

    txtResultado.append("\nEcuacion final:\n");
    txtResultado.append(String.format("ŷ = %.6f + (%.6f)x1 + (%.6f)x2\n", x[0], x[1], x[2]));
}


    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtResultado.setText("");
        tblpuntos.setModel(new DefaultTableModel());
        tblResultadosP.setModel(new DefaultTableModel());
        cmbMetodo.setSelectedIndex(0);
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnCalcularMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCalcularMouseEntered
        Pcalcular.setBackground(new Color(179,0,179));
    }//GEN-LAST:event_btnCalcularMouseEntered

    private void btnCalcularMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCalcularMouseExited
           Pcalcular.setBackground(new Color(102,0,102));
    }//GEN-LAST:event_btnCalcularMouseExited

    private void btnLimpiarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLimpiarMouseEntered
        Plimpiar.setBackground(new Color(179,0,179));
    }//GEN-LAST:event_btnLimpiarMouseEntered

    private void btnLimpiarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLimpiarMouseExited
        Plimpiar.setBackground(new Color(102,0,102));
    }//GEN-LAST:event_btnLimpiarMouseExited

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(RegresionMinC.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RegresionMinC.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RegresionMinC.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RegresionMinC.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RegresionMinC().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Pcalcular;
    private javax.swing.JPanel Plimpiar;
    private javax.swing.JButton btnCalcular;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JComboBox<String> cmbMetodo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable tblResultadosP;
    private javax.swing.JTable tblpuntos;
    private javax.swing.JTextArea txtResultado;
    // End of variables declaration//GEN-END:variables
}
