package org.neo.admin.gui.infraestructura;

import java.util.Vector;

import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;

public class TableSorterChk extends TableSorter 
{
	private static final long serialVersionUID = 1L;
	
	public TableSorterChk(DefaultTableModel model)
	{
		setModel(model);
	}

	public void setElementos(Vector<Vector<Object>> lista)
	{
		if(lista == null)
			return;
		
		for(Vector<Object> renglon : lista)
		{
			addRow(renglon);
		}
	}
	
	public void tableChanged(TableModelEvent e)
	{
		super.fireTableChanged(e);
	}
	
}
