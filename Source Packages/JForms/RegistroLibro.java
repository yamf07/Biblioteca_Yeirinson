package formularios;

import clases.Conexion;
import clases.LibrosGetSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class RegistroLibro extends javax.swing.JFrame {

    public RegistroLibro() {
        initComponents();
        MostrarTablaLibro();
        this.setLocationRelativeTo(null);
    }
    
    // Metodo Salir
    public void salir(){
        ControlBiblioteca formcb = new ControlBiblioteca();
        formcb.setVisible(true);
        this.dispose();
    }
    
    // Metodo Mostrar Libros
    public void MostrarTablaLibro() {
        DefaultTableModel modelo1 = new DefaultTableModel();
        modelo1.addColumn("id");
        modelo1.addColumn("Titulo");
        modelo1.addColumn("Año");
        modelo1.addColumn("Editorial");
        modelo1.addColumn("Autor");
        tablalibro.setModel(modelo1);
        
        // Instanciación de Clase Conexion
        Conexion co = new Conexion();
        ArrayList<LibrosGetSet> listabook = co.Listarlibros();
        String dato[] = new String [5];
        for(LibrosGetSet libro: listabook) {
            dato[0] = libro.getId();
            dato[1] = libro.getTitulo();
            dato[2] = libro.getAnio();
            dato[3] = libro.getEditorial();
            dato[4] = libro.getAutor();
            modelo1.addRow(dato);
        }
        tablalibro.setModel(modelo1);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        ventanas_user = new javax.swing.JTabbedPane();
        registro = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txttitulo = new javax.swing.JTextField();
        btnregistrar = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        txtanio = new javax.swing.JTextField();
        txteditorial = new javax.swing.JTextField();
        txtautor = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        actualizar = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txttitulo2 = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txtanio2 = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txteditorial2 = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txtautor2 = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        btnmodificar = new javax.swing.JButton();
        txtlibroid2 = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        eliminar = new javax.swing.JPanel();
        btneliminar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        txtlibroid3 = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablalibro = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1080, 448));
        setMinimumSize(new java.awt.Dimension(1080, 448));
        setPreferredSize(new java.awt.Dimension(1080, 448));
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setPreferredSize(new java.awt.Dimension(377, 448));

        ventanas_user.setBackground(new java.awt.Color(204, 204, 204));
        ventanas_user.setForeground(new java.awt.Color(0, 0, 0));
        ventanas_user.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ventanas_user.setOpaque(true);

        registro.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Registrar nuevo libro");

        txttitulo.setBackground(new java.awt.Color(204, 204, 204));
        txttitulo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txttitulo.setForeground(new java.awt.Color(102, 102, 102));
        txttitulo.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txttitulo.setAlignmentX(1.0F);
        txttitulo.setAlignmentY(1.0F);
        txttitulo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(50, 50, 109), 1, true));

        btnregistrar.setBackground(new java.awt.Color(0, 102, 204));
        btnregistrar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnregistrar.setForeground(new java.awt.Color(255, 255, 255));
        btnregistrar.setText("REGISTRAR");
        btnregistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnregistrarActionPerformed(evt);
            }
        });

        jLabel10.setBackground(new java.awt.Color(102, 102, 255));
        jLabel10.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(102, 102, 102));
        jLabel10.setText("Titulo");

        txtanio.setBackground(new java.awt.Color(204, 204, 204));
        txtanio.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtanio.setForeground(new java.awt.Color(102, 102, 102));
        txtanio.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtanio.setAlignmentX(1.0F);
        txtanio.setAlignmentY(1.0F);
        txtanio.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(50, 50, 109), 1, true));

        txteditorial.setBackground(new java.awt.Color(204, 204, 204));
        txteditorial.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txteditorial.setForeground(new java.awt.Color(102, 102, 102));
        txteditorial.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txteditorial.setAlignmentX(1.0F);
        txteditorial.setAlignmentY(1.0F);
        txteditorial.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(50, 50, 109), 1, true));

        txtautor.setBackground(new java.awt.Color(204, 204, 204));
        txtautor.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtautor.setForeground(new java.awt.Color(102, 102, 102));
        txtautor.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtautor.setAlignmentX(1.0F);
        txtautor.setAlignmentY(1.0F);
        txtautor.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(50, 50, 109), 1, true));

        jLabel12.setBackground(new java.awt.Color(102, 102, 255));
        jLabel12.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(102, 102, 102));
        jLabel12.setText("Año");

        jLabel13.setBackground(new java.awt.Color(102, 102, 255));
        jLabel13.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(102, 102, 102));
        jLabel13.setText("Editorial");

        jLabel14.setBackground(new java.awt.Color(102, 102, 255));
        jLabel14.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(102, 102, 102));
        jLabel14.setText("Autor");

        javax.swing.GroupLayout registroLayout = new javax.swing.GroupLayout(registro);
        registro.setLayout(registroLayout);
        registroLayout.setHorizontalGroup(
            registroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(registroLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(registroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(registroLayout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(79, Short.MAX_VALUE))
                    .addGroup(registroLayout.createSequentialGroup()
                        .addGroup(registroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(registroLayout.createSequentialGroup()
                                .addGroup(registroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel12)
                                    .addComponent(jLabel13))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(registroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txttitulo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 262, Short.MAX_VALUE)
                            .addComponent(btnregistrar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtanio, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txteditorial, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtautor, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addGap(20, 20, 20))))
        );
        registroLayout.setVerticalGroup(
            registroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(registroLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(registroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txttitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(registroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtanio, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(registroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txteditorial, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(registroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtautor, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(btnregistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        ventanas_user.addTab("REGISTRAR", registro);

        actualizar.setBackground(new java.awt.Color(255, 255, 255));
        actualizar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Modificar libro");

        txttitulo2.setBackground(new java.awt.Color(204, 204, 204));
        txttitulo2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txttitulo2.setForeground(new java.awt.Color(102, 102, 102));
        txttitulo2.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txttitulo2.setAlignmentX(1.0F);
        txttitulo2.setAlignmentY(1.0F);
        txttitulo2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(50, 50, 109), 1, true));

        jLabel15.setBackground(new java.awt.Color(102, 102, 255));
        jLabel15.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(102, 102, 102));
        jLabel15.setText("Titulo");

        txtanio2.setBackground(new java.awt.Color(204, 204, 204));
        txtanio2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtanio2.setForeground(new java.awt.Color(102, 102, 102));
        txtanio2.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtanio2.setAlignmentX(1.0F);
        txtanio2.setAlignmentY(1.0F);
        txtanio2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(50, 50, 109), 1, true));

        jLabel16.setBackground(new java.awt.Color(102, 102, 255));
        jLabel16.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(102, 102, 102));
        jLabel16.setText("Año");

        txteditorial2.setBackground(new java.awt.Color(204, 204, 204));
        txteditorial2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txteditorial2.setForeground(new java.awt.Color(102, 102, 102));
        txteditorial2.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txteditorial2.setAlignmentX(1.0F);
        txteditorial2.setAlignmentY(1.0F);
        txteditorial2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(50, 50, 109), 1, true));

        jLabel17.setBackground(new java.awt.Color(102, 102, 255));
        jLabel17.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(102, 102, 102));
        jLabel17.setText("Editorial");

        txtautor2.setBackground(new java.awt.Color(204, 204, 204));
        txtautor2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtautor2.setForeground(new java.awt.Color(102, 102, 102));
        txtautor2.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtautor2.setAlignmentX(1.0F);
        txtautor2.setAlignmentY(1.0F);
        txtautor2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(50, 50, 109), 1, true));

        jLabel18.setBackground(new java.awt.Color(102, 102, 255));
        jLabel18.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(102, 102, 102));
        jLabel18.setText("Autor");

        btnmodificar.setBackground(new java.awt.Color(0, 102, 204));
        btnmodificar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnmodificar.setForeground(new java.awt.Color(255, 255, 255));
        btnmodificar.setText("MODIFICAR");
        btnmodificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmodificarActionPerformed(evt);
            }
        });

        txtlibroid2.setBackground(new java.awt.Color(204, 204, 204));
        txtlibroid2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtlibroid2.setForeground(new java.awt.Color(102, 102, 102));
        txtlibroid2.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtlibroid2.setAlignmentX(1.0F);
        txtlibroid2.setAlignmentY(1.0F);
        txtlibroid2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(50, 50, 109), 1, true));

        jLabel20.setBackground(new java.awt.Color(102, 102, 255));
        jLabel20.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(102, 102, 102));
        jLabel20.setText("Libro ID");

        javax.swing.GroupLayout actualizarLayout = new javax.swing.GroupLayout(actualizar);
        actualizar.setLayout(actualizarLayout);
        actualizarLayout.setHorizontalGroup(
            actualizarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, actualizarLayout.createSequentialGroup()
                .addGroup(actualizarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(actualizarLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtlibroid2, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(actualizarLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnmodificar, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(actualizarLayout.createSequentialGroup()
                        .addGroup(actualizarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(actualizarLayout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addGroup(actualizarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel15)
                                    .addComponent(jLabel16))
                                .addGap(0, 27, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, actualizarLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(actualizarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel17)
                                    .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(12, 12, 12)))
                        .addGroup(actualizarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtautor2, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtanio2, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txttitulo2, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txteditorial2, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(21, 21, 21))
        );
        actualizarLayout.setVerticalGroup(
            actualizarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, actualizarLayout.createSequentialGroup()
                .addGroup(actualizarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(actualizarLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel2)
                        .addGap(64, 64, 64)
                        .addComponent(jLabel16)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(actualizarLayout.createSequentialGroup()
                        .addContainerGap(16, Short.MAX_VALUE)
                        .addGroup(actualizarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtlibroid2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel20))
                        .addGap(18, 18, 18)
                        .addGroup(actualizarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txttitulo2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel15))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtanio2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(actualizarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txteditorial2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel17))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(actualizarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtautor2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel18))
                        .addGap(18, 18, 18)))
                .addComponent(btnmodificar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        ventanas_user.addTab("ACTUALIZAR", actualizar);

        eliminar.setBackground(new java.awt.Color(255, 255, 255));

        btneliminar.setBackground(new java.awt.Color(0, 102, 204));
        btneliminar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btneliminar.setForeground(new java.awt.Color(255, 255, 255));
        btneliminar.setText("ELIMINAR");
        btneliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btneliminarActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Eliminar libro");

        jLabel19.setBackground(new java.awt.Color(102, 102, 255));
        jLabel19.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(102, 102, 102));
        jLabel19.setText("Libro ID");

        txtlibroid3.setBackground(new java.awt.Color(204, 204, 204));
        txtlibroid3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtlibroid3.setForeground(new java.awt.Color(102, 102, 102));
        txtlibroid3.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtlibroid3.setAlignmentX(1.0F);
        txtlibroid3.setAlignmentY(1.0F);
        txtlibroid3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(50, 50, 109), 1, true));

        javax.swing.GroupLayout eliminarLayout = new javax.swing.GroupLayout(eliminar);
        eliminar.setLayout(eliminarLayout);
        eliminarLayout.setHorizontalGroup(
            eliminarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(eliminarLayout.createSequentialGroup()
                .addGroup(eliminarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(eliminarLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btneliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(eliminarLayout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, 70, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(txtlibroid3, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(23, 23, 23))
            .addGroup(eliminarLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        eliminarLayout.setVerticalGroup(
            eliminarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, eliminarLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel3)
                .addGap(52, 52, 52)
                .addGroup(eliminarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19)
                    .addComponent(txtlibroid3, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btneliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(102, Short.MAX_VALUE))
        );

        ventanas_user.addTab("ELIMINAR", eliminar);

        jButton3.setBackground(new java.awt.Color(255, 255, 255));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(0, 0, 0));
        jButton3.setText("Limpiar campos");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(153, 153, 153));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton5.setForeground(new java.awt.Color(0, 0, 0));
        jButton5.setText("Salir");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(ventanas_user, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(5, 5, 5))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(ventanas_user, javax.swing.GroupLayout.PREFERRED_SIZE, 312, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton5)
                .addGap(76, 76, 76))
        );

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setMaximumSize(new java.awt.Dimension(1080, 448));

        tablalibro.setBackground(new java.awt.Color(204, 204, 204));
        tablalibro.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "id", "Titulo", "Año", "Editorial", "Autor"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablalibro.setShowGrid(true);
        jScrollPane2.setViewportView(tablalibro);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 685, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 319, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 466, Short.MAX_VALUE)
        );

        jPanel2.getAccessibleContext().setAccessibleDescription("");

        pack();
    }// </editor-fold>                        
   
    private void btnregistrarActionPerformed(java.awt.event.ActionEvent evt) {                                             
        // Boton Registrar libro
        String titulo = txttitulo.getText();
        String anio = txtanio.getText();
        String editorial = txteditorial.getText();
        String autor = txtautor.getText();
        
        // Validación de campos vacíos
        if (titulo.isEmpty() || anio.isEmpty() || editorial.isEmpty() || autor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validación de año o con 4 digitos
        try {
            int anioInt = Integer.parseInt(anio);
            if (anioInt < 1900) {
                JOptionPane.showMessageDialog(this, "Año fuera de rango.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (anio.length() != 4) {
                JOptionPane.showMessageDialog(this, "El año debe tener 4 dígitos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Año debe tener números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Instanciación de clase Conexion
        Conexion co = new Conexion();
        int respuesta = co.Registrolibro(titulo, anio, editorial, autor);
        if(respuesta == 1) {
            JOptionPane.showMessageDialog(null, "Libro registrado correrctamente");
            MostrarTablaLibro();
        } else {
            JOptionPane.showMessageDialog(null, "Error al registrar libro");
        }
    }                                            

    private void btneliminarActionPerformed(java.awt.event.ActionEvent evt) {                                            
        // Boton Eliminar Libro
        String id = txtlibroid3.getText();
        
        // Validación de campos vacíos
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete el campo.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Instanciación de Clase Conexion
        Conexion co = new Conexion();
        int respuesta = co.Eliminalibro(id);
        if(respuesta == 1) {
            JOptionPane.showMessageDialog(null, "Libro eliminado correrctamente");
            MostrarTablaLibro();
        } else {
            JOptionPane.showMessageDialog(null, "Error al eliminar Libro");
        }
    }                                           

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        // Limpia Registro
        txttitulo.setText("");
        txtanio.setText("");
        txteditorial.setText("");
        txtautor.setText("");
        // Limpia Modificar
        txtlibroid2.setText("");
        txttitulo2.setText("");
        txtanio2.setText("");
        txteditorial2.setText("");
        txtautor2.setText("");
        // Limpia Eliminar
        txtlibroid3.setText("");
    }                                        

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        salir();
    }                                        

    private void btnmodificarActionPerformed(java.awt.event.ActionEvent evt) {                                             
        // Boton modificar libro
        String titulo = txttitulo2.getText();
        String anio = txtanio2.getText();
        String editorial = txteditorial2.getText();
        String autor = txtautor2.getText();
        String id = txtlibroid2.getText();
        
        // Validación de campos vacíos
        if (titulo.isEmpty() || anio.isEmpty() || editorial.isEmpty() || autor.isEmpty() || id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validación de año o con 4 digitos
        try {
            int anioInt = Integer.parseInt(anio);
            if (anioInt < 1900) {
                JOptionPane.showMessageDialog(this, "Año fuera de rango.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (anio.length() != 4) {
                JOptionPane.showMessageDialog(this, "El año debe tener 4 dígitos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Año debe tener números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Instanciación de Clase Conexion
        Conexion co = new Conexion();
        int respuesta = co.Actualizalibro(titulo, anio, editorial, autor, id);
        if(respuesta == 1) {
            JOptionPane.showMessageDialog(null, "Libro modificado correrctamente");
            MostrarTablaLibro();
        } else {
            JOptionPane.showMessageDialog(null, "Error al modificar libro");
        }
    }                                            


    // Variables declaration - do not modify                     
    private javax.swing.JPanel actualizar;
    private javax.swing.JButton btneliminar;
    private javax.swing.JButton btnmodificar;
    private javax.swing.JButton btnregistrar;
    private javax.swing.JPanel eliminar;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel registro;
    private javax.swing.JTable tablalibro;
    private javax.swing.JTextField txtanio;
    private javax.swing.JTextField txtanio2;
    private javax.swing.JTextField txtautor;
    private javax.swing.JTextField txtautor2;
    private javax.swing.JTextField txteditorial;
    private javax.swing.JTextField txteditorial2;
    private javax.swing.JTextField txtlibroid2;
    private javax.swing.JTextField txtlibroid3;
    private javax.swing.JTextField txttitulo;
    private javax.swing.JTextField txttitulo2;
    private javax.swing.JTabbedPane ventanas_user;
    // End of variables declaration                   
}