package org.neo.admin.gui.infraestructura;

import javax.swing.JOptionPane;

public class Dialogos extends JOptionPane
{
	private static final long serialVersionUID = 1L;

	public void dialogoMensaje(String mensaje)
	{
		showMessageDialog(this, mensaje, "Informacion", JOptionPane.INFORMATION_MESSAGE);
	}
	
	public void dialogoMensajeError(String mensaje)
	{
		showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
	}
	
	public void dialogoMensajeAdvertencia(String mensaje)
	{
		showMessageDialog(this, mensaje, "Advertencia", JOptionPane.WARNING_MESSAGE);
	}
	
	public boolean dialogoPregunta(String mensaje)
	{
		int respuesta = showConfirmDialog(this,mensaje ,
			    "Pregunta",       
			    JOptionPane.YES_NO_OPTION,     
			    JOptionPane.QUESTION_MESSAGE    
			);

		if (respuesta == YES_OPTION) 
			return true;
			
		return false;
	}
}
