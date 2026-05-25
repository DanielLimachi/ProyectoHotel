
package com.sistemadegestiondehoteleria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import javax.swing.JOptionPane;



public class ReportesEstadisticas extends javax.swing.JFrame {
    Connection cn;
    ConexionSQL cc = new ConexionSQL();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ReportesEstadisticas.class.getName());

    
    public ReportesEstadisticas() {
        initComponents();     
        configuracionInicial();
        cn = cc.conectar();
        setDefaultCloseOperation(
        javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        
    }
    public void configuracionInicial(){
        cbxTIPOREPORTE.removeAllItems();
        cbxTIPOREPORTE.addItem("Ventas totales");
        cbxTIPOREPORTE.addItem("Ventas por empleado");
        cbxTIPOREPORTE.addItem("Mayor vendedor");
    }
    public void reporteVentasEmpleado(){
        try{

        java.util.Date fechaInicio =
                jdcFECHAINICIO.getDate();

        java.util.Date fechaFin =
                jdcFECHAFIN.getDate();

        if(fechaInicio == null || fechaFin == null){

            JOptionPane.showMessageDialog(
                    null,
                    "Seleccione ambas fechas");

            return;
        }

        java.sql.Date sqlInicio =
                new java.sql.Date(
                        fechaInicio.getTime());

        java.sql.Date sqlFin =
                new java.sql.Date(
                        fechaFin.getTime());



        PreparedStatement ps =
                cn.prepareStatement(

            "SELECT empleado, "
          + "SUM(monto) AS total "

          + "FROM hospedajes "

          + "WHERE fecha_ingreso "
          + "BETWEEN ? AND ? "

          + "GROUP BY empleado"

        );

        ps.setDate(1, sqlInicio);

        ps.setDate(2, sqlFin);

        ResultSet rs = ps.executeQuery();



        String reporte =

            "====================================\n"
          + "     VENTAS POR EMPLEADO\n"
          + "====================================\n\n"

          + "Hotel Paradise\n"
          + "Av. Túpac Amaru 280, Lima\n"
          + "RUC: 20169004359\n\n"

          + "Periodo:\n"

          + sqlInicio
          + "  →  "
          + sqlFin

          + "\n\n====================================\n\n";



        while(rs.next()){

            String empleado =
                    rs.getString("empleado");

            double total =
                    rs.getDouble("total");



            reporte +=

                "Empleado: "
              + empleado

              + "\nVentas Totales: S/"
              + total

              + "\n\nDETALLE:\n\n";



            PreparedStatement psDetalle =
                    cn.prepareStatement(

                "SELECT "
              + "fecha_ingreso, "
              + "habitacion, "
              + "tipo_habitacion, "
              + "monto "

              + "FROM hospedajes "

              + "WHERE empleado = ? "

              + "AND fecha_ingreso "
              + "BETWEEN ? AND ?"

            );

            psDetalle.setString(
                    1,
                    empleado);

            psDetalle.setDate(
                    2,
                    sqlInicio);

            psDetalle.setDate(
                    3,
                    sqlFin);

            ResultSet rsDetalle =
                    psDetalle.executeQuery();



            while(rsDetalle.next()){

                reporte +=

                    rsDetalle.getDate(
                            "fecha_ingreso")

                    + " | Hab. "

                    + rsDetalle.getInt(
                            "habitacion")

                    + " | "

                    + rsDetalle.getString(
                            "tipo_habitacion")

                    + " | S/"

                    + rsDetalle.getDouble(
                            "monto")

                    + "\n";
            }

            reporte +=

                "\n====================================\n\n";
        }



        VistaReportes vr =
                new VistaReportes();

        vr.mostrarReporte(reporte);

        vr.setLocationRelativeTo(null);

        vr.setVisible(true);



    } catch(SQLException e){

        JOptionPane.showMessageDialog(
                null,
                e.getMessage()
        );
    }
    
    }
    public void reporteMayorVendedor(){

    try{

        java.util.Date fechaInicio =
                jdcFECHAINICIO.getDate();

        java.util.Date fechaFin =
                jdcFECHAFIN.getDate();

        if(fechaInicio == null || fechaFin == null){

            JOptionPane.showMessageDialog(
                    null,
                    "Seleccione ambas fechas");

            return;
        }

        java.sql.Date sqlInicio =
                new java.sql.Date(
                        fechaInicio.getTime());

        java.sql.Date sqlFin =
                new java.sql.Date(
                        fechaFin.getTime());



        PreparedStatement ps =
                cn.prepareStatement(

            "SELECT TOP 1 "
          + "empleado, "
          + "SUM(monto) AS total "
          + "FROM hospedajes "
          + "WHERE fecha_ingreso "
          + "BETWEEN ? AND ? "
          + "GROUP BY empleado "
          + "ORDER BY total DESC"

        );

        ps.setDate(1, sqlInicio);

        ps.setDate(2, sqlFin);

        ResultSet rs = ps.executeQuery();



        String reporte =

            "====================================\n"
          + "        MAYOR VENDEDOR\n"
          + "====================================\n\n"

          + "Hotel Paradise\n"
          + "Av. Túpac Amaru 280, Lima\n"
          + "RUC: 20169004359\n\n"

          + "Periodo:\n"

          + sqlInicio
          + "  →  "
          + sqlFin

          + "\n\n====================================\n\n";



        if(rs.next()){

            String mejorEmpleado =
                    rs.getString("empleado");

            double totalVentas =
                    rs.getDouble("total");



            reporte +=

                "Empleado:\n"
              + mejorEmpleado

              + "\n\nVentas Totales:\nS/"
              + totalVentas

              + "\n\n====================================\n"
              + "      DETALLE DE VENTAS\n"
              + "====================================\n\n";



            PreparedStatement psDetalle =
                    cn.prepareStatement(

                "SELECT "
              + "fecha_ingreso, "
              + "habitacion, "
              + "tipo_habitacion, "
              + "monto "

              + "FROM hospedajes "

              + "WHERE empleado = ? "

              + "AND fecha_ingreso "
              + "BETWEEN ? AND ?"

            );

            psDetalle.setString(
                    1,
                    mejorEmpleado);

            psDetalle.setDate(
                    2,
                    sqlInicio);

            psDetalle.setDate(
                    3,
                    sqlFin);

            ResultSet rsDetalle =
                    psDetalle.executeQuery();



            while(rsDetalle.next()){

                reporte +=

                    rsDetalle.getDate(
                            "fecha_ingreso")

                    + " | Hab. "

                    + rsDetalle.getInt(
                            "habitacion")

                    + " | "

                    + rsDetalle.getString(
                            "tipo_habitacion")

                    + " | S/"

                    + rsDetalle.getDouble(
                            "monto")

                    + "\n";
            }

            reporte +=
                    "\n====================================";
        }



        VistaReportes vr =
                new VistaReportes();

        vr.mostrarReporte(reporte);

        vr.setLocationRelativeTo(null);

        vr.setVisible(true);



    } catch(SQLException e){

        JOptionPane.showMessageDialog(
                null,
                e.getMessage()
        );
    }
}
    
    public void reporteVentasTotales(){
        try{

        java.util.Date fechaInicio =
                jdcFECHAINICIO.getDate();

        java.util.Date fechaFin =
                jdcFECHAFIN.getDate();

        if(fechaInicio == null || fechaFin == null){

            JOptionPane.showMessageDialog(
                    null,
                    "Seleccione ambas fechas");

            return;
        }

        java.sql.Date sqlInicio =
                new java.sql.Date(
                        fechaInicio.getTime());

        java.sql.Date sqlFin =
                new java.sql.Date(
                        fechaFin.getTime());



        PreparedStatement ps =
                cn.prepareStatement(

            "SELECT "
          + "SUM(monto) AS total "

          + "FROM hospedajes "

          + "WHERE fecha_ingreso "
          + "BETWEEN ? AND ?"

        );

        ps.setDate(1, sqlInicio);

        ps.setDate(2, sqlFin);

        ResultSet rs = ps.executeQuery();



        String reporte =

            "====================================\n"
          + "        VENTAS TOTALES\n"
          + "====================================\n\n"

          + "Hotel Paradise\n"
          + "Av. Túpac Amaru 280, Lima\n"
          + "RUC: 20169004359\n\n"

          + "Periodo:\n"

          + sqlInicio
          + "  →  "
          + sqlFin

          + "\n\n====================================\n\n";



        if(rs.next()){

            reporte +=

                "VENTAS TOTALES:\n"

              + "S/"

              + rs.getDouble("total")

              + "\n\n====================================\n"

              + "      DETALLE DE INGRESOS\n"

              + "====================================\n\n";
        }



        PreparedStatement psDetalle =
                cn.prepareStatement(

            "SELECT "
          + "fecha_ingreso, "
          + "habitacion, "
          + "tipo_habitacion, "
          + "empleado, "
          + "monto "

          + "FROM hospedajes "

          + "WHERE fecha_ingreso "
          + "BETWEEN ? AND ?"

        );

        psDetalle.setDate(
                1,
                sqlInicio);

        psDetalle.setDate(
                2,
                sqlFin);

        ResultSet rsDetalle =
                psDetalle.executeQuery();



        while(rsDetalle.next()){

            reporte +=

                rsDetalle.getDate(
                        "fecha_ingreso")

                + " | Hab. "

                + rsDetalle.getInt(
                        "habitacion")

                + " | "

                + rsDetalle.getString(
                        "tipo_habitacion")

                + " | "

                + rsDetalle.getString(
                        "empleado")

                + " | S/"

                + rsDetalle.getDouble(
                        "monto")

                + "\n";
        }

        reporte +=
                "\n====================================";



        VistaReportes vr =
                new VistaReportes();

        vr.mostrarReporte(reporte);

        vr.setLocationRelativeTo(null);

        vr.setVisible(true);



    } catch(SQLException e){

        JOptionPane.showMessageDialog(
                null,
                e.getMessage()
        );
    }
    }
            

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        cbxTIPOREPORTE = new javax.swing.JComboBox<>();
        jdcFECHAINICIO = new com.toedter.calendar.JDateChooser();
        jdcFECHAFIN = new com.toedter.calendar.JDateChooser();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnGENERAR = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        jLabel1.setText("REPORTES Y ESTADISTICAS");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 386, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(185, 185, 185))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(27, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        jPanel2.setBackground(new java.awt.Color(102, 153, 255));

        cbxTIPOREPORTE.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel2.setText("Desde: ");

        jLabel3.setText("hasta:");

        btnGENERAR.setText("GENERAR");
        btnGENERAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGENERARActionPerformed(evt);
            }
        });

        jLabel4.setText("Tipo de Reporte: ");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbxTIPOREPORTE, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnGENERAR)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jdcFECHAINICIO, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(59, 59, 59)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)
                                .addComponent(jdcFECHAFIN, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(133, 133, 133))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cbxTIPOREPORTE, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jdcFECHAFIN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(jdcFECHAINICIO, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(33, 33, 33)
                .addComponent(btnGENERAR)
                .addContainerGap(56, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGENERARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGENERARActionPerformed
        

    String opcion =
            cbxTIPOREPORTE
            .getSelectedItem()
            .toString();

    if(opcion.equals(
            "Ventas por empleado")){

        reporteVentasEmpleado();
    }

    else if(opcion.equals(
            "Mayor vendedor")){

        reporteMayorVendedor();
    }

    else if(opcion.equals(
            "Ventas totales")){

        reporteVentasTotales();
    }
    }//GEN-LAST:event_btnGENERARActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ReportesEstadisticas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGENERAR;
    private javax.swing.JComboBox<String> cbxTIPOREPORTE;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private com.toedter.calendar.JDateChooser jdcFECHAFIN;
    private com.toedter.calendar.JDateChooser jdcFECHAINICIO;
    // End of variables declaration//GEN-END:variables
}
