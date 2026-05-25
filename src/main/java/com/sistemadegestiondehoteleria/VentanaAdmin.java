
package com.sistemadegestiondehoteleria;

import java.awt.Image;
import javax.swing.ImageIcon;


public class VentanaAdmin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaAdmin.class.getName());

    
    public VentanaAdmin() {
        initComponents();
        configuracionInicial();
         this.setLocationRelativeTo(null); // <--- Esta línea centra la ventana
    }
    public void configuracionInicial(){
        this.setResizable(false);
        ajustarImagen(imgLOGOHOTEL,"/iconlogogrande.jpeg");
        ajustarImagen(imgREPORTE,"/imgREPORTE.jpg");
        ajustarImagen(imgTARIFA,"/imgTARIFAS.jpg");
        ajustarImagen(imgAUDITORIAS,"/imgAUDITORIA.jpg");
        
        imgREPORTE.setText("");
        imgAUDITORIAS.setText("");
        imgTARIFA.setText("");
        
        imgREPORTE.setLocation(250,50);
        imgAUDITORIAS.setLocation(250,50);
        imgTARIFA.setLocation(250,50);
        imgLOGOHOTEL.setLocation(250,50);
        
        imgREPORTE.setVisible(false);
        imgTARIFA.setVisible(false);
        imgAUDITORIAS.setVisible(false);
        
        imgLOGOHOTEL.setVisible(true);
        
        
        
    }
    public void ajustarImagen(javax.swing.JLabel label,
                           String ruta) {

    ImageIcon icono = new ImageIcon(
            getClass().getResource(ruta));

    Image imagen = icono.getImage().getScaledInstance(
            label.getWidth(),
            label.getHeight(),
            Image.SCALE_SMOOTH);

    label.setIcon(new ImageIcon(imagen));
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        imgLOGO = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        lblREPORTES = new javax.swing.JLabel();
        imgINGRESOS = new javax.swing.JLabel();
        lblTARIFAS = new javax.swing.JLabel();
        lblAUDITORIA = new javax.swing.JLabel();
        imgTARIFAS = new javax.swing.JLabel();
        imgAUDITORIA = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblLOGOUT = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        imgLOGOHOTEL = new javax.swing.JLabel();
        imgAUDITORIAS = new javax.swing.JLabel();
        imgREPORTE = new javax.swing.JLabel();
        imgTARIFA = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        jLabel1.setText("ADMINISTRATIVO");

        imgLOGO.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconlogo.jpeg"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(imgLOGO)
                .addGap(223, 223, 223)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(363, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(imgLOGO, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(102, 153, 255));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        lblREPORTES.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        lblREPORTES.setText("REPORTE DE INGRESOS");
        lblREPORTES.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblREPORTESMouseMoved(evt);
            }
        });
        lblREPORTES.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblREPORTESMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblREPORTESMouseExited(evt);
            }
        });

        imgINGRESOS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgINGRESOS.png"))); // NOI18N

        lblTARIFAS.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        lblTARIFAS.setText("MODIFICAR TARIFAS");
        lblTARIFAS.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblTARIFASMouseMoved(evt);
            }
        });
        lblTARIFAS.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblTARIFASMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblTARIFASMouseExited(evt);
            }
        });

        lblAUDITORIA.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        lblAUDITORIA.setText("AUDITORIA");
        lblAUDITORIA.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblAUDITORIAMouseMoved(evt);
            }
        });
        lblAUDITORIA.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblAUDITORIAMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblAUDITORIAMouseExited(evt);
            }
        });

        imgTARIFAS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgTARIFAS.png"))); // NOI18N

        imgAUDITORIA.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgAUDITORIA.png"))); // NOI18N
        imgAUDITORIA.setText("jLabel6");

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgLOGOUT.png"))); // NOI18N

        lblLOGOUT.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblLOGOUT.setText("CERRAR SESIÓN");
        lblLOGOUT.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblLOGOUTMouseMoved(evt);
            }
        });
        lblLOGOUT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLOGOUTMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblLOGOUTMouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(imgINGRESOS, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(imgTARIFAS)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(imgAUDITORIA, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTARIFAS, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblAUDITORIA, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblLOGOUT, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(lblREPORTES, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(39, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(imgINGRESOS))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(lblREPORTES, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(imgTARIFAS))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(lblTARIFAS, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(imgAUDITORIA)
                    .addComponent(lblAUDITORIA, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(lblLOGOUT)))
                .addContainerGap(40, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(204, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        imgLOGOHOTEL.setText("jLabel2");
        jPanel4.add(imgLOGOHOTEL, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 30, 280, 310));

        imgAUDITORIAS.setText("imgAUDITO");
        jPanel4.add(imgAUDITORIAS, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 40, 280, 300));

        imgREPORTE.setText("jLabel2");
        jPanel4.add(imgREPORTE, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 30, 270, 320));

        imgTARIFA.setText("jLabel2");
        jPanel4.add(imgTARIFA, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 40, 320, 270));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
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

    private void lblREPORTESMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblREPORTESMouseMoved
       lblREPORTES.setFont(new java.awt.Font("Segoe UI", 1, 22));
       lblREPORTES.setForeground(new java.awt.Color(255, 51, 51));
       imgLOGOHOTEL.setVisible(false);
       imgREPORTE.setVisible(true);
       
    }//GEN-LAST:event_lblREPORTESMouseMoved

    private void lblREPORTESMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblREPORTESMouseExited
        lblREPORTES.setFont(new java.awt.Font("Segoe UI", 0, 22));
        lblREPORTES.setForeground(new java.awt.Color(0, 0, 0));
        
        imgREPORTE.setVisible(false);
        imgLOGOHOTEL.setVisible(true);
        
    }//GEN-LAST:event_lblREPORTESMouseExited

    private void lblTARIFASMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTARIFASMouseMoved
        lblTARIFAS.setFont(new java.awt.Font("Segoe UI", 1, 22));
        lblTARIFAS.setForeground(new java.awt.Color(255, 51, 51));
        imgLOGOHOTEL.setVisible(false);
        imgTARIFA.setVisible(true);
    }//GEN-LAST:event_lblTARIFASMouseMoved

    private void lblTARIFASMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTARIFASMouseExited
        lblTARIFAS.setFont(new java.awt.Font("Segoe UI", 0, 22));
        lblTARIFAS.setForeground(new java.awt.Color(0, 0, 0));
        
        imgTARIFA.setVisible(false);
        imgLOGOHOTEL.setVisible(true);
    }//GEN-LAST:event_lblTARIFASMouseExited

    private void lblAUDITORIAMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAUDITORIAMouseMoved
        lblAUDITORIA.setFont(new java.awt.Font("Segoe UI", 1, 22));
        lblAUDITORIA.setForeground(new java.awt.Color(255, 51, 51));
        imgLOGOHOTEL.setVisible(false);
        imgAUDITORIAS.setVisible(true);
    }//GEN-LAST:event_lblAUDITORIAMouseMoved

    private void lblAUDITORIAMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAUDITORIAMouseExited
        lblAUDITORIA.setFont(new java.awt.Font("Segoe UI", 0, 22));
        lblAUDITORIA.setForeground(new java.awt.Color(0, 0, 0));
        
        imgAUDITORIAS.setVisible(false);
        imgLOGOHOTEL.setVisible(true);
    }//GEN-LAST:event_lblAUDITORIAMouseExited

    private void lblAUDITORIAMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAUDITORIAMouseClicked
        VistaAuditoria AUD = new VistaAuditoria();
        AUD.setVisible(true);
        AUD.setLocationRelativeTo(null);
    }//GEN-LAST:event_lblAUDITORIAMouseClicked

    private void lblTARIFASMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTARIFASMouseClicked
        ModificarTarifas MTF = new ModificarTarifas();
        MTF.setVisible(true);
        MTF.setLocationRelativeTo(null);
    }//GEN-LAST:event_lblTARIFASMouseClicked

    private void lblREPORTESMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblREPORTESMouseClicked
        ReportesEstadisticas EST = new ReportesEstadisticas();
        EST.setVisible(true);
        EST.setLocationRelativeTo(null);
        
    }//GEN-LAST:event_lblREPORTESMouseClicked

    private void lblLOGOUTMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLOGOUTMouseClicked

    Auditoria au =
            new Auditoria();

            au.registrar(
            "Cerró sesión");
    // ======================
    // se limpia la sesion

    Sesion.usuarioActual = "";
    // ======================
    // volvemos al login


    LoginEmpleados lg =
            new LoginEmpleados();

    lg.setVisible(true);

    lg.setLocationRelativeTo(null);
    // ======================
    // CERRAR ADMIN
    // ======================

    this.dispose();
    }//GEN-LAST:event_lblLOGOUTMouseClicked

    private void lblLOGOUTMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLOGOUTMouseMoved
        lblLOGOUT.setFont(new java.awt.Font("Segoe UI", 1, 22));
        lblLOGOUT.setForeground(new java.awt.Color(255, 51, 51));     
        
    }//GEN-LAST:event_lblLOGOUTMouseMoved

    private void lblLOGOUTMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLOGOUTMouseExited
        lblLOGOUT.setFont(new java.awt.Font("Segoe UI", 0, 22));
        lblLOGOUT.setForeground(new java.awt.Color(0, 0, 0));
        
    }//GEN-LAST:event_lblLOGOUTMouseExited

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
        java.awt.EventQueue.invokeLater(() -> new VentanaAdmin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel imgAUDITORIA;
    private javax.swing.JLabel imgAUDITORIAS;
    private javax.swing.JLabel imgINGRESOS;
    private javax.swing.JLabel imgLOGO;
    private javax.swing.JLabel imgLOGOHOTEL;
    private javax.swing.JLabel imgREPORTE;
    private javax.swing.JLabel imgTARIFA;
    private javax.swing.JLabel imgTARIFAS;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel lblAUDITORIA;
    private javax.swing.JLabel lblLOGOUT;
    private javax.swing.JLabel lblREPORTES;
    private javax.swing.JLabel lblTARIFAS;
    // End of variables declaration//GEN-END:variables
}
