package formularios;

import clases.Datos;
import clases.Producto;
import clases.Usuario;

import javax.swing.*;
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.InternalFrameListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frmProductos extends JInternalFrame {

    private JLabel lblMedida, lblIdProducto, lblDescripcion, lblPrecio, lblIVA, lblNota, lblMensaje;
    private JTextField txtMedida, txtIdProducto, txtDescripcion, txtPrecio;
    private JTextArea txtNota;
    private JComboBox cbIVA;
    private JButton btnPrimero, btnAnterior, btnSiguiente, btnUltimo, btnNuevo;
    private JButton btnModificar, btnGuardar, btnCancelar, btnBorrar, btnBuscar;
    private JTable tblTabla;
    private JScrollPane scrTabla, scrNota;

    private String ivas [] = {"16%", "8%", "0%"};
    private int productoActual = 0;
    private boolean esNuevo = false;

    private Datos misDatos;
    private DefaultTableModel miTabla;

    public void setDatos(Datos datos){
        misDatos = datos;
    }

    public frmProductos(){
        setClosable(true);  //permisos para cerrar
        setIconifiable(true);  //permiso para minimizar
        setResizable(false);  //permiso para cambiar el temaño de la ventana
        setTitle("Productos");  //nombre de la venta
        setLayout(null);  //la salida se va a organizar con otro procedimiento
        setSize(600,490);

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

        lblIdProducto = new JLabel("ID Producto: *");
        txtIdProducto = new JTextField(13);

        lblDescripcion = new JLabel("Descripción: *");
        txtDescripcion = new JTextField(50);

        lblPrecio = new JLabel("Precio: *");
        txtPrecio = new JTextField(10);

        lblMedida = new JLabel("Medida: ");
        txtMedida = new JTextField(10);

        lblIVA = new JLabel("IVA: *");
        cbIVA = new JComboBox(ivas);

        lblNota = new JLabel("Nota: ");
        txtNota = new JTextArea();
        txtNota.setColumns(50);
        txtNota.setRows(5);



        lblMensaje = new JLabel("Campos Obligatorios: *");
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
        scrNota = new JScrollPane();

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
        scrNota.setViewportView(txtNota);

        add(lblIdProducto);
        add(txtIdProducto);

        add(lblDescripcion);
        add(txtDescripcion);

        add(lblPrecio);
        add(txtPrecio);

        add(lblIVA);
        add(cbIVA);

        add(lblNota);

        add(lblMedida);
        add(txtMedida);

        add(scrNota);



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

        lblIdProducto.reshape(20,20,110,20);
        txtIdProducto.reshape(130,20,100,20);

        lblDescripcion.reshape(20,45,110,20);
        txtDescripcion.reshape(130, 45, 260, 20);
        lblMedida.reshape(400, 45, 70, 20);
        txtMedida.reshape(475, 45, 100, 20);

        lblPrecio.reshape(20,70,110,20);
        txtPrecio.reshape(130,70,100,20);
        lblIVA.reshape(300,70,120,20);
        cbIVA.reshape(400,70,100,20);

        lblNota.reshape(20,95,110,20);
        scrNota.reshape(130,95,370,80);

        lblMensaje.reshape(20,160,400,20);

        btnPrimero.reshape(20,185,45,45);
        btnAnterior.reshape(70,185,45,45);
        btnSiguiente.reshape(120,185,45,45);
        btnUltimo.reshape(170,185,45,45);
        btnNuevo.reshape(220,185,45,45);
        btnModificar.reshape(270,185,45,45);
        btnGuardar.reshape(320,185,45,45);
        btnCancelar.reshape(370,185,45,45);
        btnBorrar.reshape(420,185,45,45);
        btnBuscar.reshape(470,185,45,45);

        scrTabla.reshape(20,235,500,200);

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

        txtIdProducto.setEnabled(false);
        txtDescripcion.setEnabled(false);
        txtMedida.setEnabled(false);
        txtPrecio.setEnabled(false);
        cbIVA.setEnabled(false);
        txtNota.setEnabled(false);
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


        txtIdProducto.setEnabled(true);
        txtDescripcion.setEnabled(true);
        txtMedida.setEnabled(true);
        txtPrecio.setEnabled(true);
        cbIVA.setEnabled(true);
        txtNota.setEnabled(true);
    }

    private void formInternalFrameOpened(InternalFrameEvent e){
        cargarTabla();
        mostrarRegistro();
        deshabilitarCampos();
    }

    private void cargarTabla(){
        String titulos [] = {"ID Producto", "Descripcion", "Precio", "IVA", "Meida"};
        String registro[] = new String[5];
        miTabla = new DefaultTableModel(null, titulos);
        for(int i = 0; i < misDatos.getNumeroProductos(); i++){
            registro[0] = misDatos.getProductos()[i].getIdProducto();
            registro[1] = misDatos.getProductos()[i].getDescripcion();
            registro[2] = "" + misDatos.getProductos()[i].getPrecio();
            registro[3] = iva(misDatos.getProductos()[i].getIva());
            registro[4] = misDatos.getProductos()[i].getMedida();
            miTabla.addRow(registro);
        }
        tblTabla.setModel(miTabla);
    }


    private String iva(int id){
        switch (id){
            case 0:
                return "16%";
            case 1:
                return "8%";
            case 2:
                return "0%";
            default:
                return "Desconocido";

        }
    }

    private void mostrarRegistro(){
        if(misDatos.getNumeroProductos() == 0) return;

        txtIdProducto.setText(misDatos.getProductos()[productoActual].getIdProducto());
        txtDescripcion.setText(misDatos.getProductos()[productoActual].getDescripcion());
        txtMedida.setText(misDatos.getProductos()[productoActual].getMedida());
        txtMedida.setText(misDatos.getProductos()[productoActual].getMedida());
        txtPrecio.setText("" + misDatos.getProductos()[productoActual].getPrecio());
        cbIVA.setSelectedIndex(misDatos.getProductos()[productoActual].getIva());
        txtNota.setText(misDatos.getProductos()[productoActual].getNota());
    }

    private void btnPrimeroActionPerformed(ActionEvent e){
        productoActual = 0;
        mostrarRegistro();
    }
    private void btnAnteriorActionPerformed(ActionEvent e){
        if(productoActual == 0) return;
        productoActual--;
        mostrarRegistro();
    }
    private void btnSiguienteActionPerformed(ActionEvent e){
        if(productoActual == misDatos.getNumeroProductos() - 1) return;
        productoActual++;
        mostrarRegistro();
    }
    private void btnUltimoActionPerformed(ActionEvent e){
        productoActual = misDatos.getNumeroProductos() - 1;
        mostrarRegistro();
    }
    private void btnNuevoActionPerformed(ActionEvent e){

        habilitarCampos();
        txtIdProducto.setText("");
        txtDescripcion.setText("");
        txtMedida.setText("");
        txtPrecio.setText("");
        cbIVA.setSelectedIndex(-1);
        txtNota.setText("");

        txtIdProducto.setEnabled(true);
        txtIdProducto.requestFocusInWindow();

        esNuevo = true;

    }
    private void btnModificarActionPerformed(ActionEvent e){
        habilitarCampos();
        cbIVA.requestFocusInWindow();
        esNuevo = false;
    }
    private void btnGuardarActionPerformed(ActionEvent e){
        if(txtIdProducto.getText().equals("")){
            JOptionPane.showMessageDialog(this,
                    "Debe de ingresar un ID de producto");
            txtIdProducto.requestFocusInWindow();
            return;
        }

        if(txtDescripcion.getText().equals("")){
            JOptionPane.showMessageDialog(this,
                    "Debe de ingresar una descripcion para producto");
            txtDescripcion.requestFocusInWindow();
            return;
        }

        if(txtMedida.getText().trim().equals("")){
            JOptionPane.showMessageDialog(this,
                    "Debe ingresar una medida para el producto");
            txtMedida.requestFocusInWindow();
            return;
        }



        if(txtPrecio.getText().equals("")){
            JOptionPane.showMessageDialog(this,
                    "Debe de ingresar un precio para producto");
            txtPrecio.requestFocusInWindow();
            return;
        }

        if(cbIVA.getSelectedIndex() == -1){
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un IVA para el producto");
            cbIVA.requestFocusInWindow();
            return;
        }


        int pos = misDatos.posicionProducto(txtIdProducto.getText());
        if(esNuevo && pos != -1){
            JOptionPane.showMessageDialog(this,
                    "El Producto ya existe");
            txtIdProducto.requestFocusInWindow();
            return;
        }

        Producto miProducto = new Producto(txtIdProducto.getText(), txtDescripcion.getText(),
                Double.parseDouble(txtPrecio.getText()), cbIVA.getSelectedIndex(), txtNota.getText(), txtMedida.getText());

        String mensaje = "";

        if(esNuevo){
            mensaje = misDatos.nuevoProducto(miProducto);
        } else {
            mensaje = misDatos.modificarProducto(miProducto, pos);
        }

        JOptionPane.showMessageDialog(this, mensaje);
        cargarTabla();
        deshabilitarCampos();
    }
    private void btnCancelarActionPerformed(ActionEvent e){
        productoActual = 0;
        mostrarRegistro();
        deshabilitarCampos();
    }
    private void btnBorrarActionPerformed(ActionEvent e){
        int rta = JOptionPane.showConfirmDialog(this, "Borrar producto?");
        if(rta != 0) return;

        String mensaje = misDatos.eliminarProducto(productoActual);

        JOptionPane.showMessageDialog(this, mensaje);

        productoActual = 0;
        cargarTabla();
        mostrarRegistro();

    }
    private void btnBuscarActionPerformed(ActionEvent e){
        String idProducto = JOptionPane.showInputDialog(this, "Ingrese el ID del producto que desea buscar");
        if(idProducto.equals("")) return;

        int pos = misDatos.posicionProducto(idProducto);
        if(pos == - 1){
            JOptionPane.showMessageDialog(this, "Producto no existe");
            return;
        }

        productoActual = pos;
        mostrarRegistro();
    }
}
