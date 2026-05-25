package com.sistemadegestiondehoteleria;

public class PantallaInicio extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PantallaInicio.class.getName());

    public PantallaInicio() {
        initComponents();
        Configuracion();
        this.setLocationRelativeTo(null); // <--- Esta línea centra la ventana
    }

    
    public void Configuracion() {
        this.setResizable(false); // Evita que el usuario maximice o deforme la ventana

        imgLogoPrincipal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconlogogrande.jpeg")));
        imgCheckIn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconcheckingrande.jpeg")));
        imgHuespedes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconhuespedesgrande.jpeg")));
        imgConsumo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconlimpiezagrande.jpeg")));
        imgCheckOut.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconcheckoutgrande.jpeg")));
        
        imgCheckIn.setText("");
        imgHuespedes.setText("");
        imgConsumo.setText("");
        imgCheckOut.setText("");

        // imagenes centradas
        imgCheckIn.setLocation(250, 50);
        imgHuespedes.setLocation(250, 50);
        imgConsumo.setLocation(250, 50);
        imgCheckOut.setLocation(250, 50);

        imgCheckIn.setVisible(false);
        imgHuespedes.setVisible(false);
        imgConsumo.setVisible(false);
        imgCheckOut.setVisible(false);
        imgLogoPrincipal.setVisible(true);        
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        lblCheckIN = new javax.swing.JLabel();
        lblControlHuespedes = new javax.swing.JLabel();
        lblCheckOUT = new javax.swing.JLabel();
        imgPuerta = new javax.swing.JLabel();
        imgPersonas = new javax.swing.JLabel();
        imgPuertaSalida = new javax.swing.JLabel();
        imgEstrella = new javax.swing.JLabel();
        lblConsumoExtra = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        imgLogoPrincipal = new javax.swing.JLabel();
        imgCheckIn = new javax.swing.JLabel();
        imgCheckOut = new javax.swing.JLabel();
        imgConsumo = new javax.swing.JLabel();
        imgHuespedes = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel3.setBackground(new java.awt.Color(102, 153, 255));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        lblCheckIN.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        lblCheckIN.setText("REGISTRAR CHECK-IN");
        lblCheckIN.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblCheckINMouseMoved(evt);
            }
        });
        lblCheckIN.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblCheckINMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblCheckINMouseExited(evt);
            }
        });

        lblControlHuespedes.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        lblControlHuespedes.setText("CONTROL DE HUÉSPEDES");
        lblControlHuespedes.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblControlHuespedesMouseMoved(evt);
            }
        });
        lblControlHuespedes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblControlHuespedesMouseExited(evt);
            }
        });

        lblCheckOUT.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        lblCheckOUT.setText("REGISTRAR CHECK-OUT");
        lblCheckOUT.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblCheckOUTMouseMoved(evt);
            }
        });
        lblCheckOUT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblCheckOUTMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblCheckOUTMouseExited(evt);
            }
        });

        imgPuerta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconcheckin.jpeg"))); // NOI18N
        imgPuerta.setText("jLabel2");

        imgPersonas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconcontrolhuesp.jpeg"))); // NOI18N
        imgPersonas.setText("jLabel4");

        imgPuertaSalida.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconcheckout.jpeg"))); // NOI18N
        imgPuertaSalida.setText("jLabel4");

        imgEstrella.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconConsumoExtra.jpeg"))); // NOI18N
        imgEstrella.setText("jLabel3");

        lblConsumoExtra.setBackground(new java.awt.Color(0, 0, 0));
        lblConsumoExtra.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        lblConsumoExtra.setText("REGISTRAR CONSUMO EXTRA");
        lblConsumoExtra.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblConsumoExtraMouseMoved(evt);
            }
        });
        lblConsumoExtra.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblConsumoExtraMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblConsumoExtraMouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(imgPuerta, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(imgPersonas, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblControlHuespedes)
                    .addComponent(lblCheckIN))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(imgPuertaSalida, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblCheckOUT, javax.swing.GroupLayout.DEFAULT_SIZE, 332, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(imgEstrella, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblConsumoExtra, javax.swing.GroupLayout.PREFERRED_SIZE, 332, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(15, 15, 15))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(imgPuerta)
                    .addComponent(lblCheckIN, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblControlHuespedes, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(imgPersonas, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(lblConsumoExtra, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(imgEstrella))
                .addGap(11, 11, 11)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCheckOUT, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(imgPuertaSalida))
                .addContainerGap())
        );

        jPanel1.setBackground(new java.awt.Color(204, 255, 255));
        jPanel1.setForeground(new java.awt.Color(255, 204, 102));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        imgLogoPrincipal.setText("jLabel7");
        jPanel1.add(imgLogoPrincipal, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 10, 260, 240));

        imgCheckIn.setText("jLabel7");
        jPanel1.add(imgCheckIn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 430, 240));

        imgCheckOut.setText("jLabel8");
        jPanel1.add(imgCheckOut, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 420, 250));

        imgConsumo.setText("jLabel9");
        jPanel1.add(imgConsumo, new org.netbeans.lib.awtextra.AbsoluteConstraints(18, 16, 430, 240));

        imgHuespedes.setText("jLabel10");
        jPanel1.add(imgHuespedes, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 26, 400, 230));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Century Gothic", 1, 36)); // NOI18N
        jLabel1.setText("Sistema de Gestión de Hotelería");

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconlogo.jpeg"))); // NOI18N
        jLabel6.setText("jLabel6");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(112, 112, 112)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 9, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblCheckINMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCheckINMouseMoved
        lblCheckIN.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblCheckIN.setForeground(new java.awt.Color(255, 51, 51));// TODO add your handling code here:
        imgLogoPrincipal.setVisible(false); //cada vez que se coloque el mouse en el label, el logo del hotel se oculta
        imgCheckIn.setVisible(true);
    }//GEN-LAST:event_lblCheckINMouseMoved

    private void lblCheckINMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCheckINMouseExited
        lblCheckIN.setFont(new java.awt.Font("Segoe UI", 0, 22));
        lblCheckIN.setForeground(new java.awt.Color(0, 0, 0));
        imgCheckIn.setVisible(false);       
        imgLogoPrincipal.setVisible(true);        
    }//GEN-LAST:event_lblCheckINMouseExited

    private void lblControlHuespedesMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblControlHuespedesMouseMoved
        lblControlHuespedes.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblControlHuespedes.setForeground(new java.awt.Color(255, 51, 51)); 
        imgLogoPrincipal.setVisible(false); 
        imgHuespedes.setVisible(true);
    }//GEN-LAST:event_lblControlHuespedesMouseMoved

    private void lblControlHuespedesMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblControlHuespedesMouseExited
         lblControlHuespedes.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        lblControlHuespedes.setForeground(new java.awt.Color(0, 0, 0));       // TODO add your handling code here:
        imgHuespedes.setVisible(false);
        imgLogoPrincipal.setVisible(true);
    }//GEN-LAST:event_lblControlHuespedesMouseExited

    private void lblCheckOUTMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCheckOUTMouseMoved
        lblCheckOUT.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblCheckOUT.setForeground(new java.awt.Color(255, 51, 51));
        imgLogoPrincipal.setVisible(false); 
        imgCheckOut.setVisible(true);
    }//GEN-LAST:event_lblCheckOUTMouseMoved

    private void lblCheckOUTMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCheckOUTMouseEntered
    // TODO add your handling code here:
    }//GEN-LAST:event_lblCheckOUTMouseEntered

    private void lblCheckOUTMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCheckOUTMouseExited
       lblCheckOUT.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        lblCheckOUT.setForeground(new java.awt.Color(0, 0, 0)); // TODO add your handling code here:
        imgCheckOut.setVisible(false);
        imgLogoPrincipal.setVisible(true);
    }//GEN-LAST:event_lblCheckOUTMouseExited

    private void lblConsumoExtraMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblConsumoExtraMouseMoved
       lblConsumoExtra.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblConsumoExtra.setForeground(new java.awt.Color(255, 51, 51));         // TODO add your handling code here:
        imgLogoPrincipal.setVisible(false); 
        imgConsumo.setVisible(true);
    }//GEN-LAST:event_lblConsumoExtraMouseMoved

    private void lblConsumoExtraMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblConsumoExtraMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_lblConsumoExtraMouseEntered

    private void lblConsumoExtraMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblConsumoExtraMouseExited
        lblConsumoExtra.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        lblConsumoExtra.setForeground(new java.awt.Color(0, 0, 0));
        imgConsumo.setVisible(false);
        imgLogoPrincipal.setVisible(true);
    }//GEN-LAST:event_lblConsumoExtraMouseExited

    private void lblCheckINMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCheckINMouseClicked
        CheckIN CI = new CheckIN();  
        CI.setVisible(true);
    }//GEN-LAST:event_lblCheckINMouseClicked
    
    
   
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
        java.awt.EventQueue.invokeLater(() -> new PantallaInicio().setVisible(true));
    }
    
    
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel imgCheckIn;
    private javax.swing.JLabel imgCheckOut;
    private javax.swing.JLabel imgConsumo;
    private javax.swing.JLabel imgEstrella;
    private javax.swing.JLabel imgHuespedes;
    private javax.swing.JLabel imgLogoPrincipal;
    private javax.swing.JLabel imgPersonas;
    private javax.swing.JLabel imgPuerta;
    private javax.swing.JLabel imgPuertaSalida;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel lblCheckIN;
    private javax.swing.JLabel lblCheckOUT;
    private javax.swing.JLabel lblConsumoExtra;
    private javax.swing.JLabel lblControlHuespedes;
    // End of variables declaration//GEN-END:variables
}
