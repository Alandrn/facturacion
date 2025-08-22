package formularios;

import clases.Cliente;
import clases.Datos;
import clases.DetalleFactura;
import clases.Factura;
import clases.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.time.LocalDate;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;


public class frmNuevaFactura extends JInternalFrame {

    private JLabel lblFecha, lblCliente, lblProducto, lblCantidad, lblTotales;
    private JTextField txtFecha, txtCantidad, txtTotalCantidad, txtTotalProductos;
    private JComboBox<Cliente> cmbCliente;
    JComboBox<Producto> cmbProducto;
    private JButton btnBuscarCliente, btnBuscarProducto;
    private JButton btnAgregarATabla, btnQuitarDeTabla;
    private JButton btnCancelarFactura, btnGuardarFactura;
    private JTable tblDetalles;
    private DefaultTableModel modeloDetalles;
    private JScrollPane scrTabla;
    private Factura facturaActual;

    private Datos misDatos;

    public frmNuevaFactura() {
        setClosable(true);
        setIconifiable(true);
        setResizable(false);
        setTitle("Nueva Factura");
        setLayout(null);
        setSize(720, 520);

        misDatos = new Datos();

        Icon icoCliente = new ImageIcon(getClass().getResource("/botones/buscarCliente.png"));
        Icon icoProducto = new ImageIcon(getClass().getResource("/botones/buscarProducto.png"));
        Icon icoAgregar = new ImageIcon(getClass().getResource("/botones/agregarProducto.png"));
        Icon icoQuitar = new ImageIcon(getClass().getResource("/botones/eliminarProducto.png"));
        Icon icoCancelar = new ImageIcon(getClass().getResource("/botones/btnCancelarFactura.png"));
        Icon icoGuardar = new ImageIcon(getClass().getResource("/botones/btnNuevo.png"));



        lblFecha = new JLabel("Fecha:");
        txtFecha = new JTextField();
        txtFecha.setEnabled(false);

        lblCliente = new JLabel("Cliente:");
        cmbCliente = new JComboBox<>();
        btnBuscarCliente = new JButton(icoCliente);

        lblProducto = new JLabel("Producto:");
        cmbProducto = new JComboBox<>();
        btnBuscarProducto = new JButton(icoProducto);

        lblCantidad = new JLabel("Cantidad:");
        txtCantidad = new JTextField("1", 5);
        txtCantidad.setHorizontalAlignment(JTextField.CENTER);

        btnAgregarATabla = new JButton(icoAgregar);
        btnQuitarDeTabla = new JButton(icoQuitar);

        btnCancelarFactura = new JButton(icoCancelar);
        btnGuardarFactura = new JButton(icoGuardar);

        modeloDetalles = new DefaultTableModel();
        tblDetalles = new JTable(modeloDetalles);
        scrTabla = new JScrollPane(tblDetalles);

        lblTotales = new JLabel("Totales:");
        txtTotalCantidad = new JTextField("0");
        txtTotalCantidad.setEnabled(false);
        txtTotalProductos = new JTextField("0");
        txtTotalProductos.setEnabled(false);


        String[] columnas = {"ID Producto", "Descripción", "Precio", "Cantidad", "Valor"};
        modeloDetalles.setColumnIdentifiers(columnas);

        btnBuscarCliente.setToolTipText("Ingrese el nombre del cliente a buscar");
        btnBuscarProducto.setToolTipText("Ingrese el nombre del producto a buscar");
        btnAgregarATabla.setToolTipText("Agregar producto");
        btnQuitarDeTabla.setToolTipText("Eliminar producto");
        btnCancelarFactura.setToolTipText("Cancelar factura");
        btnGuardarFactura.setToolTipText("Guardar factura");



        lblFecha.setBounds(20, 20, 80, 25);
        txtFecha.setBounds(110, 20, 150, 25);


        lblCliente.setBounds(20, 60, 80, 25);
        cmbCliente.setBounds(110, 60, 250, 25);
        btnBuscarCliente.setBounds(370, 50, 45, 45);


        lblProducto.setBounds(20, 110, 80, 25);
        cmbProducto.setBounds(110, 110, 250, 25);
        btnBuscarProducto.setBounds(370, 100, 45, 45);


        lblCantidad.setBounds(20, 160, 80, 25);
        txtCantidad.setBounds(110, 160, 50, 25);
        btnAgregarATabla.setBounds(170, 150, 45, 45);
        btnQuitarDeTabla.setBounds(225, 150, 45, 45);


        scrTabla.setBounds(20, 210, 660, 220);

        lblTotales.setBounds(20, 440, 80, 25);
        txtTotalCantidad.setBounds(110, 445, 80, 25);
        txtTotalProductos.setBounds(210, 445, 80, 25);


        btnCancelarFactura.setBounds(460, 435, 45, 45);
        btnGuardarFactura.setBounds(560, 435, 45, 45);

        add(lblFecha);
        add(txtFecha);
        add(lblCliente);
        add(cmbCliente);
        add(btnBuscarCliente);
        add(lblProducto);
        add(cmbProducto);
        add(btnBuscarProducto);
        add(lblCantidad);
        add(txtCantidad);
        add(btnAgregarATabla);
        add(btnQuitarDeTabla);
        add(scrTabla);
        add(lblTotales);
        add(txtTotalCantidad);
        add(txtTotalProductos);
        add(btnCancelarFactura);
        add(btnGuardarFactura);

        nuevaFactura();
        cargarClientes();
        cargarProductos();

        btnBuscarCliente.addActionListener(this::btnBuscarClienteActionPerformed);
        btnBuscarProducto.addActionListener(this::btnBuscarProductoActionPerformed);
        btnAgregarATabla.addActionListener(this::btnAgregarATablaActionPerformed);
        btnQuitarDeTabla.addActionListener(this::btnQuitarDeTablaActionPerformed);
        btnCancelarFactura.addActionListener(this::btnCancelarFacturaActionPerformed);
        btnGuardarFactura.addActionListener(this::btnGuardarFacturaActionPerformed);
    }

    private void btnGuardarFacturaActionPerformed(ActionEvent evt) {
        // Asignar el cliente seleccionado al objeto facturaActual
        facturaActual.setCliente((Cliente) cmbCliente.getSelectedItem());

        if (facturaActual.getCliente() == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un cliente.");
            return;
        }

        if (facturaActual.getConDetalles() == 0) {
            JOptionPane.showMessageDialog(this, "Debe agregar al menos un producto.");
            return;
        }

        try {
            // Carpeta donde se guardarán las facturas
            File carpeta = new File("facturas");
            if (!carpeta.exists()) {
                carpeta.mkdir();
            }

            // Ruta del archivo (ID como nombre)
            File archivoFactura = new File(carpeta, facturaActual.getIdFactura() + ".txt");
            PrintWriter writer = new PrintWriter(new FileWriter(archivoFactura));

            // Encabezado
            writer.println("ID Factura: " + facturaActual.getIdFactura());
            writer.println("Fecha: " + facturaActual.getFecha());
            writer.println("Cliente: " + facturaActual.getCliente().getNombreParaCombo());
            writer.println("-------------------------------------------");

            // Detalles
            for (int i = 0; i < facturaActual.getConDetalles(); i++) {
                DetalleFactura d = facturaActual.getDetalle(i);
                writer.println(
                        d.getProducto().getIdProducto() + " | " +
                                d.getProducto().getDescripcion() + " | " +
                                d.getCantidad() + " | " +
                                d.getPrecio() + " | " +
                                d.getValor()
                );
            }

            writer.println("-------------------------------------------");
            writer.println("Total Cantidad: " + txtTotalCantidad.getText());
            writer.println("Total Productos: " + txtTotalProductos.getText());

            writer.close();

            JOptionPane.showMessageDialog(this, "Factura guardada en " + archivoFactura.getAbsolutePath());
            nuevaFactura();
            cmbCliente.setSelectedIndex(0);
            cmbProducto.setSelectedIndex(0);
            txtCantidad.setText("1");
            txtTotalProductos.setText("");
            txtTotalCantidad.setText("");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar la factura: " + e.getMessage());
        }
    }



    private void btnCancelarFacturaActionPerformed(ActionEvent evt) {
        int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que desea cancelar esta factura?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            nuevaFactura();
            cmbCliente.setSelectedIndex(0);
            cmbProducto.setSelectedIndex(0);
            txtCantidad.setText("1");
            txtTotalProductos.setText("");
            txtTotalCantidad.setText("");
        }
    }

    private void btnBuscarClienteActionPerformed(java.awt.event.ActionEvent evt) {
        String nombreBuscado = JOptionPane.showInputDialog(this, "Ingrese el nombre del cliente:");
        if (nombreBuscado == null || nombreBuscado.trim().isEmpty()) {
            return;
        }

        boolean encontrado = false;
        for (int i = 0; i < cmbCliente.getItemCount(); i++) {
            Cliente cliente = (Cliente) cmbCliente.getItemAt(i);
            if (cliente.getNombreParaCombo().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                cmbCliente.setSelectedIndex(i);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(this, "No se encontró un cliente con ese nombre.");
        }
    }

    private void btnBuscarProductoActionPerformed(java.awt.event.ActionEvent evt) {
        String nombreBuscado = JOptionPane.showInputDialog(this, "Ingrese el nombre del producto:");
        if (nombreBuscado == null || nombreBuscado.trim().isEmpty()) {
            return; // Cancelado o vacío
        }

        boolean encontrado = false;
        for (int i = 0; i < cmbProducto.getItemCount(); i++) {
            Producto producto = (Producto) cmbProducto.getItemAt(i);
            if (producto.getDescripcion().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                cmbProducto.setSelectedIndex(i);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(this, "No se encontró un producto con ese nombre.");
        }
    }

    private void btnAgregarATablaActionPerformed(ActionEvent evt) {
        Producto producto = (Producto) cmbProducto.getSelectedItem();

        if (producto == null) {
            JOptionPane.showMessageDialog(this, "Producto no encontrado.");
            return;
        }
        int cantidad;
        try {
            cantidad = Integer.parseInt(txtCantidad.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Cantidad inválida.");
            return;
        }
        DetalleFactura detalle = new DetalleFactura(producto, cantidad);
        facturaActual.agregarDetalle(detalle);
        actualizarTabla();
    }

    private void btnQuitarDeTablaActionPerformed(ActionEvent evt) {
        int filaSeleccionada = tblDetalles.getSelectedRow();
        if (filaSeleccionada >= 0) {

            facturaActual.eliminarDetalle(filaSeleccionada);
            actualizarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un producto para eliminar.");
        }
    }



    private void actualizarTabla() {
        String[] columnas = {"ID", "Nombre", "Precio", "Cantidad", "Subtotal"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        int totalCantidad = 0;
        double totalProductos = 0;

        for (int i = 0; i < facturaActual.getConDetalles(); i++) {
            DetalleFactura d = facturaActual.getDetalle(i);
            Object[] fila = {
                    d.getProducto().getIdProducto(),
                    d.getProducto().getDescripcion(),
                    d.getPrecio(),
                    d.getCantidad(),
                    d.getValor()
            };
            totalCantidad += d.getCantidad();
            totalProductos += d.getValor();
            modelo.addRow(fila);
        }

        tblDetalles.setModel(modelo);
        txtTotalCantidad.setText(String.valueOf(totalCantidad));
        txtTotalProductos.setText(String.valueOf(totalProductos));
    }

    private void btnAumentarCantidadActionPerformed(ActionEvent evt) {
        int actual = Integer.parseInt(txtCantidad.getText());
        txtCantidad.setText(String.valueOf(actual + 1));
    }

    private void btnDisminuirCantidadActionPerformed(ActionEvent evt) {
        int actual = Integer.parseInt(txtCantidad.getText());
        if (actual > 1) {
            txtCantidad.setText(String.valueOf(actual - 1));
        }
    }

    private void nuevaFactura() {
        facturaActual = new Factura();
        facturaActual.setIdFactura("FAC" + System.currentTimeMillis());
        facturaActual.setFecha(LocalDate.now().toString());

        txtFecha.setText(facturaActual.getFecha());
        txtFecha.setEditable(false);

        // Limpiar tabla y totales
        tblDetalles.setModel(new DefaultTableModel());
        txtTotalCantidad.setText("0");
        txtTotalProductos.setText("0");
    }

    private void cargarClientes() {
        cmbCliente.removeAllItems();
        for (int i = 0; i < misDatos.getNumeroClientes(); i++) {
            Cliente c = misDatos.getCliente(i);
            cmbCliente.addItem(c); // O .getNombre() si tienes nombre y quieres mostrarlo
        }

        cmbCliente.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Cliente cliente) {
                    setText(cliente.getNombreParaCombo());
                }
                return this;
            }
        });

    }

    private void cargarProductos() {
        cmbProducto.removeAllItems();
        for (int i = 0; i < misDatos.getNumeroProductos(); i++) {
            Producto p = misDatos.getProducto(i);
            cmbProducto.addItem(p); // O .getDescripcion() para mostrar el nombre
        }

        cmbProducto.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Producto producto) {
                    setText(producto.getDescripcion());
                }
                return this;
            }
        });

    }

}
