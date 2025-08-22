package formularios;

import clases.Datos;
import clases.Usuario;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frmCambioClave extends JDialog {
    private JLabel lblClaveActual, lblNuevaClave, lblConfirmacion;
    private JPasswordField pfClaveActual, pfNuevaClave, pfConfirmacion;
    private JButton btnAceptar, btnCancelar;

    private JFrame frmPrincipal;

    private Datos misDatos;
    private Usuario miUsuario;

    public void setDatos(Datos datos) {
        misDatos = datos;
    }

    public void setUsuario(Usuario usuario) {
        miUsuario = usuario;
    }

    public frmCambioClave(JFrame parent, boolean modal) {
        super(parent, modal);
        setTitle("Cambio de contraseña");
        setResizable(false);
        setSize(400, 250);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Icon icoAceptar = new ImageIcon(getClass().getResource("/assets/aceptar.png"));
        Icon icoRechazar = new ImageIcon(getClass().getResource("/assets/rechazar.png"));

        lblClaveActual = new JLabel("Clave actual:");
        lblNuevaClave = new JLabel("Nueva clave:");
        lblConfirmacion = new JLabel("Confirmar nueva clave:");

        pfClaveActual = new JPasswordField(15);
        pfNuevaClave = new JPasswordField(15);
        pfConfirmacion = new JPasswordField(15);

        btnAceptar = new JButton("Aceptar", icoAceptar);
        btnCancelar = new JButton("Cancelar", icoRechazar);

        add(lblClaveActual);
        add(pfClaveActual);
        add(lblNuevaClave);
        add(pfNuevaClave);
        add(lblConfirmacion);
        add(pfConfirmacion);
        add(btnAceptar);
        add(btnCancelar);

        lblClaveActual.setBounds(20, 20, 150, 20);
        pfClaveActual.setBounds(200, 20, 160, 20);
        lblNuevaClave.setBounds(20, 60, 150, 20);
        pfNuevaClave.setBounds(200, 60, 160, 20);
        lblConfirmacion.setBounds(20, 100, 180, 20);
        pfConfirmacion.setBounds(200, 100, 160, 20);

        btnAceptar.setBounds(20, 150, 150, 55);
        btnCancelar.setBounds(200, 150, 150, 55);

        btnAceptar.setHorizontalTextPosition(SwingConstants.CENTER);
        btnAceptar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnAceptar.setToolTipText("Cambiar clave");

        btnCancelar.setHorizontalTextPosition(SwingConstants.CENTER);
        btnCancelar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnCancelar.setToolTipText("Cancelar");

        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                btnAceptarActionPerformed();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void btnAceptarActionPerformed(){
        String claveActual = new String(pfClaveActual.getPassword());
        String claveNueva = new String(pfNuevaClave.getPassword());
        String claveConfirmacion = new String(pfConfirmacion.getPassword());

        // Validamos que la clave actual coincida con la del usuario (guardada en miUsuario)
        if (!miUsuario.getClave().equals(claveActual)) {
            JOptionPane.showMessageDialog(this, "La clave actual es incorrecta.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validamos que la nueva clave y confirmación sean iguales
        if (!claveNueva.equals(claveConfirmacion)) {
            JOptionPane.showMessageDialog(this, "La nueva clave y su confirmación no coinciden.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Actualizamos la clave en el objeto Usuario y en Datos
        miUsuario.setClave(claveNueva);

        // Buscamos la posición del usuario en Datos
        int pos = misDatos.posicionUsuario(miUsuario.getIdUsuario());
        if (pos == -1) {
            JOptionPane.showMessageDialog(this, "No se encontró el usuario para actualizar la clave.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Actualizamos el usuario en misDatos
        String resultado = misDatos.modificarUsuario(miUsuario, pos);

        // Guardamos cambios en archivo
        misDatos.grabarUsuarios();

        JOptionPane.showMessageDialog(this, resultado, "Cambio de clave", JOptionPane.INFORMATION_MESSAGE);

        // Cerrar ventana después del cambio
        this.dispose();

        if (frmPrincipal != null) {
            frmPrincipal.setVisible(false);
            frmPrincipal.dispose();
        }


        frmLogin login = new frmLogin();
        login.setDatos(misDatos);
        login.setLocationRelativeTo(null);
        login.setVisible(true);


    }

    public void setFrmPrincipal(JFrame principal) {
        this.frmPrincipal = principal;
    }
}
