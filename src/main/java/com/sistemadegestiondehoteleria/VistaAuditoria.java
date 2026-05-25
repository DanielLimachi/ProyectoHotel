
package com.sistemadegestiondehoteleria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class VistaAuditoria extends javax.swing.JFrame {
    Connection cn;
    ConexionSQL cc = new ConexionSQL();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VistaAuditoria.class.getName());

    
    public VistaAuditoria() {
        initComponents();
        configuracionInicial();

        cn = cc.conectar();
        setDefaultCloseOperation(
        javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    }
    
    public void configuracionInicial(){

    cbxMOVIMIENTO.removeAllItems();

    cbxMOVIMIENTO.addItem(
            "Todos los movimientos");

    cbxMOVIMIENTO.addItem(
            "Inicio de sesión");

    cbxMOVIMIENTO.addItem(
            "Modificación de tarifas");

    cbxMOVIMIENTO.addItem(
            "Registro de huéspedes");

    cbxMOVIMIENTO.addItem(
            "Check-out");
    }
    public void generarAuditoria(
        String filtroSQL){

    try{

        java.util.Date fechaInicio =
                jdcFECHAINICIO.getDate();

        java.util.Date fechaFin =
                jdcFECHAFIN.getDate();



        if(fechaInicio == null || fechaFin == null){

            JOptionPane.showMessageDialog(

                    null,

                    "Seleccione ambas fechas"
            );

            return;
        }



        java.sql.Date sqlInicio =
                new java.sql.Date(
                        fechaInicio.getTime());

        java.sql.Date sqlFin =
                new java.sql.Date(
                        fechaFin.getTime());



        String consulta =

            "SELECT * "

          + "FROM auditoria "

          + "WHERE CAST(fecha AS DATE) "

          + "BETWEEN ? AND ? "

          + filtroSQL

          + " ORDER BY fecha DESC";



        PreparedStatement ps =
                cn.prepareStatement(
                        consulta
                );



        ps.setDate(1, sqlInicio);

        ps.setDate(2, sqlFin);



        ResultSet rs =
                ps.executeQuery();



        String reporte =

            "====================================\n"
          + "           AUDITORIA\n"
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

            reporte +=

                rs.getTimestamp(
                        "fecha")

                + "\n\n"

                + rs.getString(
                        "usuario")

                + "\n\n"

                + rs.getString(
                        "accion")

                + "\n\n------------------------------------\n\n";
        }



        VistaReportes vr =
                new VistaReportes();

        vr.mostrarReporte(
                reporte);

        vr.setLocationRelativeTo(
                null);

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
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        cbxMOVIMIENTO = new javax.swing.JComboBox<>();
        jdcFECHAINICIO = new com.toedter.calendar.JDateChooser();
        jdcFECHAFIN = new com.toedter.calendar.JDateChooser();
        btnVER = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        jLabel1.setText("AUDITORIA");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(243, 243, 243))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        jPanel2.setBackground(new java.awt.Color(102, 153, 255));

        jLabel2.setText("Desde: ");

        jLabel3.setText("Hasta: ");

        jLabel4.setText("Ver Movimientos: ");

        cbxMOVIMIENTO.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnVER.setText("VER");
        btnVER.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVERActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnVER)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jdcFECHAINICIO, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jdcFECHAFIN, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(cbxMOVIMIENTO, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(43, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addGap(19, 19, 19)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel4)
                                .addComponent(cbxMOVIMIENTO, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(24, 24, 24)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jdcFECHAINICIO, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel2)))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addGap(65, 65, 65)
                            .addComponent(jdcFECHAFIN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                .addComponent(btnVER)
                .addGap(26, 26, 26))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVERActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVERActionPerformed
        String opcion =

        cbxMOVIMIENTO
        .getSelectedItem()
        .toString();



if(opcion.equals(
        "Todos los movimientos")){

    generarAuditoria("");
}



else if(opcion.equals(
        "Inicio de sesión")){

    generarAuditoria(

        "AND accion "
      + "LIKE '%Inició sesión%'"

    );
}



else if(opcion.equals(
        "Modificación de tarifas")){

    generarAuditoria(

        "AND accion "
      + "LIKE '%tarifa%'"

    );
}



else if(opcion.equals(
        "Registro de huéspedes")){

    generarAuditoria(

        "AND accion "
      + "LIKE '%Registró huésped%'"

    );
}



else if(opcion.equals(
        "Check-out")){

    generarAuditoria(

        "AND accion "
      + "LIKE '%Liberó habitación%'"

    );
}
    }//GEN-LAST:event_btnVERActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new VistaAuditoria().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnVER;
    private javax.swing.JComboBox<String> cbxMOVIMIENTO;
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
