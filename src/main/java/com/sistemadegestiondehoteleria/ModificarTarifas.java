
package com.sistemadegestiondehoteleria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet; //importante
import java.sql.Statement; // importante
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ModificarTarifas extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ModificarTarifas.class.getName());
    Connection cn;
    ConexionSQL cc = new ConexionSQL();
    
    public ModificarTarifas() {
        initComponents();
        cn = cc.conectar();
        
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
       
    }

    public void cargarHabitacion(int numeroHabitacion){
        try{
            PreparedStatement ps = cn.prepareStatement( "SELECT * FROM habitaciones "
          + "WHERE id_habitacion = ?"
            );
            ps.setInt(1,numeroHabitacion);
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
               txtHABITACION.setText(rs.getString("id_habitacion"));
               txtTIPO.setText(rs.getString("tipo"));
               txtESTADO.setText(rs.getString("estado"));
               txtTARIFAACTUAL.setText(rs.getString("tarifa"));         
            }
      
        } catch(SQLException e){
            System.out.println(e.getMessage());
        }
        
        
    }
    public void mostrarHabitaciones(){
        try{
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery("SELECT*FROM habitaciones");
            
            while(rs.next()){
                System.out.println(
                    rs.getInt("id_habitacion")
                    + " "
                    +rs.getString("tipo")
                    +" "
                    +rs.getDouble("tarifa")
                    +" "
                    +rs.getString("estado")
                );
            }
        } catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    public void actualizarTarifa(){
        try{
            PreparedStatement ps = cn.prepareStatement(
            "UPDATE habitaciones "
            +"SET tarifa = ? "
            +"WHERE id_habitacion = ?"
            );
            
            ps.setDouble(
                    1, 
                    Double.parseDouble(txtNUEVATARIFA.getText()
                    )
            );
            ps.setInt(
                    2,
                    Integer.parseInt(txtHABITACION.getText()
                    )
            );
            
            ps.executeUpdate();
            Auditoria au = new Auditoria();

            au.registrar(

            "Modificó tarifa habitación "

            + txtHABITACION.getText()

            + " → S/"

            + txtNUEVATARIFA.getText()

            );
            JOptionPane.showMessageDialog(null, "TARIFA ACTUALIZADA");
            
            cargarHabitacion(
                    Integer.parseInt(txtHABITACION.getText()
                    )
            );
            
            txtNUEVATARIFA.setText("");
            
            
        }catch (SQLException e){
            JOptionPane.showMessageDialog(
            null,
            e.getMessage()
            );
        }catch (NumberFormatException e){
            JOptionPane.showMessageDialog(null, "Ingrese una tarifa valida");          
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lbl304 = new javax.swing.JLabel();
        lbl106 = new javax.swing.JLabel();
        lbl305 = new javax.swing.JLabel();
        lbl201 = new javax.swing.JLabel();
        lbl306 = new javax.swing.JLabel();
        lbl202 = new javax.swing.JLabel();
        lbl203 = new javax.swing.JLabel();
        lbl204 = new javax.swing.JLabel();
        lbl205 = new javax.swing.JLabel();
        lbl102 = new javax.swing.JLabel();
        lbl206 = new javax.swing.JLabel();
        lbl101 = new javax.swing.JLabel();
        lbl301 = new javax.swing.JLabel();
        lbl103 = new javax.swing.JLabel();
        lbl302 = new javax.swing.JLabel();
        lbl104 = new javax.swing.JLabel();
        lbl303 = new javax.swing.JLabel();
        lbl105 = new javax.swing.JLabel();
        pnlINFORMACION = new javax.swing.JPanel();
        lblHabitacion = new javax.swing.JLabel();
        txtHABITACION = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtTIPO = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtESTADO = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtTARIFAACTUAL = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnACTUALIZAR = new javax.swing.JButton();
        txtNUEVATARIFA = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel3.setBackground(new java.awt.Color(102, 153, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconlogo.jpeg"))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        jLabel1.setText("MODIFICAR TARIFAS");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(jLabel6)
                .addGap(139, 139, 139)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 306, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(226, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addGap(9, 9, 9))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lbl304.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl304.setText("304");
        lbl304.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl304MouseMoved(evt);
            }
        });
        lbl304.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl304MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl304MouseExited(evt);
            }
        });

        lbl106.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl106.setText("106");
        lbl106.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl106MouseMoved(evt);
            }
        });
        lbl106.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl106MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl106MouseExited(evt);
            }
        });

        lbl305.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl305.setText("305");
        lbl305.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl305MouseMoved(evt);
            }
        });
        lbl305.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl305MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl305MouseExited(evt);
            }
        });

        lbl201.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl201.setText("201");
        lbl201.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl201MouseMoved(evt);
            }
        });
        lbl201.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl201MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl201MouseExited(evt);
            }
        });

        lbl306.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl306.setText("306");
        lbl306.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl306MouseMoved(evt);
            }
        });
        lbl306.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl306MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl306MouseExited(evt);
            }
        });

        lbl202.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl202.setText("202");
        lbl202.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl202MouseMoved(evt);
            }
        });
        lbl202.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl202MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl202MouseExited(evt);
            }
        });

        lbl203.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl203.setText("203");
        lbl203.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl203MouseMoved(evt);
            }
        });
        lbl203.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl203MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl203MouseExited(evt);
            }
        });

        lbl204.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl204.setText("204");
        lbl204.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl204MouseMoved(evt);
            }
        });
        lbl204.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl204MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl204MouseExited(evt);
            }
        });

        lbl205.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl205.setText("205");
        lbl205.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl205MouseMoved(evt);
            }
        });
        lbl205.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl205MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl205MouseExited(evt);
            }
        });

        lbl102.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl102.setText("102");
        lbl102.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl102MouseMoved(evt);
            }
        });
        lbl102.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl102MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl102MouseExited(evt);
            }
        });

        lbl206.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl206.setText("206");
        lbl206.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl206MouseMoved(evt);
            }
        });
        lbl206.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl206MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl206MouseExited(evt);
            }
        });

        lbl101.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl101.setText("101");
        lbl101.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl101MouseMoved(evt);
            }
        });
        lbl101.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl101MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl101MouseExited(evt);
            }
        });

        lbl301.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl301.setText("301");
        lbl301.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl301MouseMoved(evt);
            }
        });
        lbl301.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl301MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl301MouseExited(evt);
            }
        });

        lbl103.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl103.setText("103");
        lbl103.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl103MouseMoved(evt);
            }
        });
        lbl103.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl103MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl103MouseExited(evt);
            }
        });

        lbl302.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl302.setText("302");
        lbl302.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl302MouseMoved(evt);
            }
        });
        lbl302.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl302MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl302MouseExited(evt);
            }
        });

        lbl104.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl104.setText("104");
        lbl104.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl104MouseMoved(evt);
            }
        });
        lbl104.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl104MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl104MouseExited(evt);
            }
        });

        lbl303.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl303.setText("303");
        lbl303.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl303MouseMoved(evt);
            }
        });
        lbl303.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl303MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl303MouseExited(evt);
            }
        });

        lbl105.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lbl105.setText("105");
        lbl105.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lbl105MouseMoved(evt);
            }
        });
        lbl105.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl105MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lbl105MouseExited(evt);
            }
        });

        pnlINFORMACION.setBackground(new java.awt.Color(102, 153, 255));
        pnlINFORMACION.setBorder(javax.swing.BorderFactory.createTitledBorder("INFORMACION"));
        pnlINFORMACION.setForeground(new java.awt.Color(204, 255, 255));

        lblHabitacion.setText("HABITACION: ");

        jLabel2.setText("TIPO: ");

        jLabel3.setText("ESTADO: ");

        jLabel4.setText("TARIFA: ");

        jLabel5.setText("Nueva tarifa: ");

        btnACTUALIZAR.setText("ACTUALIZAR");
        btnACTUALIZAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnACTUALIZARActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlINFORMACIONLayout = new javax.swing.GroupLayout(pnlINFORMACION);
        pnlINFORMACION.setLayout(pnlINFORMACIONLayout);
        pnlINFORMACIONLayout.setHorizontalGroup(
            pnlINFORMACIONLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlINFORMACIONLayout.createSequentialGroup()
                .addContainerGap(42, Short.MAX_VALUE)
                .addGroup(pnlINFORMACIONLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlINFORMACIONLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(pnlINFORMACIONLayout.createSequentialGroup()
                            .addComponent(lblHabitacion, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtHABITACION, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlINFORMACIONLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(pnlINFORMACIONLayout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtNUEVATARIFA, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlINFORMACIONLayout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtTARIFAACTUAL, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(pnlINFORMACIONLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlINFORMACIONLayout.createSequentialGroup()
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtESTADO, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(pnlINFORMACIONLayout.createSequentialGroup()
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(txtTIPO, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(6, 6, 6)))
                    .addComponent(btnACTUALIZAR)))
        );
        pnlINFORMACIONLayout.setVerticalGroup(
            pnlINFORMACIONLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlINFORMACIONLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(pnlINFORMACIONLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHabitacion)
                    .addComponent(txtHABITACION))
                .addGap(18, 18, 18)
                .addGroup(pnlINFORMACIONLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtTIPO, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlINFORMACIONLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtESTADO))
                .addGap(18, 18, 18)
                .addGroup(pnlINFORMACIONLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtTARIFAACTUAL))
                .addGap(18, 18, 18)
                .addGroup(pnlINFORMACIONLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtNUEVATARIFA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnACTUALIZAR)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lbl201, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lbl101, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(lbl301, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(13, 13, 13)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl202, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl102, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl302, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl103, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lbl203, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl204, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lbl104, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(lbl303, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lbl304, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(lbl305, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lbl306, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl105, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lbl205, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl106, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lbl206, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pnlINFORMACION, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lbl101, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lbl102, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lbl103, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lbl104, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lbl105, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lbl106, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(23, 23, 23)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl201, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl202, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl203, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl204, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl206, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl205, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl301, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl302, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl303, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl304, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl305, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl306, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(117, 117, 117))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(pnlINFORMACION, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lbl101MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl101MouseClicked
        
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(101); 
    }//GEN-LAST:event_lbl101MouseClicked

    private void btnACTUALIZARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnACTUALIZARActionPerformed
        actualizarTarifa();
    }//GEN-LAST:event_btnACTUALIZARActionPerformed

    private void lbl102MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl102MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(102); 
    }//GEN-LAST:event_lbl102MouseClicked

    private void lbl103MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl103MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(103); 
    }//GEN-LAST:event_lbl103MouseClicked

    private void lbl104MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl104MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(104); 
    }//GEN-LAST:event_lbl104MouseClicked

    private void lbl105MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl105MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(105); 
    }//GEN-LAST:event_lbl105MouseClicked

    private void lbl106MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl106MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(106); 
    }//GEN-LAST:event_lbl106MouseClicked

    private void lbl201MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl201MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(201); 
    }//GEN-LAST:event_lbl201MouseClicked

    private void lbl202MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl202MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(202); 
    }//GEN-LAST:event_lbl202MouseClicked

    private void lbl203MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl203MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(203); 
    }//GEN-LAST:event_lbl203MouseClicked

    private void lbl204MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl204MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(204); 
    }//GEN-LAST:event_lbl204MouseClicked

    private void lbl205MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl205MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(205); 
    }//GEN-LAST:event_lbl205MouseClicked

    private void lbl206MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl206MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(206); 
    }//GEN-LAST:event_lbl206MouseClicked

    private void lbl301MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl301MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(301); 
    }//GEN-LAST:event_lbl301MouseClicked

    private void lbl302MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl302MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(302); 
    }//GEN-LAST:event_lbl302MouseClicked

    private void lbl303MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl303MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(303); 
    }//GEN-LAST:event_lbl303MouseClicked

    private void lbl304MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl304MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(304); 
    }//GEN-LAST:event_lbl304MouseClicked

    private void lbl305MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl305MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(305); 
    }//GEN-LAST:event_lbl305MouseClicked

    private void lbl306MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl306MouseClicked
        pnlINFORMACION.setVisible(true);
        cargarHabitacion(306); 
    }//GEN-LAST:event_lbl306MouseClicked

    private void lbl101MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl101MouseMoved
        lbl101.setFont(new java.awt.Font("Verdana", 1, 16)); // NOI18N
        lbl101.setForeground(new java.awt.Color(255, 255, 255)); 
    }//GEN-LAST:event_lbl101MouseMoved

    private void lbl102MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl102MouseMoved
        lbl102.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl102.setForeground(new java.awt.Color(255, 255, 255));
    }//GEN-LAST:event_lbl102MouseMoved

    private void lbl101MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl101MouseExited
        lbl101.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl101.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl101MouseExited

    private void lbl102MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl102MouseExited
        lbl102.setFont(new java.awt.Font("Verdana", 1, 14)); 
        lbl102.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl102MouseExited

    private void lbl103MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl103MouseMoved
        lbl103.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl103.setForeground(new java.awt.Color(255, 255, 255));
    }//GEN-LAST:event_lbl103MouseMoved

    private void lbl103MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl103MouseExited
        lbl103.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl103.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl103MouseExited

    private void lbl104MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl104MouseMoved
        lbl104.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl104.setForeground(new java.awt.Color(255, 255, 255));
    }//GEN-LAST:event_lbl104MouseMoved

    private void lbl104MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl104MouseExited
        lbl104.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl104.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl104MouseExited

    private void lbl105MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl105MouseMoved
        lbl105.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl105.setForeground(new java.awt.Color(173, 216, 230));
    }//GEN-LAST:event_lbl105MouseMoved

    private void lbl105MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl105MouseExited
        lbl105.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl105.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl105MouseExited

    private void lbl106MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl106MouseMoved
        lbl106.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl106.setForeground(new java.awt.Color(173, 216, 230));
    }//GEN-LAST:event_lbl106MouseMoved

    private void lbl106MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl106MouseExited
        lbl106.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl106.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl106MouseExited

    private void lbl201MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl201MouseMoved
        lbl201.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl201.setForeground(new java.awt.Color(255, 192, 203));
    }//GEN-LAST:event_lbl201MouseMoved

    private void lbl201MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl201MouseExited
        lbl201.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl201.setForeground(new java.awt.Color(0, 0, 0));                                     
    }//GEN-LAST:event_lbl201MouseExited

    private void lbl202MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl202MouseMoved
        lbl202.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl202.setForeground(new java.awt.Color(255, 192, 203));
    }//GEN-LAST:event_lbl202MouseMoved

    private void lbl202MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl202MouseExited
        lbl202.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl202.setForeground(new java.awt.Color(0, 0, 0));    
    }//GEN-LAST:event_lbl202MouseExited

    private void lbl203MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl203MouseMoved
        lbl203.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl203.setForeground(new java.awt.Color(255, 192, 203));
    }//GEN-LAST:event_lbl203MouseMoved

    private void lbl203MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl203MouseExited
        lbl203.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl203.setForeground(new java.awt.Color(0, 0, 0));    
    }//GEN-LAST:event_lbl203MouseExited

    private void lbl204MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl204MouseMoved
        lbl204.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl204.setForeground(new java.awt.Color(173, 216, 230));
    }//GEN-LAST:event_lbl204MouseMoved

    private void lbl204MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl204MouseExited
        lbl204.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl204.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl204MouseExited

    private void lbl205MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl205MouseMoved
        lbl205.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl205.setForeground(new java.awt.Color(173, 216, 230));
    }//GEN-LAST:event_lbl205MouseMoved

    private void lbl205MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl205MouseExited
        lbl205.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl205.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl205MouseExited

    private void lbl206MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl206MouseMoved
        lbl206.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl206.setForeground(new java.awt.Color(173, 216, 230));
    }//GEN-LAST:event_lbl206MouseMoved

    private void lbl206MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl206MouseExited
        lbl206.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl206.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl206MouseExited

    private void lbl301MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl301MouseMoved
        lbl301.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl301.setForeground(new java.awt.Color(241, 196, 15));
    }//GEN-LAST:event_lbl301MouseMoved

    private void lbl301MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl301MouseExited
        lbl301.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl301.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl301MouseExited

    private void lbl302MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl302MouseMoved
        lbl302.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl302.setForeground(new java.awt.Color(241, 196, 15));
    }//GEN-LAST:event_lbl302MouseMoved

    private void lbl302MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl302MouseExited
        lbl302.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl302.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl302MouseExited

    private void lbl303MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl303MouseMoved
        lbl303.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl303.setForeground(new java.awt.Color(255, 192, 203));
    }//GEN-LAST:event_lbl303MouseMoved

    private void lbl303MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl303MouseExited
        lbl303.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl303.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl303MouseExited

    private void lbl304MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl304MouseMoved
        lbl304.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl304.setForeground(new java.awt.Color(255, 192, 203));
    }//GEN-LAST:event_lbl304MouseMoved

    private void lbl304MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl304MouseExited
        lbl304.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl304.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl304MouseExited

    private void lbl305MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl305MouseMoved
        lbl305.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl305.setForeground(new java.awt.Color(255, 192, 203));
    }//GEN-LAST:event_lbl305MouseMoved

    private void lbl305MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl305MouseExited
        lbl305.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl305.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl305MouseExited

    private void lbl306MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl306MouseMoved
        lbl306.setFont(new java.awt.Font("Verdana", 1, 16)); 
        lbl306.setForeground(new java.awt.Color(255, 192, 203));
    }//GEN-LAST:event_lbl306MouseMoved

    private void lbl306MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl306MouseExited
        lbl306.setFont(new java.awt.Font("Verdana", 1, 14));
        lbl306.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lbl306MouseExited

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
        java.awt.EventQueue.invokeLater(() -> new ModificarTarifas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnACTUALIZAR;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel lbl101;
    private javax.swing.JLabel lbl102;
    private javax.swing.JLabel lbl103;
    private javax.swing.JLabel lbl104;
    private javax.swing.JLabel lbl105;
    private javax.swing.JLabel lbl106;
    private javax.swing.JLabel lbl201;
    private javax.swing.JLabel lbl202;
    private javax.swing.JLabel lbl203;
    private javax.swing.JLabel lbl204;
    private javax.swing.JLabel lbl205;
    private javax.swing.JLabel lbl206;
    private javax.swing.JLabel lbl301;
    private javax.swing.JLabel lbl302;
    private javax.swing.JLabel lbl303;
    private javax.swing.JLabel lbl304;
    private javax.swing.JLabel lbl305;
    private javax.swing.JLabel lbl306;
    private javax.swing.JLabel lblHabitacion;
    private javax.swing.JPanel pnlINFORMACION;
    private javax.swing.JLabel txtESTADO;
    private javax.swing.JLabel txtHABITACION;
    private javax.swing.JTextField txtNUEVATARIFA;
    private javax.swing.JLabel txtTARIFAACTUAL;
    private javax.swing.JLabel txtTIPO;
    // End of variables declaration//GEN-END:variables
}
