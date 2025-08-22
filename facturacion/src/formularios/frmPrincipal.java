package formularios;

import clases.Datos;
import clases.DesktopConFondo;
import clases.Usuario;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class frmPrincipal extends JFrame {

    private JMenuBar mnbFacturacion;
    private JMenu mnuArchivo, mnuMovimientos, mnuAyuda;
    private JMenuItem mnuArchivoClientes, mnuArchivoProductos, mnuArchivoUsuarios, mnuArchivoProveedores;
    private JMenuItem mnuArchivoCambioClave, mnuArchivoCambioUsuario, mnuArchivoSalir;
    private JMenuItem mnuMoviminetosNuevaFactura, mnuMoviminetosReportesfacturas;
    private JMenuItem mnuAyudaAcercaDe, mnuAyudaAyuda;

    private JDesktopPane dpnEscritorio;

    private Datos misDatos;
    private Usuario miUsuario;

    public void setDatos(Datos datos){
        misDatos = datos;
    }

    public void setUsuario(Usuario usuario){
        miUsuario = usuario;
    }

    public frmPrincipal() {
        setTitle("Ingresa al sistema");
        setResizable(false);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Icon icoAceptar = new ImageIcon(getClass().getResource("/assets/aceptar.png"));
        Icon icoAcerca = new ImageIcon(getClass().getResource("/assets/acerca.png"));
        Icon icoAcercaDe = new ImageIcon(getClass().getResource("/assets/acercaDe.png"));
        Icon icoArchivo = new ImageIcon(getClass().getResource("/assets/archivo.png"));
        Icon icoAyuda = new ImageIcon(getClass().getResource("/assets/Ayuda.png"));
        Icon icoCambioClave = new ImageIcon(getClass().getResource("/assets/cambioClave.png"));
        Icon icoCambioUsuario = new ImageIcon(getClass().getResource("/assets/cambioUsuario.png"));
        Icon icoClientes = new ImageIcon(getClass().getResource("/assets/clientes.png"));
        Icon icoMoviminetos = new ImageIcon(getClass().getResource("/assets/movimientos.png"));
        Icon icoNuevaFactura = new ImageIcon(getClass().getResource("/assets/nuevaFactura.png"));
        Icon icoProdutos = new ImageIcon(getClass().getResource("/assets/productos.png"));
        Icon icoProveedores = new ImageIcon(getClass().getResource("/assets/proveedores.png"));
        Icon icoReorteFacturas = new ImageIcon(getClass().getResource("/assets/reporteFacturas.png"));
        Icon icoSalir = new ImageIcon(getClass().getResource("/assets/salir.png"));
        Icon icoUsuarios = new ImageIcon(getClass().getResource("/assets/usuarios.png"));








        mnbFacturacion = new JMenuBar();


        mnuArchivo = new JMenu("Archivo");
        mnuMovimientos = new JMenu("Movimientos");
        mnuAyuda = new JMenu("Ayuda");


        mnuArchivoClientes = new JMenuItem("Clientes");
        mnuArchivoProductos = new JMenuItem("Productos");
        mnuArchivoProveedores = new JMenuItem("Proveedores");
        mnuArchivoUsuarios = new JMenuItem("Usuarios");
        mnuArchivoCambioClave = new JMenuItem("Cambio Clave");
        mnuArchivoCambioUsuario = new JMenuItem("Cambio Usuario");
        mnuArchivoSalir = new JMenuItem("Salir");


        mnuArchivo.add(mnuArchivoClientes);
        mnuArchivo.add(mnuArchivoProductos);
        mnuArchivo.add(mnuArchivoProveedores);
        mnuArchivo.add(mnuArchivoUsuarios);
        mnuArchivo.addSeparator();
        mnuArchivo.add(mnuArchivoCambioClave);
        mnuArchivo.add(mnuArchivoCambioUsuario);
        mnuArchivo.addSeparator();
        mnuArchivo.add(mnuArchivoSalir);


        mnuMoviminetosNuevaFactura = new JMenuItem("Nueva Factura");
        mnuMoviminetosReportesfacturas = new JMenuItem("Reportes Facturas");


        mnuMovimientos.add(mnuMoviminetosNuevaFactura);
        mnuMovimientos.add(mnuMoviminetosReportesfacturas);


        mnuAyudaAcercaDe = new JMenuItem("Acerca De");
        mnuAyudaAyuda = new JMenuItem("Ayuda");

        dpnEscritorio = new DesktopConFondo();

        ((DesktopConFondo) dpnEscritorio).setImagen("/assets/fondo.jpg");


        mnuAyuda.add(mnuAyudaAcercaDe);
        mnuAyuda.add(mnuAyudaAyuda);


        mnbFacturacion.add(mnuArchivo);
        mnbFacturacion.add(mnuMovimientos);
        mnbFacturacion.add(mnuAyuda);


        setJMenuBar(mnbFacturacion);
        setContentPane(dpnEscritorio);

        mnuArchivo.setIcon(icoArchivo);
        mnuMovimientos.setIcon(icoMoviminetos);
        mnuAyuda.setIcon(icoAcerca);


        mnuArchivoClientes.setIcon(icoClientes);
        mnuArchivoProductos.setIcon(icoProdutos);
        mnuArchivoProveedores.setIcon(icoProveedores);
        mnuArchivoUsuarios.setIcon(icoUsuarios);
        mnuArchivoCambioClave.setIcon(icoCambioClave);
        mnuArchivoCambioUsuario.setIcon(icoCambioUsuario);
        mnuArchivoSalir.setIcon(icoSalir);


        mnuMoviminetosNuevaFactura.setIcon(icoNuevaFactura);
        mnuMoviminetosReportesfacturas.setIcon(icoReorteFacturas);


        mnuAyudaAcercaDe.setIcon(icoAcercaDe);
        mnuAyudaAyuda.setIcon(icoAyuda);

        addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {
                asignarPermisos();
            }

            @Override
            public void windowClosing(WindowEvent e) {

            }

            @Override
            public void windowClosed(WindowEvent e) {

            }

            @Override
            public void windowIconified(WindowEvent e) {

            }

            @Override
            public void windowDeiconified(WindowEvent e) {

            }

            @Override
            public void windowActivated(WindowEvent e) {

            }

            @Override
            public void windowDeactivated(WindowEvent e) {

            }
        });

        mnuArchivoClientes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuArchivoClientesActionPerformed(e);
            }
        }); //

        mnuArchivoProductos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuArchivoProductosActionPerformed(e);
            }
        }); //

        mnuArchivoProveedores.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuArchivoProveedoresActionPerformed(e);
            }
        }); //

        mnuArchivoUsuarios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuArchivoUsuariosActionPerformed(e);
            }
        }); //

        mnuArchivoCambioClave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuArchivoCambioClaveActionPerformed(e);
            }
        }); //

        mnuArchivoCambioUsuario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuArchivoCambioUsuarioActionPerformed(e);
            }
        }); //

        mnuArchivoSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuArchivoSalirActionPerformed(e);
            }
        }); //

        mnuMoviminetosNuevaFactura.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuMoviminetosNuevaFacturaActionPerformed(e);
            }
        }); //

        mnuMoviminetosReportesfacturas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuMoviminetosReportesfacturasActionPerformed(e);
            }
        }); //

        mnuAyudaAcercaDe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuAyudaAcercaDeActionPerformed(e);
            }
        }); //

        mnuAyudaAyuda.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mnuAyudaAyudaActionPerformed(e);
            }
        }); //


    }

    private void mnuArchivoClientesActionPerformed(ActionEvent e){
        frmClientes misClientes = new frmClientes();
        dpnEscritorio.add(misClientes);
        misClientes.setDatos(misDatos);
        misClientes.show();
    }

    private void mnuArchivoProductosActionPerformed(ActionEvent e){
        frmProductos misProductos = new frmProductos();
        dpnEscritorio.add(misProductos);
        misProductos.setDatos(misDatos);
        misProductos.show();
    }

    private void mnuArchivoUsuariosActionPerformed(ActionEvent e){
        frmUsuarios misUsuarios = new frmUsuarios();
        dpnEscritorio.add(misUsuarios);
        misUsuarios.setDatos(misDatos);
        misUsuarios.show();
    }

    private void mnuArchivoProveedoresActionPerformed(ActionEvent e){
        frmProveedores misProveedores = new frmProveedores();
        dpnEscritorio.add(misProveedores);
        misProveedores.setDatos(misDatos);
        misProveedores.show();
    }

    private void mnuArchivoCambioClaveActionPerformed(ActionEvent e){
        frmCambioClave miCambio = new frmCambioClave(this, true);
        miCambio.setDatos(misDatos);
        miCambio.setUsuario(miUsuario);
        miCambio.setFrmPrincipal(this);
        miCambio.setLocationRelativeTo(this);
        miCambio.setVisible(true);
    }

    private void mnuArchivoCambioUsuarioActionPerformed(ActionEvent e){
        this.setVisible(false);
        frmLogin miLogin = new frmLogin();
        miLogin.setDatos(misDatos);
        miLogin.setLocationRelativeTo(null);
        miLogin.setVisible(true);
    }

    private void mnuArchivoSalirActionPerformed(ActionEvent e){
        misDatos.grabarTodo();
        System.exit(0);

    }

    private void mnuMoviminetosNuevaFacturaActionPerformed(ActionEvent e){
        frmNuevaFactura nuevaFactura = new frmNuevaFactura();
        dpnEscritorio.add(nuevaFactura);
        nuevaFactura.setVisible(true);
    }

    private void mnuMoviminetosReportesfacturasActionPerformed(ActionEvent e){

    }

    private void mnuAyudaAcercaDeActionPerformed(ActionEvent e){

    }

    private void mnuAyudaAyudaActionPerformed(ActionEvent e){

    }

    private void asignarPermisos(){
        if(miUsuario.getPerfil() == 1){
            mnuArchivoClientes.setEnabled(false);
            mnuArchivoUsuarios.setEnabled(false);
            mnuArchivoProductos.setEnabled(false);
            mnuArchivoProveedores.setEnabled(false);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            frmPrincipal ventana = new frmPrincipal();
            ventana.setVisible(true);
        });
    }
}
