package formularios;

import clases.Cliente;
import clases.Datos;
import clases.Usuario;
import clases.Utilidades;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.InternalFrameListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class frmClientes extends JInternalFrame {

    private JLabel lblCliente, lblTipoId, lblNombres, lblApellidos, lblDireccion, lblTelefono, lblCiudad;
    private JLabel  lblFechaNacimiento, lblFechaIngreso, lblMensaje;
    private JTextField txtIdCliente, txtNombres, txtApellidos, txtDireccion, txtTelefono;
    private JComboBox cmbTipoId, cmbCiudad;
    private JDateChooser dchFechaNacimiento, dchFechaIngreso;
    private JButton btnPrimero, btnAnterior, btnSiguiente, btnUltimo, btnNuevo, btnModificar, btnGuardar, btnCancelar;
    private JButton btnBorrar, btnBuscar;
    private JTable tblTabla;
    private JScrollPane scrTabla;

    private String tiposId [] = {"RFC", "CURP", "INE", "Pasaporte",
            "Acta de nacimiento"};
    private String ciudades [] = {"Chihuahua", "Juárez", "Delicias", "Parral", "Cuauhtémoc", "Nuevo casas Grandes",
            "Camrgo", "Jímenez", "Meoqui", "Ojinaga"};
    private int clienteActual = 0;
    private boolean esNuevo = false;

    private Datos misDatos;
    private DefaultTableModel miTabla;

    public void setDatos(Datos datos){
        misDatos = datos;
    }


    public frmClientes(){
        setClosable(true);  //permisos para cerrar
        setIconifiable(true);  //permiso para minimizar
        setResizable(false);  //permiso para cambiar el temaño de la ventana
        setTitle("Clientes");  //nombre de la venta
        setLayout(null);  //la salida se va a organizar con otro procedimiento
        setSize(850,500);

        Icon icoPrimero = new ImageIcon(getClass().getResource("/botones/btnPrimero.png"));
        Icon icoAtras = new ImageIcon(getClass().getResource("/botones/btnAnterior.png"));
        Icon icoSiguiente = new ImageIcon(getClass().getResource("/botones/btnSiguiente.png"));
        Icon icoUltimo = new ImageIcon(getClass().getResource("/botones/btnUltimo.png"));
        Icon icoNuevo = new ImageIcon(getClass().getResource("/botones/btnNuevo.png"));
        Icon icoModificar = new ImageIcon(getClass().getResource("/botones/btnModificar.png"));
        Icon icoGuardar = new ImageIcon(getClass().getResource("/botones/btnGuardar.png"));
        Icon icoCancelar = new ImageIcon(getClass().getResource("/botones/btnCancelar.png"));
        Icon icoBorrar = new ImageIcon(getClass().getResource("/botones/btnBorrar.png"));
        Icon icoBuscar = new ImageIcon(getClass().getResource("/botones/btnBuscar.png"));

        lblCliente = new JLabel("ID Cliente: *");
        txtIdCliente = new JTextField(12);

        lblTipoId = new JLabel("Tipo identificación: *");
        cmbTipoId = new JComboBox(tiposId);

        lblNombres = new JLabel("Nombres: *");
        txtNombres = new JTextField(30);

        lblApellidos = new JLabel("Apellidos: *");
        txtApellidos = new JTextField(30);

        lblDireccion = new JLabel("Dirección: ");
        txtDireccion = new JTextField(50);

        lblTelefono = new JLabel("Telefono: ");
        txtTelefono = new JTextField(20);

        lblCiudad = new JLabel("Ciudad: ");
        cmbCiudad = new JComboBox(ciudades);

        lblFechaNacimiento = new JLabel("Fecha de nacimiento: ");
        dchFechaNacimiento = new JDateChooser();

        lblFechaIngreso = new JLabel("Fecha de ingreso: ");
        dchFechaIngreso = new JDateChooser();


        lblMensaje = new JLabel("Campos obligatorios: *");
        //txtMensaje = new JTextField(10);

        btnPrimero = new JButton(icoPrimero);
        btnAnterior = new JButton(icoAtras);
        btnSiguiente = new JButton(icoSiguiente);
        btnUltimo = new JButton(icoUltimo);
        btnNuevo = new JButton(icoNuevo);
        btnModificar = new JButton(icoModificar);
        btnGuardar = new JButton(icoGuardar);
        btnCancelar = new JButton(icoCancelar);
        btnBorrar = new JButton(icoBorrar);
        btnBuscar = new JButton(icoBuscar);

        tblTabla = new JTable();
        scrTabla = new JScrollPane();

        btnPrimero.setToolTipText("Va al primer registro");
        btnAnterior.setToolTipText("Va al anterior registro");
        btnSiguiente.setToolTipText("Va al siguiente registro");
        btnUltimo.setToolTipText("Va al ultimo registro");
        btnNuevo.setToolTipText("Crear un nuevo registro");
        btnModificar.setToolTipText("Modifica un registro");
        btnGuardar.setToolTipText("Guarda los cambios en el registro");
        btnCancelar.setToolTipText("Cancela los cambios hechos al registro");
        btnBorrar.setToolTipText("Borra el registro actual");
        btnBuscar.setToolTipText("Busca un registro");

        scrTabla.setViewportView(tblTabla);

        add(lblCliente);
        add(txtIdCliente);

        add(lblTipoId);
        add(cmbTipoId);

        add(lblNombres);
        add(txtNombres);

        add(lblApellidos);
        add(txtApellidos);

        add(lblDireccion);
        add(txtDireccion);

        add(lblTelefono);
        add(txtTelefono);

        add(lblCiudad);
        add(cmbCiudad);

        add(lblFechaNacimiento);
        add(dchFechaNacimiento);

        add(lblFechaIngreso);
        add(dchFechaIngreso);

        add(lblMensaje);

        add(btnPrimero);
        add(btnAnterior);
        add(btnSiguiente);
        add(btnUltimo);
        add(btnNuevo);
        add(btnModificar);
        add(btnGuardar);
        add(btnCancelar);
        add(btnBorrar);
        add(btnBuscar);

        add(scrTabla);

        lblCliente.reshape(20,20,110,20);
        txtIdCliente.reshape(130,20,100,20);
        lblTipoId.reshape(250, 20,120,20);
        cmbTipoId.reshape(370,20,130,20);

        lblNombres.reshape(20,45,110,20);
        txtNombres.reshape(130,45,370,20);

        lblApellidos.reshape(20,70,110,20);
        txtApellidos.reshape(130,70,370,20);

        lblDireccion.reshape(20,95,110,20);
        txtDireccion.reshape(130,95,370,20);

        lblTelefono.reshape(20,120,110,20);
        txtTelefono.reshape(130,120,100,20);
        lblCiudad.reshape(300,120,120,20);
        cmbCiudad.reshape(400,120,100,20);

        lblFechaNacimiento.reshape(20,145,110,20);
        dchFechaNacimiento.reshape(130,145,100,20);
        lblFechaIngreso.reshape(300,145,120,20);
        dchFechaIngreso.reshape(400,145,100,20);

        lblMensaje.reshape(20,170,400,20);

        btnPrimero.reshape(20,195,45,45);
        btnAnterior.reshape(70,195,45,45);
        btnSiguiente.reshape(120,195,45,45);
        btnUltimo.reshape(170,195,45,45);
        btnNuevo.reshape(220,195,45,45);
        btnModificar.reshape(270,195,45,45);
        btnGuardar.reshape(320,195,45,45);
        btnCancelar.reshape(370,195,45,45);
        btnBorrar.reshape(420,195,45,45);
        btnBuscar.reshape(470,195,45,45);

        scrTabla.reshape(20,245,800,200);


        addInternalFrameListener(new InternalFrameListener() {
            @Override
            public void internalFrameOpened(InternalFrameEvent e) {
                formInternalFrameOpened(e);
            }

            @Override
            public void internalFrameClosing(InternalFrameEvent e) {

            }

            @Override
            public void internalFrameClosed(InternalFrameEvent e) {

            }

            @Override
            public void internalFrameIconified(InternalFrameEvent e) {

            }

            @Override
            public void internalFrameDeiconified(InternalFrameEvent e) {

            }

            @Override
            public void internalFrameActivated(InternalFrameEvent e) {

            }

            @Override
            public void internalFrameDeactivated(InternalFrameEvent e) {

            }
        });

        btnPrimero.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnPrimeroActionPerformed(e);
            }
        });

        btnAnterior.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnAnteriorActionPerformed(e);
            }
        });

        btnSiguiente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnSiguienteActionPerformed(e);
            }
        });

        btnUltimo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnUltimoActionPerformed(e);
            }
        });

        btnNuevo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnNuevoActionPerformed(e);
            }
        });

        btnModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnModificarActionPerformed(e);
            }
        });

        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnGuardarActionPerformed(e);
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnCancelarActionPerformed(e);
            }
        });

        btnBorrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnBorrarActionPerformed(e);
            }
        });

        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnBuscarActionPerformed(e);
            }
        });
    }

    private void formInternalFrameOpened(InternalFrameEvent e){
        cargarTabla();
        mostrarRegistro();
        deshabilitarCampos();
    }

    private void cargarTabla(){
        String titulos [] = {"ID Cliente", "Tipo ID", "Nombres", "Apellidos", "Direccion", "Telefono", "Ciudad", "F. nacimiento", "F. ingreso"};
        String registro[] = new String[9];
        miTabla = new DefaultTableModel(null, titulos);
        for(int i = 0; i < misDatos.getNumeroClientes(); i++){
            registro[0] = misDatos.getClientes()[i].getIdCliente();
            registro[1] = tipoId(misDatos.getClientes()[i].getTipoId());
            registro[2] = misDatos.getClientes()[i].getNombres();
            registro[3] = misDatos.getClientes()[i].getApellidos();
            registro[4] = misDatos.getClientes()[i].getDireccion();
            registro[5] = misDatos.getClientes()[i].getTelefono();
            registro[6] = ciudad(misDatos.getClientes()[i].getCiudad());
            registro[7] = Utilidades.formatDate(misDatos.getClientes()[i].getFechaNacimiento());
            registro[8] = Utilidades.formatDate(misDatos.getClientes()[i].getFechaIngreso());
            miTabla.addRow(registro);
        }

        tblTabla.setModel(miTabla);
    }

    private void mostrarRegistro(){
        if(misDatos.getNumeroClientes() == 0) return;
        txtIdCliente.setText(misDatos.getClientes()[clienteActual].getIdCliente());
        cmbTipoId.setSelectedIndex(misDatos.getClientes()[clienteActual].getTipoId());
        txtNombres.setText(misDatos.getClientes()[clienteActual].getNombres());
        txtApellidos.setText(misDatos.getClientes()[clienteActual].getApellidos());
        txtDireccion.setText(misDatos.getClientes()[clienteActual].getDireccion());
        txtTelefono.setText(misDatos.getClientes()[clienteActual].getTelefono());
        cmbCiudad.setSelectedIndex(misDatos.getClientes()[clienteActual].getCiudad());
        dchFechaNacimiento.setDate(misDatos.getClientes()[clienteActual].getFechaNacimiento());
        dchFechaIngreso.setDate(misDatos.getClientes()[clienteActual].getFechaIngreso());
    }

    private void deshabilitarCampos(){

        btnPrimero.setEnabled(true);
        btnAnterior.setEnabled(true);
        btnSiguiente.setEnabled(true);
        btnUltimo.setEnabled(true);
        btnNuevo.setEnabled(true);
        btnModificar.setEnabled(true);
        btnBorrar.setEnabled(true);
        btnBuscar.setEnabled(true);

        btnGuardar.setEnabled(false);
        btnCancelar.setEnabled(false);

        txtIdCliente.setEnabled(false);
        cmbTipoId.setEnabled(false);
        txtNombres.setEnabled(false);
        txtApellidos.setEnabled(false);
        txtDireccion.setEnabled(false);
        txtTelefono.setEnabled(false);
        cmbCiudad.setEnabled(false);
        dchFechaNacimiento.setEnabled(false);
        dchFechaIngreso.setEnabled(false);
    }

    private void habilitarCampos(){

        btnPrimero.setEnabled(false);
        btnAnterior.setEnabled(false);
        btnSiguiente.setEnabled(false);
        btnUltimo.setEnabled(false);
        btnNuevo.setEnabled(false);
        btnModificar.setEnabled(false);
        btnBorrar.setEnabled(false);
        btnBuscar.setEnabled(false);

        btnGuardar.setEnabled(true);
        btnCancelar.setEnabled(true);

        txtIdCliente.setEnabled(true);
        cmbTipoId.setEnabled(true);
        txtNombres.setEnabled(true);
        txtApellidos.setEnabled(true);
        txtDireccion.setEnabled(true);
        txtTelefono.setEnabled(true);
        cmbCiudad.setEnabled(true);
        dchFechaNacimiento.setEnabled(true);
        dchFechaIngreso.setEnabled(true);
    }

    private String tipoId(int id){
        switch (id){
            case 0:
                return "RFC";
            case 1:
                return "CURP";
            case 2:
                return "INE";
            case 3:
                return "Pasaporte";
            case 4:
                return "Acta de nacimiento";
            default:
                return "Desconocido";

        }
    }

    private String ciudad(int id){
        switch (id){
            case 0:
                return "Chihuahua";
            case 1:
                return "Juárez";
            case 2:
                return "Delicias";
            case 3:
                return "Parral";
            case 4:
                return "Cuauhtémoc";
            case 5:
                return "Nuevo casas Grandes";
            case 6:
                return "Camrgo";
            case 7:
                return "Jímenez";
            case 8:
                return "Meoqui";
            case 9:
                return "Ojinaga";
            default:
                return "Desconocido";

        }
    }

    private void btnPrimeroActionPerformed(ActionEvent e){
        clienteActual = 0;
        mostrarRegistro();
    }

    private void btnAnteriorActionPerformed(ActionEvent e){
        if(clienteActual == 0) return;
        clienteActual--;
        mostrarRegistro();
    }

    private void btnSiguienteActionPerformed(ActionEvent e){
        if(clienteActual == misDatos.getNumeroClientes() - 1) return;
        clienteActual++;
        mostrarRegistro();
    }

    private void btnUltimoActionPerformed(ActionEvent e){
        clienteActual = misDatos.getNumeroClientes() - 1;
        mostrarRegistro();
    }

    private void btnNuevoActionPerformed(ActionEvent e){

        habilitarCampos();
        txtIdCliente.setText("");
        cmbTipoId.setSelectedIndex(-1);
        txtNombres.setText("");
        txtApellidos.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        cmbCiudad.setSelectedIndex(-1);
        dchFechaNacimiento.setDate(new Date());
        dchFechaIngreso.setDate(new Date());

        txtIdCliente.setEnabled(true);
        txtIdCliente.requestFocusInWindow();

        esNuevo = true;

    }

    private void btnModificarActionPerformed(ActionEvent e){
        habilitarCampos();
        cmbTipoId.requestFocusInWindow();
        esNuevo = false;
    }

    private void btnGuardarActionPerformed(ActionEvent e){
        if(txtIdCliente.getText().equals("")){
            JOptionPane.showMessageDialog(this,
                    "Debe de ingresar un ID de Cliente");
            txtIdCliente.requestFocusInWindow();
            return;
        }

        if(cmbTipoId.getSelectedIndex() == -1){
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un tipo de identificación para el cliente");
            cmbTipoId.requestFocusInWindow();
            return;
        }

        if(txtNombres.getText().equals("")){
            JOptionPane.showMessageDialog(this,
                    "Debe de ingresar un nombre(s) para cliente");
            txtNombres.requestFocusInWindow();
            return;
        }

        if(txtApellidos.getText().equals("")){
            JOptionPane.showMessageDialog(this,
                    "Debe de ingresar un apellido(s) para cliente");
            txtApellidos.requestFocusInWindow();
            return;
        }



        int pos = misDatos.posicionCliente(txtIdCliente.getText());
        if(esNuevo && pos != -1){
            JOptionPane.showMessageDialog(this,
                    "El cliente ya existe");
            txtIdCliente.requestFocusInWindow();
            return;
        }

        Cliente miCliente = new Cliente(txtIdCliente.getText(),
                cmbTipoId.getSelectedIndex(),
                txtNombres.getText(),
                txtApellidos.getText(),
                txtDireccion.getText(),
                txtTelefono.getText(),
                cmbCiudad.getSelectedIndex(),
                dchFechaNacimiento.getDate(),
                dchFechaIngreso.getDate());

        String mensaje = "";

        if(!esNuevo && pos == -1){
            JOptionPane.showMessageDialog(this,
                    "El cliente no existe. No se puede modificar.");
            return;
        }

        if(esNuevo){
            mensaje = misDatos.nuevoCliente(miCliente);
        } else {
            mensaje = misDatos.modificarCliente(miCliente, pos);
        }

        JOptionPane.showMessageDialog(this, mensaje);
        cargarTabla();
        deshabilitarCampos();
    }
    private void btnCancelarActionPerformed(ActionEvent e){
        clienteActual = 0;
        mostrarRegistro();
        deshabilitarCampos();
    }
    private void btnBorrarActionPerformed(ActionEvent e){
        int rta = JOptionPane.showConfirmDialog(this, "Borrar cliente?");
        if(rta != 0) return;

        String mensaje = misDatos.eliminarCliente(clienteActual);

        JOptionPane.showMessageDialog(this, mensaje);

        clienteActual = 0;
        cargarTabla();
        mostrarRegistro();

    }
    private void btnBuscarActionPerformed(ActionEvent e){
        String idCliente = JOptionPane.showInputDialog(this, "Ingrese el ID de cliente que desea buscar");
        if(idCliente.equals("")) return;

        int pos = misDatos.posicionCliente(idCliente);
        if(pos == - 1){
            JOptionPane.showMessageDialog(this, "Cliente no existe");
            return;
        }

        clienteActual = pos;
        mostrarRegistro();
    }

}
