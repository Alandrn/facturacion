package formularios;

import clases.Datos;
import clases.Usuario;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frmLogin extends JFrame {
    private JLabel lblUsuarios, lblClave;
    private JPasswordField tfClave;
    private JTextField tfUsuario;
    private JButton btnAceptar, btnCancelar;

    private Datos misDatos;


    public void setDatos(Datos datos){
        misDatos = datos;
    }



    public frmLogin(){
        setTitle("Ingresa al sistema");
        setResizable(false);
        setSize(390,200);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Icon icoAceptar = new ImageIcon(getClass().getResource("/assets/aceptar.png"));
        Icon icoRechazar = new ImageIcon(getClass().getResource("/assets/rechazar.png"));

        lblUsuarios = new JLabel("Usuario");
        tfUsuario = new JTextField(10);
        lblClave = new JLabel("Contraseña");
        tfClave = new JPasswordField(10);
        btnAceptar = new JButton("Aceptar", icoAceptar);
        btnCancelar = new JButton("Cancelar", icoRechazar);

        add(lblUsuarios);
        add(tfUsuario);
        add(lblClave);
        add(tfClave);
        add(btnAceptar);
        add(btnCancelar);

        lblUsuarios.setBounds(20, 20, 100, 20);
        tfUsuario.setBounds(120, 20, 150, 20);
        lblClave.setBounds(20, 50, 100, 20);
        tfClave.setBounds(120, 50, 150, 20);
        btnAceptar.setBounds(20, 90, 150, 55);
        btnCancelar.setBounds(190, 90, 150, 55);

        btnAceptar.setHorizontalTextPosition(SwingConstants.CENTER);
        btnAceptar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnAceptar.setToolTipText("Ingresa al sistema");

        btnCancelar.setHorizontalTextPosition(SwingConstants.CENTER);
        btnCancelar.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnCancelar.setToolTipText("Cancelar y cerrar");

        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                btnAceptarActionPerformed();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    private void btnAceptarActionPerformed(){

        if(!misDatos.validarUsuario(tfUsuario.getText(), new String(tfClave.getPassword()))) {
            JOptionPane.showMessageDialog(null, "Usuario o contraseña no válidos");
            tfUsuario.setText("");
            tfClave.setText("");
            tfUsuario.requestFocusInWindow();
            return;
        }

        frmPrincipal miPrincipal = new frmPrincipal();
        setVisible(false);

        int pos = misDatos.posicionUsuario(tfUsuario.getText());

        miPrincipal.setUsuario(misDatos.getUsuarios()[pos]);

        miPrincipal.setDatos(misDatos);
        miPrincipal.setExtendedState(JFrame.MAXIMIZED_BOTH);
        miPrincipal.setVisible(true);

    }
}
