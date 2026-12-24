package org.neo.admin.gui.main;

import javax.swing.*;

import java.awt.*;

public class SplashJWindow extends JWindow 
{
	private static final long serialVersionUID = 1L;

	public SplashJWindow(int duracion) 
	{
        JPanel panel = (JPanel) getContentPane();
        
        ImageIcon icon = new ImageIcon(getClass().getResource("../recursos/logoMecNuevo.png"));
        panel.add(new JLabel(icon), BorderLayout.CENTER);
        
        setSize(icon.getIconWidth()+20, icon.getIconHeight()+20);
        setLocationRelativeTo(null); 
        
        setVisible(true);
        try 
        {
            Thread.sleep(duracion); // Tiempo en milisegundos
        } 
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        dispose();
        
        SwingUtilities.invokeLater(() -> 
        {
        	try 
        	{
        		FrmMenuPrincipal framePrincipal = new FrmMenuPrincipal();
        		framePrincipal.setExtendedState(JFrame.MAXIMIZED_BOTH); 
                framePrincipal.setVisible(true);
			}
        	catch (Exception e) 
        	{
        		e.printStackTrace();
			}
        });
    }

    public static void main(String[] args) 
    {
        try 
        {
        	Color colorGeneral = new Color(197, 209, 214);
        	Color colorCabezales = new Color(255, 255, 0);
        	
        	UIManager.put("Frame.background", colorGeneral); 
        	UIManager.put("Dialog.background", colorGeneral); 
            UIManager.put("Panel.background", colorGeneral); 
            UIManager.put("ScrollPane.background", colorGeneral); 
            UIManager.put("ContentPane.background", colorGeneral); 
            UIManager.put("ToolBar.background", colorGeneral); 
            UIManager.put("CheckBox.background", colorGeneral); 
            UIManager.put("RadioButton.background", colorGeneral); 
            UIManager.put("TabbedPane.background", colorCabezales); 
            UIManager.put("TableHeader.background", colorCabezales); 
            UIManager.put("TableHeader.font", new Font("Arial", Font.BOLD, 11)); 
            
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
//        	UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
		    new SplashJWindow(4000);
		} 
        catch (Exception e) 
        {
		    e.printStackTrace();
		}
    }
}