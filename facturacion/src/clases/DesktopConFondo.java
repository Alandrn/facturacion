package clases;

import javax.swing.*;
import java.awt.*;

public class DesktopConFondo extends JDesktopPane {
    private Image imagen;
    public DesktopConFondo(){

    }
    public DesktopConFondo(String nombreImagen){
        if(nombreImagen !=null){
            imagen = new ImageIcon(getClass().getResource(nombreImagen)).getImage();
        }
    }

    public DesktopConFondo(Image ImagenInicial){
        if(ImagenInicial !=null){
            imagen = ImagenInicial;
        }
    }

    public void setImagen(String nombreImage){
        if(nombreImage != null){
            imagen = new ImageIcon(getClass().getResource(nombreImage)).getImage();
        }else{
            imagen = null;
        }
        repaint();
    }

    @Override
    public void paintComponent(Graphics g){
    super.paintComponent(g);
        if (imagen !=null){
            g.drawImage(imagen,0,0,getWidth(),getHeight(),this);
        }
    }
}
