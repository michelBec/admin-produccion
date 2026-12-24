package org.neo.admin.gui.infraestructura;

import java.awt.Color;
import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.ListCellRenderer;

public abstract class GenericRenderer extends JLabel implements ListCellRenderer<Object> 
{
	   private static final long serialVersionUID = 1L;

	   public GenericRenderer() 
	   {
	      this.setOpaque(true);
	   }

	   public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean celHasFocus) 
	   {
	      String txt = this.getTexto(value);
	      this.setText(txt);
	      this.setBackground(isSelected ? list.getSelectionBackground() : Color.WHITE);
//	      this.setForeground(isSelected ? list.getSelectionForeground() : list.getForeground());
	      if (isSelected) 
	      {
	         this.setToolTipText(txt);
	      }

	      return this;
	   }

	   public abstract String getTexto(Object var1);
	}
