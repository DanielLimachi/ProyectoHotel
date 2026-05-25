
package com.sistemadegestiondehoteleria;
import com.toedter.calendar.JDateChooser;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane; // Para mostrar un mensaje de éxito
public class CheckIN extends javax.swing.JFrame {
    private static final String DATAFILE = "C:\\Users\\jairo\\Documents\\TercerCicloUNI\\POO\\SistemaDeGestionDeHoteleria\\HUESPEDES.txt";
    private FileWriter FW;
    private BufferedWriter BW;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CheckIN.class.getName());

    /**
     * Creates new form CheckIN
     */
    public CheckIN() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        
        // INSTANCIANDO LOS OBJETOS BW y FW
        try {
            // El "true" significa que agregará datos al final sin borrar lo anterior
            FW = new FileWriter(DATAFILE, true); 
            BW = new BufferedWriter(FW);
        } catch (IOException e) {
            System.out.println("Error al abrir o crear el archivo: " + e.getMessage());
        }
    }
    
    public String Replicate(char E, int n)  {
        String T = "";
        for(int k=1; k<=n; k++) {
            T = T + E;
        }
        return T;
    }

    private String AlignmentRight(String SS, int TT) {
        SS = SS.trim();
        int LL = SS.length();
        if (LL > TT) {
            return ""; // O manejar si el texto es más largo que el límite
        }
        return Replicate(' ', TT - LL);
    }
    
    private void ClearControls() {
        txtDNI.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtProcedencia.setText("");
        txtAdultos.setText("");
        txtNinos.setText("");
        cbxTipoHabitacion.setSelectedIndex(0); // Vuelve al primer elemento
        
        // Limpiamos la variable global de la habitación
        SeleccionarHabitacion.habitacionSeleccionada = ""; 
    }
    
    private void GRABAR_REGISTRO() {
        String CAD;
        
        // 1. Validar que sí hayan seleccionado una habitación en la otra ventana
        if (SeleccionarHabitacion.habitacionSeleccionada.equals("")) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione una habitación primero.", "Error", JOptionPane.WARNING_MESSAGE);
            return; // Corta la ejecución para no guardar datos vacíos
        }
        
            // Validar que las cajas no estén vacías
        if (txtAdultos.getText().isEmpty() || (txtNinos.isEnabled() && txtNinos.getText().isEmpty())) {
            javax.swing.JOptionPane.showMessageDialog(this, "Debe llenar la cantidad de adultos y niños.", "Error", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int adultos = Integer.parseInt(txtAdultos.getText());
        int ninos = Integer.parseInt(txtNinos.getText());
        String tipo = cbxTipoHabitacion.getSelectedItem().toString();

        boolean esValido = false;
        String msjError = "";

        // Lógica de topes máximos que acordamos
        if (tipo.equals("Simple")) {
            if (adultos == 1 && ninos == 0) esValido = true;
            else msjError = "La habitación Simple es exclusiva para 1 adulto y 0 niños.";
        } 
        else if (tipo.equals("Doble")) {
            if ((adultos == 1 && ninos == 1) || (adultos == 2 && ninos == 0)) esValido = true;
            else msjError = "La habitación Doble acepta máximo 2 personas (1 adulto + 1 niño, o 2 adultos).";
        } 
        else if (tipo.equals("Matrimonial")) {
            if ((adultos == 1 || adultos == 2) && ninos == 0) esValido = true;
            else msjError = "La Matrimonial es exclusiva para parejas (Máximo 2 adultos, sin niños).";
        } 
        else if (tipo.equals("Suite")) {
            if (adultos > 0 && adultos <= 2 && ninos >= 0 && ninos <= 2) esValido = true;
            else msjError = "La Suite admite como máximo 2 adultos y 2 niños.";
        }

        // Si rompe las reglas, mostramos alerta y cortamos el guardado
        if (!esValido) {
            javax.swing.JOptionPane.showMessageDialog(this, msjError, "Capacidad Excedida", javax.swing.JOptionPane.ERROR_MESSAGE);
            return; 
        }

        
        
        try {
            // Armamos la cadena alineando los textos. 
            // El número del AlignmentRight(x, 20) es el ancho máximo de la columna.
            CAD = txtDNI.getText() + AlignmentRight(txtDNI.getText(), 10) + "|" +
                  txtNombres.getText() + AlignmentRight(txtNombres.getText(), 20) + "|" +
                  txtApellidos.getText() + AlignmentRight(txtApellidos.getText(), 25) + "|" +
                  txtTelefono.getText() + AlignmentRight(txtTelefono.getText(), 12) + "|" +
                  txtProcedencia.getText() + AlignmentRight(txtProcedencia.getText(), 15) + "|" +
                  
                  // Traemos el número de cuarto desde la otra clase
                  SeleccionarHabitacion.habitacionSeleccionada + AlignmentRight(SeleccionarHabitacion.habitacionSeleccionada, 6) + "|" +
                  
                  cbxTipoHabitacion.getSelectedItem().toString() + AlignmentRight(cbxTipoHabitacion.getSelectedItem().toString(), 15) + "|" +
                  txtAdultos.getText() + AlignmentRight(txtAdultos.getText(), 5) + "|" +
                  txtNinos.getText() + AlignmentRight(txtNinos.getText(), 5) + "|";

            // Escribimos en el archivo y damos un salto de línea
            BW.write(CAD + "\n");
            BW.flush(); // Fuerza el guardado inmediato en el disco
            
            JOptionPane.showMessageDialog(this, "¡Check-In registrado con éxito en la habitación " + SeleccionarHabitacion.habitacionSeleccionada + "!");
            ClearControls();
            
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo.");
        }
    }
    
    
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelfondoCHECKIN = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblDNI = new javax.swing.JLabel();
        txtDNI = new javax.swing.JTextField();
        lblDNI1 = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        txtApellidos = new javax.swing.JTextField();
        lblDNI2 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblDNI3 = new javax.swing.JLabel();
        lblDNI4 = new javax.swing.JLabel();
        txtProcedencia = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        txtAdultos = new javax.swing.JTextField();
        lblDNI7 = new javax.swing.JLabel();
        txtNinos = new javax.swing.JTextField();
        lblDNI8 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        lblSelecHabit = new javax.swing.JLabel();
        btnGuardar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        cbxTipoHabitacion = new javax.swing.JComboBox<>();
        lblDNI5 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        panelsupCHECKIN = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelfondoCHECKIN.setBackground(new java.awt.Color(204, 255, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Century Gothic", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("  Datos del Huésped");

        jLabel3.setIcon(new javax.swing.ImageIcon("C:\\Users\\jairo\\Documents\\TercerCicloUNI\\POO\\SistemaDeGestionDeHoteleria\\src\\main\\resources\\iconHuesped.jpg")); // NOI18N
        jLabel3.setText("jLabel3");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel1.setBackground(new java.awt.Color(153, 204, 255));

        lblDNI.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblDNI.setForeground(new java.awt.Color(0, 0, 0));
        lblDNI.setText("Ingrese DNI: ");

        txtDNI.addActionListener(this::txtDNIActionPerformed);

        lblDNI1.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblDNI1.setForeground(new java.awt.Color(0, 0, 0));
        lblDNI1.setText("Ingrese Nombres: ");

        txtNombres.addActionListener(this::txtNombresActionPerformed);

        txtApellidos.addActionListener(this::txtApellidosActionPerformed);

        lblDNI2.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblDNI2.setForeground(new java.awt.Color(0, 0, 0));
        lblDNI2.setText("Ingrese Apellidos: ");

        txtTelefono.addActionListener(this::txtTelefonoActionPerformed);

        lblDNI3.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblDNI3.setForeground(new java.awt.Color(0, 0, 0));
        lblDNI3.setText("Ingrese telefono: ");

        lblDNI4.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblDNI4.setForeground(new java.awt.Color(0, 0, 0));
        lblDNI4.setText("Ingrese Procedencia:  ");

        txtProcedencia.addActionListener(this::txtProcedenciaActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtProcedencia)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDNI)
                            .addComponent(lblDNI1))
                        .addGap(34, 34, 34)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombres)
                            .addComponent(txtDNI)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDNI2)
                            .addComponent(lblDNI3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtTelefono, javax.swing.GroupLayout.DEFAULT_SIZE, 206, Short.MAX_VALUE)
                            .addComponent(txtApellidos)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblDNI4, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDNI)
                    .addComponent(txtDNI, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDNI1)
                    .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDNI2)
                    .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDNI3)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDNI4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtProcedencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(66, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(153, 204, 255));

        txtAdultos.addActionListener(this::txtAdultosActionPerformed);
        txtAdultos.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtAdultosKeyTyped(evt);
            }
        });

        lblDNI7.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblDNI7.setForeground(new java.awt.Color(0, 0, 0));
        lblDNI7.setText("Cantidad de adultos:");

        txtNinos.addActionListener(this::txtNinosActionPerformed);
        txtNinos.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNinosKeyTyped(evt);
            }
        });

        lblDNI8.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblDNI8.setForeground(new java.awt.Color(0, 0, 0));
        lblDNI8.setText("Cantidad de niños:");

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setForeground(new java.awt.Color(255, 255, 255));

        lblSelecHabit.setBackground(new java.awt.Color(204, 204, 204));
        lblSelecHabit.setFont(new java.awt.Font("Century Gothic", 0, 18)); // NOI18N
        lblSelecHabit.setForeground(new java.awt.Color(0, 0, 0));
        lblSelecHabit.setText("Seleccionar Habitación");
        lblSelecHabit.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                lblSelecHabitMouseMoved(evt);
            }
        });
        lblSelecHabit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblSelecHabitMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblSelecHabitMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblSelecHabitMouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblSelecHabit)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblSelecHabit, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        btnGuardar.setBackground(new java.awt.Color(0, 255, 0));
        btnGuardar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardar.setForeground(new java.awt.Color(0, 0, 0));
        btnGuardar.setText("GUARDAR");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnSalir.setBackground(new java.awt.Color(255, 51, 51));
        btnSalir.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSalir.setForeground(new java.awt.Color(0, 0, 0));
        btnSalir.setText("SALIR");
        btnSalir.addActionListener(this::btnSalirActionPerformed);

        cbxTipoHabitacion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Simple", "Doble", "Matrimonial", "Suite" }));
        cbxTipoHabitacion.addActionListener(this::cbxTipoHabitacionActionPerformed);

        lblDNI5.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblDNI5.setForeground(new java.awt.Color(0, 0, 0));
        lblDNI5.setText("Tipo de Habitación:");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(119, 119, 119)
                        .addComponent(btnGuardar)
                        .addGap(102, 102, 102)
                        .addComponent(btnSalir))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addComponent(lblDNI5))
                            .addComponent(lblDNI7)
                            .addComponent(lblDNI8))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(200, 200, 200)
                                .addComponent(cbxTipoHabitacion, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNinos, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtAdultos, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(124, 124, 124)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(lblDNI5))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(cbxTipoHabitacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(txtAdultos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNinos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(lblDNI7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblDNI8)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 110, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnSalir))
                .addGap(46, 46, 46))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Century Gothic", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("  Datos del Alojamiento");

        jLabel5.setIcon(new javax.swing.ImageIcon("C:\\Users\\jairo\\Documents\\TercerCicloUNI\\POO\\SistemaDeGestionDeHoteleria\\src\\main\\resources\\iconHuesped.jpg")); // NOI18N
        jLabel5.setText("jLabel3");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(205, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelfondoCHECKINLayout = new javax.swing.GroupLayout(panelfondoCHECKIN);
        panelfondoCHECKIN.setLayout(panelfondoCHECKINLayout);
        panelfondoCHECKINLayout.setHorizontalGroup(
            panelfondoCHECKINLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelfondoCHECKINLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelfondoCHECKINLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelfondoCHECKINLayout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(521, 521, 521))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelfondoCHECKINLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        panelfondoCHECKINLayout.setVerticalGroup(
            panelfondoCHECKINLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelfondoCHECKINLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        panelsupCHECKIN.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Century Gothic", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Registro de Check-IN");

        javax.swing.GroupLayout panelsupCHECKINLayout = new javax.swing.GroupLayout(panelsupCHECKIN);
        panelsupCHECKIN.setLayout(panelsupCHECKINLayout);
        panelsupCHECKINLayout.setHorizontalGroup(
            panelsupCHECKINLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelsupCHECKINLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(93, 93, 93))
        );
        panelsupCHECKINLayout.setVerticalGroup(
            panelsupCHECKINLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelsupCHECKINLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelsupCHECKIN, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelfondoCHECKIN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelsupCHECKIN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panelfondoCHECKIN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtDNIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDNIActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDNIActionPerformed

    private void txtNombresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombresActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombresActionPerformed

    private void txtApellidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtApellidosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtApellidosActionPerformed

    private void txtTelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefonoActionPerformed

    private void txtProcedenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtProcedenciaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtProcedenciaActionPerformed
//creados por error
    private void txtAdultosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAdultosActionPerformed
    }//GEN-LAST:event_txtAdultosActionPerformed

    private void txtNinosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNinosActionPerformed
            
    }//GEN-LAST:event_txtNinosActionPerformed

    private void cbxTipoHabitacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxTipoHabitacionActionPerformed
        String tipo = cbxTipoHabitacion.getSelectedItem().toString();
    
        // Si es Simple o Matrimonial, bloqueamos la caja de niños
        if (tipo.equals("Simple") || tipo.equals("Matrimonial")) {
            txtNinos.setText("0");
            txtNinos.setEnabled(false); // La pone en gris y bloquea la escritura
        } else {
            // Para Doble o Suite, habilitamos la caja y la dejamos vacía
            txtNinos.setEnabled(true);
            txtNinos.setText("");
        }        // TODO add your handling code here:
    }//GEN-LAST:event_cbxTipoHabitacionActionPerformed

    private void lblSelecHabitMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSelecHabitMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_lblSelecHabitMouseEntered

    private void lblSelecHabitMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSelecHabitMouseMoved
        lblSelecHabit.setFont(new java.awt.Font("Century Gothic", 1, 18)); // NOI18N
        lblSelecHabit.setForeground(new java.awt.Color(51, 255, 255));
    }//GEN-LAST:event_lblSelecHabitMouseMoved

    private void lblSelecHabitMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSelecHabitMouseExited
        lblSelecHabit.setFont(new java.awt.Font("Century Gothic", 0, 18)); // NOI18N
        lblSelecHabit.setForeground(new java.awt.Color(0, 0, 0));
    }//GEN-LAST:event_lblSelecHabitMouseExited

    private void lblSelecHabitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSelecHabitMouseClicked
        SeleccionarHabitacion.tipoBuscado = cbxTipoHabitacion.getSelectedItem().toString().trim();
        
        SeleccionarHabitacion SH = new SeleccionarHabitacion();  
        SH.setVisible(true);// TODO add your handling code here:
    }//GEN-LAST:event_lblSelecHabitMouseClicked

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        GRABAR_REGISTRO(); // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        try {
            BW.close(); // Siempre es importante cerrar el archivo al salir
        } catch (IOException e) {
            System.out.println("Error al cerrar el archivo.");
        }
        this.dispose();         // TODO add your handling code here:
    }//GEN-LAST:event_btnSalirActionPerformed

    private void txtAdultosKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAdultosKeyTyped
            char c = evt.getKeyChar();
    // Si la tecla presionada NO es un dígito del 0 al 9, la ignoramos
            if (!Character.isDigit(c)) {
                evt.consume(); 
            }        // TODO add your handling code here:
    }//GEN-LAST:event_txtAdultosKeyTyped

    private void txtNinosKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNinosKeyTyped
            char c = evt.getKeyChar();
            // Si la tecla presionada NO es un dígito del 0 al 9, la ignoramos
            if (!Character.isDigit(c)) {
                evt.consume(); 
            }          // TODO add your handling code here:
    }//GEN-LAST:event_txtNinosKeyTyped

    
            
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
        java.awt.EventQueue.invokeLater(() -> new CheckIN().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JComboBox<String> cbxTipoHabitacion;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JLabel lblDNI;
    private javax.swing.JLabel lblDNI1;
    private javax.swing.JLabel lblDNI2;
    private javax.swing.JLabel lblDNI3;
    private javax.swing.JLabel lblDNI4;
    private javax.swing.JLabel lblDNI5;
    private javax.swing.JLabel lblDNI7;
    private javax.swing.JLabel lblDNI8;
    private javax.swing.JLabel lblSelecHabit;
    private javax.swing.JPanel panelfondoCHECKIN;
    private javax.swing.JPanel panelsupCHECKIN;
    private javax.swing.JTextField txtAdultos;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtDNI;
    private javax.swing.JTextField txtNinos;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtProcedencia;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
