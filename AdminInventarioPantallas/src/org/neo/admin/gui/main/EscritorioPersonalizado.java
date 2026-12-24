package org.neo.admin.gui.main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JDesktopPane;

public class EscritorioPersonalizado extends JDesktopPane 
{
	private static final long serialVersionUID = 1L;
	
	private Image imagen;

    public EscritorioPersonalizado() 
    {
        imagen = new ImageIcon(getClass().getResource("../recursos/back 1.png")).getImage();
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) 
    {
        super.paintComponent(g);
        if (imagen != null) 
        {
        	Toolkit t = Toolkit.getDefaultToolkit();
        	Dimension screenSize = t.getScreenSize();

        	int ancho = screenSize.width;
        	int alto = screenSize.height;
        	
            g.drawImage(imagen, 0, 0, ancho, alto, this);
        }
    }
}