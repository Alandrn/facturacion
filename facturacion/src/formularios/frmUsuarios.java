package formularios;

import clases.Datos;
import clases.Usuario;

import javax.swing.*;
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.InternalFrameListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frmUsuarios extends JInternalFrame {
    private JLabel lblUsuario, lblPerfil, lblNombres, lblApellidos, lblClave, lblConfirmacion, lblMensaje;
    private JPasswordField txtClave, txtConfirmacion;
    private JTextField txtUsuario, txtNombres, txtApellidos;
    private JComboBox cbPerfil;
    private JButton btnPrimero, btnAnterior, btnSiguiente, btnUltimo, btnNuevo;
    private JButton btnModificar, btnGuardar, btnCancelar, btnBorrar, btnBuscar;
    private JTable tblTabla;
    private JScrollPane scrTabla;
    private String perfiles [] = {"Admnistrador", "Empleado"};
    private int usuarioActual = 0;
    private boolean esNuevo = false;

    private Datos misDatos;
    private DefaultTableModel miTabla;

    public void setDatos(Datos datos){
        misDatos = datos;
    }

    public frmUsuarios(){
        setClosable(true);
        setIconifiable(true);
        setResizable(true);
        setTitle("Usuarios");
        setLayout(null);
        setSize(550, 490);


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

        lblUsuario = new JLabel("ID usuario: *");
        txtUsuario = new JTextField(10);

        lblPerfil = new JLabel("Perfil: *");
        cbPerfil = new JComboBox(perfiles);

        lblNombres = new JLabel("Nombres: *");
        txtNombres = new JTextField(10);

        lblApellidos = new JLabel("Apellidos: *");
        txtApellidos = new JTextField(10);

        lblClave = new JLabel("Clave: *");
        txtClave = new JPasswordField(10);

        lblConfirmacion = new JLabel("Confirmacion: *");
        txtConfirmacion = new JPasswordField(10);

        lblMensaje = new JLabel("Campos obligatotios: *");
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

        add(lblUsuario);
        add(txtUsuario);

        add(lblPerfil);
        add(cbPerfil);

        add(lblNombres);
        add(txtNombres);

        add(lblApellidos);
        add(txtApellidos);

        add(lblClave);
        add(txtClave);

        add(lblConfirmacion);
        add(txtConfirmacion);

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

        lblUsuario.reshape(20,20,110,20);
        txtUsuario.reshape(130,20,100,20);

        lblPerfil.reshape(300, 20,120,20);
        cbPerfil.reshape(400,20,100,20);

        lblNombres.reshape(20,45,110,20);
        txtNombres.reshape(130,45,370,20);

        lblApellidos.reshape(20,70,110,20);
        txtApellidos.reshape(130,70,370,20);

        lblClave.reshape(20,95,110,20);
        txtClave.reshape(130,95,100,20);

        lblConfirmacion.reshape(300,95,120,20);
        txtConfirmacion.reshape(400,95,100,20);

        lblMensaje.reshape(20,120,400,20);

        btnPrimero.reshape(20,145,45,45);
        btnAnterior.reshape(70,145,45,45);
        btnSiguiente.reshape(120,145,45,45);
        btnUltimo.reshape(170,145,45,45);
        btnNuevo.reshape(220,145,45,45);
        btnModificar.reshape(270,145,45,45);
        btnGuardar.reshape(320,145,45,45);
        btnCancelar.reshape(370,145,45,45);
        btnBorrar.reshape(420,145,45,45);
        btnBuscar.reshape(470,145,45,45);

        scrTabla.reshape(20,195,500,200);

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

        txtUsuario.setEnabled(false);
        cbPerfil.setEnabled(false);
        txtNombres.setEnabled(false);
        txtApellidos.setEnabled(false);
        txtClave.setEnabled(false);
        txtConfirmacion.setEnabled(false);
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

//        txtUsuario.setEnabled(true);
        cbPerfil.setEnabled(true);
        txtNombres.setEnabled(true);
        txtApellidos.setEnabled(true);
        txtClave.setEnabled(true);
        txtConfirmacion.setEnabled(true);
    }

    private void formInternalFrameOpened(InternalFrameEvent e){
        cargarTabla();
        mostrarRegistro();
        deshabilitarCampos();
    }

    private void cargarTabla(){
        String titulos [] = {"ID Usuario", "Perfil", "Nombres", "Apellidos"};
        String registro[] = new String[4];
        miTabla = new DefaultTableModel(null, titulos);
        for(int i = 0; i < misDatos.getNumeroUsuarios(); i++){
            registro[0] = misDatos.getUsuarios()[i].getIdUsuario();
            registro[1] = perfil(misDatos.getUsuarios()[i].getPerfil());
            registro[2] = misDatos.getUsuarios()[i].getNombres();
            registro[3] = misDatos.getUsuarios()[i].getApellidos();
            miTabla.addRow(registro);
        }

        tblTabla.setModel(miTabla);
    }

    private String perfil(int id){
        switch (id){
            case 0:
                return "Administrador";
            case 1:
                return "Empleado";
            default:
                return "Desconocido";

        }
    }

    private void mostrarRegistro(){
        if(misDatos.getNumeroUsuarios() == 0) return;
        txtUsuario.setText(misDatos.getUsuarios()[usuarioActual].getIdUsuario());
        cbPerfil.setSelectedIndex(misDatos.getUsuarios()[usuarioActual].getPerfil());
        txtNombres.setText(misDatos.getUsuarios()[usuarioActual].getNombres());
        txtApellidos.setText(misDatos.getUsuarios()[usuarioActual].getApellidos());
        txtClave.setText(misDatos.getUsuarios()[usuarioActual].getClave());
        txtConfirmacion.setText(misDatos.getUsuarios()[usuarioActual].getClave());
    }

    private void btnPrimeroActionPerformed(ActionEvent e){
        usuarioActual = 0;
        mostrarRegistro();
    }
    private void btnAnteriorActionPerformed(ActionEvent e){
        if(usuarioActual == 0) return;
        usuarioActual--;
        mostrarRegistro();
    }
    private void btnSiguienteActionPerformed(ActionEvent e){
        if(usuarioActual == misDatos.getNumeroUsuarios() - 1) return;
        usuarioActual++;
        mostrarRegistro();
    }
    private void btnUltimoActionPerformed(ActionEvent e){
        usuarioActual = misDatos.getNumeroUsuarios() - 1;
        mostrarRegistro();
    }
    private void btnNuevoActionPerformed(ActionEvent e){

        habilitarCampos();
        txtUsuario.setText("");
        cbPerfil.setSelectedIndex(-1);
        txtNombres.setText("");
        txtApellidos.setText("");
        txtClave.setText("");
        txtConfirmacion.setText("");

        txtUsuario.setEnabled(true);
        txtUsuario.requestFocusInWindow();

        esNuevo = true;

    }
    private void btnModificarActionPerformed(ActionEvent e){
        habilitarCampos();
        cbPerfil.requestFocusInWindow();
        esNuevo = false;
    }
    private void btnGuardarActionPerformed(ActionEvent e){
        if(txtUsuario.getText().equals("")){
            JOptionPane.showMessageDialog(this,
                    "Debe de ingresar un ID de usuarios");
            txtUsuario.requestFocusInWindow();
            return;
        }

        if(cbPerfil.getSelectedIndex() == -1){
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un perfil para el usuario");
            cbPerfil.requestFocusInWindow();
            return;
        }

        if(txtNombres.getText().equals("")){
            JOptionPane.showMessageDialog(this,
                    "Debe de ingresar un nombre(s) para usuario");
            txtNombres.requestFocusInWindow();
            return;
        }

        if(txtApellidos.getText().equals("")){
            JOptionPane.showMessageDialog(this,
                    "Debe de ingresar un apellido(s) para usuario");
            txtApellidos.requestFocusInWindow();
            return;
        }

        String clave = String.valueOf(txtClave.getPassword());
        String confirmacion = String.valueOf(txtConfirmacion.getPassword());

        if(clave.equals("")){
            JOptionPane.showMessageDialog(this,
                    "Debe de ingresar una clave para usuario");
            txtClave.requestFocusInWindow();
            return;
        }

        if(confirmacion.equals("")){
            JOptionPane.showMessageDialog(this,
                    "Debe de ingresar una confirmacion de la clave para usuario");
            txtConfirmacion.requestFocusInWindow();
            return;
        }

        if(!clave.equals(confirmacion)){
            JOptionPane.showMessageDialog(this,
                    "La clave y la confirmacion no son iguales");
            txtClave.setText("");
            txtConfirmacion.setText("");
            txtClave.requestFocusInWindow();
            return;
        }

        int pos = misDatos.posicionUsuario(txtUsuario.getText());
        if(esNuevo && pos != -1){
            JOptionPane.showMessageDialog(this,
                    "El usuario ya existe");
            txtUsuario.requestFocusInWindow();
            return;
        }

        Usuario miUsuario = new Usuario(txtUsuario.getText(), txtNombres.getText(),
                txtApellidos.getText(), clave, cbPerfil.getSelectedIndex());

        String mensaje = "";

        if(esNuevo){
            mensaje = misDatos.nuevoUsuario(miUsuario);
        } else {
            mensaje = misDatos.modificarUsuario(miUsuario, pos);
        }

        JOptionPane.showMessageDialog(this, mensaje);
        cargarTabla();
        deshabilitarCampos();
    }
    private void btnCancelarActionPerformed(ActionEvent e){
        usuarioActual = 0;
        mostrarRegistro();
        deshabilitarCampos();
    }
    private void btnBorrarActionPerformed(ActionEvent e){
        int rta = JOptionPane.showConfirmDialog(this, "Borrar usuario?");
        if(rta != 0) return;

        String mensaje = misDatos.eliminarUsuario(usuarioActual);

        JOptionPane.showMessageDialog(this, mensaje);

        usuarioActual = 0;
        cargarTabla();
        mostrarRegistro();

    }
    private void btnBuscarActionPerformed(ActionEvent e){
        String idUsuario = JOptionPane.showInputDialog(this, "Ingrese el ID de usuario que desea buscar");
        if(idUsuario.equals("")) return;

        int pos = misDatos.posicionUsuario(idUsuario);
        if(pos == - 1){
            JOptionPane.showMessageDialog(this, "Usuario no existe");
            return;
        }

        usuarioActual = pos;
        mostrarRegistro();
    }
}
