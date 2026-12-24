package org.neo.admin.gui.infraestructura;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Vector;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableModel;

public class UtileriasCommonFrame
{
	public static void llenaCombo(List objetos,JComboBox unCombo)
	{
		DefaultComboBoxModel modelo = new DefaultComboBoxModel();

		if(objetos == null)
			objetos = new ArrayList();

		Iterator itObjetos = objetos.iterator();
		while (itObjetos.hasNext()) 
		{
			Object object = (Object) itObjetos.next();
			modelo.addElement(object);
		}
		
		unCombo.setModel(modelo);
	}

	public static void ajustaColumnas(JTable unaTabla,int unSize)
	{
		Enumeration columnas = unaTabla.getColumnModel().getColumns();
		while (columnas.hasMoreElements()) 
		{
			TableColumn unaColumna = (TableColumn) columnas.nextElement();
			unaColumna.setPreferredWidth(unSize);
		}
	}

	public static void pintaTabla(Vector unosDatos,Vector unosTitulos,JTable unaTabla) 
	{
		TableModel modelo = unaTabla.getModel();
		if(modelo instanceof TableSorter) 
		{
			TableSorter sorter = (TableSorter) modelo;
			sorter.setElementos(unosDatos);
		}
		if(modelo instanceof DefaultTableModel)
		{
			DefaultTableModel nuevoModelo = new DefaultTableModel(unosDatos,unosTitulos);
			unaTabla.setModel(nuevoModelo);
		}
	}

	public static void ocultaColumna(JTable unaTabla, int index)
	{
		TableColumn columna = unaTabla.getColumnModel().getColumn(index);
		columna.setMinWidth(0);
		columna.setPreferredWidth(0);
		columna.setMaxWidth(0);
	}

	public void pintaTabla(Vector<Object> lista, JTable unTabla)
	{
		borraTabla(unTabla);

		TableSorter model = (TableSorter)unTabla.getModel();
		model.setElementosVector(lista);
	}


	public static LinkedHashMap<String,String> generaEncabezadostandar(String titulo, String usuario)
	{
		LinkedHashMap<String,String> encabezado = new LinkedHashMap<String,String>();
		encabezado.put("Reporte", titulo);
		encabezado.put("Usuario",usuario);
		encabezado.put("Fecha", new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date()));
		return encabezado;
	}

	public void borraTabla(JTable unaTabla) 
	{
		int rows = unaTabla.getRowCount()-1;

		DefaultTableModel modelo = null;

		if(unaTabla.getModel() instanceof DefaultTableModel)
			modelo = (DefaultTableModel) unaTabla.getModel();
		else if(unaTabla.getModel() instanceof TableSorter)
			modelo = ((TableSorter)unaTabla.getModel()).getModel();

		for (int i = rows; i > -1; i--) {
			modelo.removeRow(i);
		}
	}
}
