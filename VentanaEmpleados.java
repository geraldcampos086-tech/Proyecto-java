import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class VentanaEmpleados extends JFrame implements ActionListener {

    private JTextField txtNombre, txtApellido, txtCedula, txtHijos, txtDato1, txtDato2;
    private JLabel lblDato1, lblDato2;
    private JComboBox<String> cmbTipo;
    private JButton btnGuardar, btnMostrar, btnLimpiar, btnEliminar;
    private JTable tabla;
    private DefaultTableModel modelo;

    // arreglo de empleados
    private Empleado[] empleados = new Empleado[50];
    private int contador = 0;

    public VentanaEmpleados() {
        setTitle("Gestion de Empleados");
        setSize(520, 470);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Nombre:");
        l1.setBounds(20, 20, 70, 25);
        add(l1);
        txtNombre = new JTextField();
        txtNombre.setBounds(90, 20, 140, 25);
        add(txtNombre);

        JLabel l2 = new JLabel("Apellido:");
        l2.setBounds(250, 20, 70, 25);
        add(l2);
        txtApellido = new JTextField();
        txtApellido.setBounds(320, 20, 160, 25);
        add(txtApellido);

        JLabel l3 = new JLabel("Cedula:");
        l3.setBounds(20, 55, 70, 25);
        add(l3);
        txtCedula = new JTextField();
        txtCedula.setBounds(90, 55, 140, 25);
        add(txtCedula);

        JLabel l4 = new JLabel("Hijos:");
        l4.setBounds(250, 55, 70, 25);
        add(l4);
        txtHijos = new JTextField();
        txtHijos.setBounds(320, 55, 160, 25);
        add(txtHijos);

        // tipo
        JLabel lTipo = new JLabel("Tipo:");
        lTipo.setBounds(20, 90, 70, 25);
        add(lTipo);
        cmbTipo = new JComboBox<>(new String[]{"Por Hora", "Temporal", "Permanente"});
        cmbTipo.setBounds(90, 90, 140, 25);
        cmbTipo.addActionListener(this);
        add(cmbTipo);

        lblDato1 = new JLabel("Horas:");
        lblDato1.setBounds(250, 90, 90, 25);
        add(lblDato1);
        txtDato1 = new JTextField();
        txtDato1.setBounds(340, 90, 140, 25);
        add(txtDato1);

        lblDato2 = new JLabel("-");
        lblDato2.setBounds(20, 125, 90, 25);
        add(lblDato2);
        txtDato2 = new JTextField();
        txtDato2.setBounds(110, 125, 120, 25);
        txtDato2.setEnabled(false);
        add(txtDato2);

        // botones
        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(20, 165, 105, 28);
        btnGuardar.addActionListener(this);
        add(btnGuardar);

        btnMostrar = new JButton("Mostrar");
        btnMostrar.setBounds(135, 165, 105, 28);
        btnMostrar.addActionListener(this);
        add(btnMostrar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(250, 165, 105, 28);
        btnLimpiar.addActionListener(this);
        add(btnLimpiar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(365, 165, 115, 28);
        btnEliminar.addActionListener(this);
        add(btnEliminar);

        // tabla
        modelo = new DefaultTableModel(new String[]{"Nombre", "Apellido", "Cedula", "Hijos", "Tipo", "Sueldo"}, 0);
        tabla = new JTable(modelo);
        JScrollPane sp = new JScrollPane(tabla);
        sp.setBounds(20, 205, 460, 210);
        add(sp);
    }

    private void limpiarCajas() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtCedula.setText("");
        txtHijos.setText("");
        txtDato1.setText("");
        txtDato2.setText("");
        cmbTipo.setSelectedIndex(0);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cmbTipo) {
            String tipo = cmbTipo.getSelectedItem().toString();
            if (tipo.equals("Por Hora")) {
                lblDato1.setText("Horas:");
                txtDato1.setEnabled(true);
                lblDato2.setText("-");
                txtDato2.setText("");
                txtDato2.setEnabled(false);
            } else if (tipo.equals("Temporal")) {
                lblDato1.setText("F. Inicio:");
                txtDato1.setEnabled(true);
                lblDato2.setText("F. Fin:");
                txtDato2.setEnabled(true);
            } else {
                lblDato1.setText("Antiguedad:");
                txtDato1.setEnabled(true);
                lblDato2.setText("-");
                txtDato2.setText("");
                txtDato2.setEnabled(false);
            }
        }

        // guardar empleado
        if (e.getSource() == btnGuardar) {
            if (contador >= empleados.length) {
                JOptionPane.showMessageDialog(this, "Arreglo lleno");
                return;
            }
            int op = JOptionPane.showConfirmDialog(this, "¿Desea guardar la información?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (op == JOptionPane.YES_OPTION) {
                try {
                    String nom = txtNombre.getText().trim();
                    String ape = txtApellido.getText().trim();
                    String ced = txtCedula.getText().trim();
                    int hijos = Integer.parseInt(txtHijos.getText().trim());
                    String tipo = cmbTipo.getSelectedItem().toString();

                    if (tipo.equals("Por Hora")) {
                        int horas = Integer.parseInt(txtDato1.getText().trim());
                        empleados[contador] = new EmpleadoPorHora(nom, ape, ced, hijos, horas);
                    } else if (tipo.equals("Temporal")) {
                        empleados[contador] = new EmpleadoTemporal(nom, ape, ced, hijos, txtDato1.getText().trim(), txtDato2.getText().trim());
                    } else {
                        int ant = Integer.parseInt(txtDato1.getText().trim());
                        empleados[contador] = new EmpleadoPermanente(nom, ape, ced, hijos, ant);
                    }

                    contador++;
                    btnMostrar.doClick();
                    limpiarCajas();
                    JOptionPane.showMessageDialog(this, "Datos almacenados correctamente");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Revisa los datos");
                }
            }
        }

        // mostrar
        if (e.getSource() == btnMostrar) {
            modelo.setRowCount(0);
            for (int i = 0; i < contador; i++) {
                Empleado emp = empleados[i];
                String tipo = "Permanente";
                if (emp instanceof EmpleadoPorHora) {
                    tipo = "Por Hora";
                } else if (emp instanceof EmpleadoTemporal) {
                    tipo = "Temporal";
                }
                modelo.addRow(new Object[]{emp.getnombre(), emp.getapellido(), emp.getcedula(), emp.getcantidadHijos(), tipo, emp.calcularSueldo()});
            }
        }

        // limpiar
        if (e.getSource() == btnLimpiar) {
            int op = JOptionPane.showConfirmDialog(this, "¿Está seguro de limpiar los datos?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (op == JOptionPane.YES_OPTION) {
                limpiarCajas();
            }
        }

        // eliminar
        if (e.getSource() == btnEliminar) {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona una fila");
                return;
            }
            int op = JOptionPane.showConfirmDialog(this, "¿Desea eliminar el empleado?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (op == JOptionPane.YES_OPTION) {
                for (int i = fila; i < contador - 1; i++) {
                    empleados[i] = empleados[i + 1];
                }
                empleados[contador - 1] = null;
                contador--;
                btnMostrar.doClick();
            }
        }
    }
}
 