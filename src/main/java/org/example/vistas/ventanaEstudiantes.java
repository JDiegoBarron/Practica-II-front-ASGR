package org.example.vistas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ventanaEstudiantes extends JFrame {
    public JTextField fieldId, fieldNombre, fieldEdad, fieldCarrera, fieldCorreo;
    public JLabel labelId, labelNombre, labelEdad, labelCarrera, labelCorreo;
    public JButton btn_mostrar, btn_crear, btn_actualizar, btn_eliminar, btn_limpiar;

    // Tabla
    Object[][] datos = {};
    public DefaultTableModel modelo;
    public JTable tablaEstudiantes;
    public JScrollPane scroll;

    public ventanaEstudiantes() {
        super("Gestión de estudiantes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 500);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(null);
        iniciarComponentes();
        setVisible(true);
    }

    private void iniciarComponentes() {
        // ID
        labelId = new JLabel("ID");
        labelId.setBounds(20, 20, 100, 25);
        add(labelId);

        fieldId = new JTextField();
        fieldId.setBounds(100, 20, 200, 25);
        add(fieldId);

        // Nombre
        labelNombre = new JLabel("Nombre");
        labelNombre.setBounds(20, 60, 100, 25);
        add(labelNombre);

        fieldNombre = new JTextField();
        fieldNombre.setBounds(100, 60, 200, 25);
        add(fieldNombre);

        // Edad
        labelEdad = new JLabel("Edad");
        labelEdad.setBounds(20, 100, 100, 25);
        add(labelEdad);

        fieldEdad = new JTextField();
        fieldEdad.setBounds(100, 100, 200, 25);
        add(fieldEdad);

        // Carrera
        labelCarrera = new JLabel("Carrera");
        labelCarrera.setBounds(20, 140, 100, 25);
        add(labelCarrera);

        fieldCarrera = new JTextField();
        fieldCarrera.setBounds(100, 140, 200, 25);
        add(fieldCarrera);

        // Correo
        labelCorreo = new JLabel("Correo");
        labelCorreo.setBounds(20, 180, 100, 25);
        add(labelCorreo);

        fieldCorreo = new JTextField();
        fieldCorreo.setBounds(100, 180, 200, 25);
        add(fieldCorreo);

        // Tabla
        String[] columnas = {"ID", "Nombre", "Edad", "Carrera", "Correo"};
        modelo = new DefaultTableModel(datos, columnas);
        tablaEstudiantes = new JTable(modelo);
        scroll = new JScrollPane(tablaEstudiantes);
        scroll.setBounds(20, 220, 545, 220);
        add(scroll);

        // Botones
        btn_limpiar = new JButton("Limpiar casillas");
        btn_limpiar.setBounds(350, 20, 150, 25);
        add(btn_limpiar);

        btn_mostrar = new JButton("Mostrar estudiantes");
        btn_mostrar.setBounds(350, 60, 150, 25);
        add(btn_mostrar);

        btn_crear = new JButton("Crear estudiante");
        btn_crear.setBounds(350, 100, 150, 25);
        add(btn_crear);

        btn_actualizar = new JButton("Actualizar estudiante");
        btn_actualizar.setBounds(350, 140, 150, 25);
        add(btn_actualizar);

        btn_eliminar = new JButton("Eliminar estudiante");
        btn_eliminar.setBounds(350, 180, 150, 25);
        add(btn_eliminar);
    }
}
