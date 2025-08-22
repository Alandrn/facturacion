package formularios;

import clases.Datos;
import clases.Proveedor;

import javax.swing.*;
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.InternalFrameListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frmProveedores extends JInternalFrame {

    private JLabel lblClave, lblNombre, lblProducto, lblDomicilio, lblCiudad, lblCorreo, lblTelefono, lblMensaje;
    private JTextField txtClave, txtNombre, txtProducto, txtCorreo, txtTelefono;
    private JComboBox cmbCiudad;
    private JTextArea txtDomicilio;
    private JButton btnPrimero, btnAnterior, btnSiguiente, btnUltimo, btnNuevo;
    private JButton btnModificar, btnGuardar, btnCancelar, btnBorrar, btnBuscar;
    private JTable tblTabla;
    private JScrollPane scrTabla;

    private int proveedorActual = 0;
    private boolean esNuevo = false;

    private String[] ciudades = {
            "Chihuahua", "Juárez", "Delicias", "Parral", "Cuauhtémoc", "Nuevo casas Grandes",
            "Camrgo", "Jímenez", "Meoqui", "Ojinaga"
    };

    private Datos misDatos;
    private DefaultTableModel miTabla;

    public void setDatos(Datos datos){
        misDatos = datos;
    }

    public frmProveedores(){
        setClosable(true);
        setIconifiable(true);
        setResizable(false);
        setTitle("Proveedores");
        setLayout(null);
        setSize(750, 550);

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

        // Labels
        lblClave = new JLabel("Clave: *");
        lblNombre = new JLabel("Nombre: *");
        lblProducto = new JLabel("Producto: *");
        lblDomicilio = new JLabel("Domicilio:");
        lblCiudad = new JLabel("Ciudad:");
        lblCorreo = new JLabel("Correo:");
        lblTelefono = new JLabel("Teléfono:");
        lblMensaje = new JLabel("Campos Obligatorios: *");

        // TextFields y TextArea
        txtClave = new JTextField(15);
        txtNombre = new JTextField(50);
        txtProducto = new JTextField(50);
        cmbCiudad = new JComboBox(ciudades);
        txtCorreo = new JTextField(50);
        txtTelefono = new JTextField(15);

        txtDomicilio = new JTextArea(3, 50);

        // Botones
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

        // Tabla
        tblTabla = new JTable();
        scrTabla = new JScrollPane();

        scrTabla.setViewportView(tblTabla);

        // Posicionar componentes (usando setBounds para mantener coherencia con el resto)
        lblClave.setBounds(20, 20, 100, 25);
        txtClave.setBounds(130, 20, 150, 25);

        lblNombre.setBounds(20, 50, 100, 25);
        txtNombre.setBounds(130, 50, 450, 25);

        lblProducto.setBounds(20, 80, 100, 25);
        txtProducto.setBounds(130, 80, 450, 25);

        lblDomicilio.setBounds(20, 110, 100, 25);
        txtDomicilio.setBounds(130, 110, 450, 60);

        lblCiudad.setBounds(20, 180, 100, 25);
        cmbCiudad.setBounds(130, 180, 200, 25);

        lblCorreo.setBounds(20, 210, 100, 25);
        txtCorreo.setBounds(130, 210, 300, 25);

        lblTelefono.setBounds(20, 240, 100, 25);
        txtTelefono.setBounds(130, 240, 200, 25);

        lblMensaje.setBounds(20, 270, 300, 25);

        btnPrimero.setBounds(20, 300, 45, 45);
        btnAnterior.setBounds(70, 300, 45, 45);
        btnSiguiente.setBounds(120, 300, 45, 45);
        btnUltimo.setBounds(170, 300, 45, 45);
        btnNuevo.setBounds(220, 300, 45, 45);
        btnModificar.setBounds(270, 300, 45, 45);
        btnGuardar.setBounds(320, 300, 45, 45);
        btnCancelar.setBounds(370, 300, 45, 45);
        btnBorrar.setBounds(420, 300, 45, 45);
        btnBuscar.setBounds(470, 300, 45, 45);

        scrTabla.setBounds(20, 380, 610, 120);



        // Agregar al formulario
        add(lblClave);
        add(txtClave);
        add(lblNombre);
        add(txtNombre);
        add(lblProducto);
        add(txtProducto);
        add(lblDomicilio);
        add(txtDomicilio);
        add(lblCiudad);
        add(cmbCiudad);
        add(lblCorreo);
        add(txtCorreo);
        add(lblTelefono);
        add(txtTelefono);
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

        // Inicializar estado campos y tabla
        deshabilitarCampos();

        // Listeners botones
        btnPrimero.addActionListener(e -> {
            proveedorActual = 0;
            mostrarRegistro();
        });

        btnAnterior.addActionListener(e -> {
            if(proveedorActual > 0){
                proveedorActual--;
                mostrarRegistro();
            }
        });

        btnSiguiente.addActionListener(e -> {
            if(proveedorActual < misDatos.getNumeroProveedores() - 1){
                proveedorActual++;
                mostrarRegistro();
            }
        });

        btnUltimo.addActionListener(e -> {
            proveedorActual = misDatos.getNumeroProveedores() - 1;
            mostrarRegistro();
        });

        btnNuevo.addActionListener(e -> {
            habilitarCampos();
            limpiarCampos();
            txtClave.requestFocusInWindow();
            esNuevo = true;
        });

        btnModificar.addActionListener(e -> {
            if(misDatos.getNumeroProveedores() == 0) return;
            habilitarCampos();
            txtClave.setEnabled(false);
            esNuevo = false;
        });

        btnGuardar.addActionListener(e -> btnGuardarActionPerformed());

        btnCancelar.addActionListener(e -> {
            deshabilitarCampos();
            mostrarRegistro();
        });

        btnBorrar.addActionListener(e -> btnBorrarActionPerformed());

        btnBuscar.addActionListener(e -> btnBuscarActionPerformed());

        // Evento internal frame para cargar tabla y mostrar primer registro
        addInternalFrameListener(new InternalFrameListener() {
            @Override
            public void internalFrameOpened(InternalFrameEvent e) {
                cargarTabla();
                if(misDatos.getNumeroProveedores() > 0){
                    proveedorActual = 0;
                    mostrarRegistro();
                }
                deshabilitarCampos();
            }
            public void internalFrameClosing(InternalFrameEvent e) {}
            public void internalFrameClosed(InternalFrameEvent e) {}
            public void internalFrameIconified(InternalFrameEvent e) {}
            public void internalFrameDeiconified(InternalFrameEvent e) {}
            public void internalFrameActivated(InternalFrameEvent e) {}
            public void internalFrameDeactivated(InternalFrameEvent e) {}
        });
    }

    private void limpiarCampos(){
        txtClave.setText("");
        txtNombre.setText("");
        txtProducto.setText("");
        txtDomicilio.setText("");
        cmbCiudad.setSelectedIndex(-1);
        txtCorreo.setText("");
        txtTelefono.setText("");
    }

    private void habilitarCampos(){
        txtClave.setEnabled(true);
        txtNombre.setEnabled(true);
        txtProducto.setEnabled(true);
        txtDomicilio.setEnabled(true);
        cmbCiudad.setEnabled(true);
        txtCorreo.setEnabled(true);
        txtTelefono.setEnabled(true);

        btnGuardar.setEnabled(true);
        btnCancelar.setEnabled(true);

        btnPrimero.setEnabled(false);
        btnAnterior.setEnabled(false);
        btnSiguiente.setEnabled(false);
        btnUltimo.setEnabled(false);
        btnNuevo.setEnabled(false);
        btnModificar.setEnabled(false);
        btnBorrar.setEnabled(false);
        btnBuscar.setEnabled(false);
    }

    private void deshabilitarCampos(){
        txtClave.setEnabled(false);
        txtNombre.setEnabled(false);
        txtProducto.setEnabled(false);
        txtDomicilio.setEnabled(false);
        cmbCiudad.setEnabled(false);
        txtCorreo.setEnabled(false);
        txtTelefono.setEnabled(false);

        btnGuardar.setEnabled(false);
        btnCancelar.setEnabled(false);

        btnPrimero.setEnabled(true);
        btnAnterior.setEnabled(true);
        btnSiguiente.setEnabled(true);
        btnUltimo.setEnabled(true);
        btnNuevo.setEnabled(true);
        btnModificar.setEnabled(true);
        btnBorrar.setEnabled(true);
        btnBuscar.setEnabled(true);
    }

    private void mostrarRegistro(){
        if(misDatos.getNumeroProveedores() == 0) return;

        Proveedor p = misDatos.getProveedores()[proveedorActual];
        txtClave.setText(p.getClave());
        txtNombre.setText(p.getNombre());
        txtProducto.setText(p.getProducto());
        txtDomicilio.setText(p.getDomicilio());
        cmbCiudad.setSelectedItem(p.getCiudad());
        txtCorreo.setText(p.getCorreo());
        txtTelefono.setText(p.getTelefono());
    }

    private void cargarTabla(){
        String[] titulos = {"Clave", "Nombre", "Producto", "Domicilio", "Ciudad", "Correo", "Teléfono"};
        miTabla = new DefaultTableModel(null, titulos);

        for(int i=0; i < misDatos.getNumeroProveedores(); i++){
            Proveedor p = misDatos.getProveedores()[i];
            String[] registro = {
                    p.getClave(),
                    p.getNombre(),
                    p.getProducto(),
                    p.getDomicilio(),
                    p.getCiudad(),
                    p.getCorreo(),
                    p.getTelefono()
            };
            miTabla.addRow(registro);
        }
        tblTabla.setModel(miTabla);
    }

    private void btnGuardarActionPerformed(){
        if(txtClave.getText().trim().equals("")){
            JOptionPane.showMessageDialog(this, "Debe ingresar una clave");
            txtClave.requestFocusInWindow();
            return;
        }
        if(txtNombre.getText().trim().equals("")){
            JOptionPane.showMessageDialog(this, "Debe ingresar un nombre");
            txtNombre.requestFocusInWindow();
            return;
        }
        if(txtProducto.getText().trim().equals("")){
            JOptionPane.showMessageDialog(this, "Debe ingresar un producto");
            txtProducto.requestFocusInWindow();
            return;
        }

        String clave = txtClave.getText().trim();
        int pos = misDatos.posicionProveedor(clave);

        if(esNuevo && pos != -1){
            JOptionPane.showMessageDialog(this, "La clave ya existe");
            txtClave.requestFocusInWindow();
            return;
        }

        Proveedor p = new Proveedor(
                clave,
                txtNombre.getText().trim(),
                txtProducto.getText().trim(),
                txtDomicilio.getText().trim(),
                cmbCiudad.getSelectedItem() != null ? cmbCiudad.getSelectedItem().toString() : "",
                txtCorreo.getText().trim(),
                txtTelefono.getText().trim()
        );

        String mensaje = "";
        if(esNuevo){
            mensaje = misDatos.nuevoProveedor(p);
        } else {
            mensaje = misDatos.modificarProveedor(p, pos);
        }

        JOptionPane.showMessageDialog(this, mensaje);
        cargarTabla();
        deshabilitarCampos();
    }

    private void btnBorrarActionPerformed(){
        if(misDatos.getNumeroProveedores() == 0) return;

        int rta = JOptionPane.showConfirmDialog(this, "¿Desea borrar el proveedor?");
        if(rta != 0) return;

        String clave = txtClave.getText();
        int pos = misDatos.posicionProveedor(clave);
        if(pos == -1){
            JOptionPane.showMessageDialog(this, "Proveedor no encontrado");
            return;
        }

        String mensaje = misDatos.eliminarProveedor(pos);
        JOptionPane.showMessageDialog(this, mensaje);

        proveedorActual = 0;
        cargarTabla();
        mostrarRegistro();
    }

    private void btnBuscarActionPerformed(){
        String clave = JOptionPane.showInputDialog(this, "Ingrese la clave del proveedor a buscar");
        if(clave == null || clave.trim().equals("")) return;

        int pos = misDatos.posicionProveedor(clave.trim());
        if(pos == -1){
            JOptionPane.showMessageDialog(this, "Proveedor no encontrado");
            return;
        }
        proveedorActual = pos;
        mostrarRegistro();
    }
}
