package org.neo.admin.gui.infraestructura;

import java.awt.event.InputEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Vector;

import javax.swing.JTable;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import javax.swing.table.TableModel;

public class TableSorter extends TableMap
{
	private static final long serialVersionUID = 1L;
	
	private int indexes[];
	private Vector sortingColumns = new Vector();
	private boolean ascending = true;
	private int compares;
	
	protected int ultimaSeleccion = -1;
	protected boolean ordena = true;
	protected boolean esEditable = false;
	protected Hashtable columnsEditables = new Hashtable();

    /* Modificacion para poder personalizar las comparaciones */
    protected Hashtable columnsComparators = new Hashtable();

	public TableSorter()
	{
		indexes = new int[0]; // for consistency
	}

	public TableSorter(DefaultTableModel model)
	{
		setModel(model);
	}
	
	public TableSorter(DefaultTableModel model,boolean algo)
    {
	    if(algo == true)
	    {
	        setModel(model);
	    }
	    else
	    {
	        super.setModel(model);
	    }
    }

	public void setModel(DefaultTableModel model)
	{
		super.setModel(model);
		reallocateIndexes();
	}

	public Class getColumnClass(int column)
	{
		Vector unVector = model.getDataVector();
		if (unVector == null || unVector.isEmpty())
			return Object.class;
		Vector renglon = (Vector) unVector.elementAt(0);
		if (column >= renglon.size())
			return Object.class;
		if(renglon.elementAt(column) == null)
			return Object.class;
		return renglon.elementAt(column).getClass();
	}

	public int compareRowsByColumn(int row1, int row2, int column)
	{
		TableModel data = model;
		// Check for nulls.

		Object o1 = data.getValueAt(row1, column);
		Object o2 = data.getValueAt(row2, column);

		// If both values are null, return 0.
		if (o1 == null && o2 == null)
		{
			return 0;
		}
		else
			if (o1 == null)
			{ // Define null less than everything. 
				return -1;
			}
			else
				if (o2 == null)
				{
					return 1;
				}

        String name = getColumnName(column);
        
        /* 
         * Aqui se agrega el codigo necesario para implementar 
         * nuestros propios comparadores en caso de que estos
         * esten registrados en el modelo.
         */
        Comparator comp = (Comparator)columnsComparators.get(name);
        if (comp != null){
            return comp.compare(o1,o2);
        }

		/*
		 * We copy all returned values from the getValue call in case
		 * an optimised model is reusing one object to return many
		 * values.  The Number subclasses in the JDK are immutable and
		 * so will not be used in this way but other subclasses of
		 * Number might want to do this to save space and avoid
		 * unnecessary heap allocation.
		 */
        Class type = getColumnClass(column);

		if (type.getSuperclass() == java.lang.Number.class)
		{
			Number n1 = (Number) data.getValueAt(row1, column);
			double d1 = n1.doubleValue();
			Number n2 = (Number) data.getValueAt(row2, column);
			double d2 = n2.doubleValue();

			if (d1 < d2)
			{
				return -1;
			}
			else
				if (d1 > d2)
				{
					return 1;
				}
				else
				{
					return 0;
				}
		}
		else
			if (type == java.util.Date.class)
			{
				Date d1 = (Date) data.getValueAt(row1, column);
				long n1 = d1.getTime();
				Date d2 = (Date) data.getValueAt(row2, column);
				long n2 = d2.getTime();

				if (n1 < n2)
				{
					return -1;
				}
				else
					if (n1 > n2)
					{
						return 1;
					}
					else
					{
						return 0;
					}
			}
			else
				if (type == String.class)
				{
					String s1 = (String) data.getValueAt(row1, column);
					String s2 = (String) data.getValueAt(row2, column);
					//Eliminar Tags HTML

					//Validar si es otro tipo de dato

					int result = s1.compareTo(s2);

					if (result < 0)
					{
						return -1;
					}
					else
						if (result > 0)
						{
							return 1;
						}
						else
						{
							return 0;
						}
				}
				else
					if (type == Boolean.class)
					{
						Boolean bool1 = (Boolean) data.getValueAt(row1, column);
						boolean b1 = bool1.booleanValue();
						Boolean bool2 = (Boolean) data.getValueAt(row2, column);
						boolean b2 = bool2.booleanValue();

						if (b1 == b2)
						{
							return 0;
						}
						else
							if (b1)
							{ // Define false < true
								return 1;
							}
							else
							{
								return -1;
							}
					}
					else
					{
						Object v1 = data.getValueAt(row1, column);
						String s1 = v1.toString();
						Object v2 = data.getValueAt(row2, column);
						String s2 = v2.toString();
						int result = s1.compareTo(s2);

						if (result < 0)
						{
							return -1;
						}
						else
							if (result > 0)
							{
								return 1;
							}
							else
							{
								return 0;
							}
					}
	}

	public int compare(int row1, int row2)
	{
		compares++;
		for (int level = 0; level < sortingColumns.size(); level++)
		{
			Integer column = (Integer) sortingColumns.elementAt(level);
			int result = compareRowsByColumn(row1, row2, column.intValue());
			if (result != 0)
			{
				return ascending ? result : -result;
			}
		}
		return 0;
	}

	public void reallocateIndexes()
	{
		int rowCount = model.getRowCount();

		// Set up a new array of indexes with the right number of elements
		// for the new data model.
		indexes = new int[rowCount];

		// Initialise with the identity mapping.
		for (int row = 0; row < rowCount; row++)
		{
			indexes[row] = row;
		}
	}

	public void tableChanged(TableModelEvent e)
	{
		//System.out.println("Sorter: tableChanged"); 
		reallocateIndexes();

		super.tableChanged(e);
	}

	public void checkModel()
	{
		if (indexes.length != model.getRowCount())
		{
			System.err.println("Sorter not informed of a change in model.");
		}
	}

	public void sort(Object sender)
	{
		checkModel();

		compares = 0;
		// n2sort();
		// qsort(0, indexes.length-1);
		shuttlesort((int[]) indexes.clone(), indexes, 0, indexes.length);
		//System.out.println("Compares: "+compares);
	}

	public void n2sort()
	{
		for (int i = 0; i < getRowCount(); i++)
		{
			for (int j = i + 1; j < getRowCount(); j++)
			{
				if (compare(indexes[i], indexes[j]) == -1)
				{
					swap(i, j);
				}
			}
		}
	}

	// This is a home-grown implementation which we have not had time
	// to research - it may perform poorly in some circumstances. It
	// requires twice the space of an in-place algorithm and makes
	// NlogN assigments shuttling the values between the two
	// arrays. The number of compares appears to vary between N-1 and
	// NlogN depending on the initial order but the main reason for
	// using it here is that, unlike qsort, it is stable.
	public void shuttlesort(int from[], int to[], int low, int high)
	{
		if (high - low < 2)
		{
			return;
		}
		int middle = (low + high) / 2;
		shuttlesort(to, from, low, middle);
		shuttlesort(to, from, middle, high);

		int p = low;
		int q = middle;

		/* This is an optional short-cut; at each recursive call,
		check to see if the elements in this subset are already
		ordered.  If so, no further comparisons are needed; the
		sub-array can just be copied.  The array must be copied rather
		than assigned otherwise sister calls in the recursion might
		get out of sinc.  When the number of elements is three they
		are partitioned so that the first set, [low, mid), has one
		element and and the second, [mid, high), has two. We skip the
		optimisation when the number of elements is three or less as
		the first compare in the normal merge will produce the same
		sequence of steps. This optimisation seems to be worthwhile
		for partially ordered lists but some analysis is needed to
		find out how the performance drops to Nlog(N) as the initial
		order diminishes - it may drop very quickly.  */

		if (high - low >= 4 && compare(from[middle - 1], from[middle]) <= 0)
		{
			for (int i = low; i < high; i++)
			{
				to[i] = from[i];
			}
			return;
		}

		// A normal merge. 

		for (int i = low; i < high; i++)
		{
			if (q >= high || (p < middle && compare(from[p], from[q]) <= 0))
			{
				to[i] = from[p++];
			}
			else
			{
				to[i] = from[q++];
			}
		}
	}

	public void swap(int i, int j)
	{
		int tmp = indexes[i];
		indexes[i] = indexes[j];
		indexes[j] = tmp;
	}

	// The mapping only affects the contents of the data rows.
	// Pass all requests to these rows through the mapping array: "indexes".

	public Object getValueAt(int aRow, int aColumn)
	{
		checkModel();
		return model.getValueAt(indexes[aRow], aColumn);
	}

	public void setValueAt(Object aValue, int aRow, int aColumn)
	{
		checkModel();
		model.setValueAt(aValue, indexes[aRow], aColumn);
	}

	public void sortByColumn(int column)
	{
		sortByColumn(column, true);
	}

	public void sortByColumn(int column, boolean ascending)
	{
		this.ascending = ascending;
		sortingColumns.removeAllElements();
		sortingColumns.addElement(new Integer(column));
		sort(this);
		super.tableChanged(new TableModelEvent(this));

	}

	public int getOriginalIndex(int anIndex)
	{

		if (anIndex >= 0 && anIndex < this.indexes.length)
			return this.indexes[anIndex];
		else
			return -1;
	}

	
	/**
	 * There is no-where else to put this. 
	 * Add a mouse listener to the Table to trigger a table sort 
	 * when a column heading is clicked in the JTable.
	 * @deprecated &Eacute;ste m&eacute;todo agrega tantos listeners
	 * como veces se invoque.
	 * @see TableSorter#addSorterListener(JTable) 
	 */
	public void addMouseListenerToHeaderInTable(JTable table)
	{
		final TableSorter sorter = this;
		final JTable tableView = table;
		tableView.setColumnSelectionAllowed(false);
		MouseAdapter listMouseListener = new MouseAdapter()
		{
			public void mouseClicked(MouseEvent e)
			{
				if (ordena)
				{

					TableColumnModel columnModel = tableView.getColumnModel();
					int viewColumn = columnModel.getColumnIndexAtX(e.getX());
					int column = tableView.convertColumnIndexToModel(viewColumn);
					if (e.getClickCount() == 1 && column != -1)
					{
						//System.out.println("Sorting ...");
						ultimaSeleccion = tableView.getSelectedRow();
						if (ultimaSeleccion >= 0)
							ultimaSeleccion = getOriginalIndex(ultimaSeleccion);
						int shiftPressed = e.getModifiers() & InputEvent.SHIFT_MASK;
						boolean ascending = (shiftPressed == 0);
						sorter.sortByColumn(column, ascending);
						ultimaSeleccion = buscaIndice(ultimaSeleccion);
						if (ultimaSeleccion >= 0)
							tableView.setRowSelectionInterval(ultimaSeleccion, ultimaSeleccion);
					}
				}

			}
		};
		JTableHeader th = tableView.getTableHeader();
		th.addMouseListener(listMouseListener);
	}

	//Solo para tenerla cerca, aunque debe ir hasta arriba
	protected MouseAdapter lstMouseListener = null;
	/**
	 * 
	 * @author Juan Carlos Sánchez Moraga & Ing. Gabriel Dolores Garc&iacute;a.
	 * @param table
	 * @since 10/03/2005
	 * @see 
	 *
	 */
	public void addSorterListener(JTable table)
	{
		table.setColumnSelectionAllowed(false);

		JTableHeader th = table.getTableHeader();

		TableModel mdl = table.getModel();
		if (mdl instanceof TableSorter)
		{
			TableSorter srt = (TableSorter) mdl;
			srt.removeSorterListener(table);
		}

		lstMouseListener = getMouseListnr(this, table);

		th.addMouseListener(lstMouseListener);
	}
	/**
	 * 
	 * @author Juan Carlos Sánchez Moraga & Ing. Gabriel Dolores Garc&iacute;a.
	 * @param table
	 * @since 10/03/2005
	 * @see 
	 *
	 */
	protected void removeSorterListener(JTable table)
	{
		MouseListener[] listeners = table.getTableHeader().getMouseListeners();
		for (int i = 0; i < listeners.length; i++){
			if (listeners[i] instanceof MouseListnr){
				table.getTableHeader().removeMouseListener(listeners[i]);
			}
		}
	}
    
    /**
     * 
     * @aflores
     * @ returns MouseListnr
     * @ params @param sort
     * @ params @param table
     * @ params @return
     * @since 22-abr-2008
     * Metodo para poder sobrecargar el mouse listener en la pantalla que necesitemos
     */
    public MouseAdapter getMouseListnr(TableSorter sort, JTable table)
    {
        lstMouseListener = new MouseListnr(this, table);
        return lstMouseListener;        
    }

	/**
	 * Juan Carlos Sánchez Moraga & Ing. Gabriel Dolores Garc&iacute;a.
	 * @author Juan Carlos Sánchez Moraga.
	 * @version 1.0
	 * @serial
	 */
	protected class MouseListnr extends MouseAdapter
	{
		protected TableSorter sorter = null;
		protected JTable tableView = null;
		public MouseListnr(TableSorter sort, JTable table)
		{
			sorter = sort;
			tableView = table;
		}

		public void mouseClicked(MouseEvent e)
		{
			if (ordena)
			{

				TableColumnModel columnModel = tableView.getColumnModel();
				int viewColumn = columnModel.getColumnIndexAtX(e.getX());
				int column = tableView.convertColumnIndexToModel(viewColumn);
				if (e.getClickCount() == 1 && column != -1)
				{
					//System.out.println("Sorting ...");
					ultimaSeleccion = tableView.getSelectedRow();
					if (ultimaSeleccion >= 0)
						ultimaSeleccion = getOriginalIndex(ultimaSeleccion);
					int shiftPressed = e.getModifiers() & InputEvent.SHIFT_MASK;
					boolean ascending = (shiftPressed == 0);
					sorter.sortByColumn(column, ascending);
					ultimaSeleccion = buscaIndice(ultimaSeleccion);
					if (ultimaSeleccion >= 0)
						tableView.setRowSelectionInterval(ultimaSeleccion, ultimaSeleccion);
				}
			}

		}
	};

	/**
		 * @param ultimaSeleccion
		 * @return
		 */
	protected int buscaIndice(int ultimaSeleccion)
	{
		for (int i = 0; i < this.indexes.length; i++)
			if (ultimaSeleccion == this.indexes[i])
				return i;
		return -1;
	}

	public void removeRow(int unRenglon)
	{
		int indice = this.getOriginalIndex(unRenglon);
		this.model.removeRow(indice);
		this.reallocateIndexes();
	}

	public void addRow(Object[] unRenglon)
	{
		this.model.addRow(unRenglon);
		this.reallocateIndexes();
	}

	public void addRow(Vector unRenglon)
	{
		this.model.addRow(new Vector(unRenglon));
		this.reallocateIndexes();
	}

    public void setColumnComparator(TableColumn modelCol, Comparator colComparator){
        if (colComparator == null){
            columnsComparators.remove(modelCol.getHeaderValue());
        }
        else {
            columnsComparators.put(modelCol.getHeaderValue(),colComparator);
        }
    }

	public void setColumnEditable(TableColumn modelCol, boolean editable){
		columnsEditables.put(modelCol.getHeaderValue(),new Boolean(editable));
	}
	
	public boolean isCellEditable(int row, int col){
		String name = getColumnName(col);
		
		Boolean editable = (Boolean)columnsEditables.get(name);
		if (editable != null){
			return editable.booleanValue();
		}
		
		return esEditable;
	}

	public void setEsEditable(boolean valor)
	{
		this.esEditable = valor;
	}

	public boolean getEsEditable()
	{
		return this.esEditable;
	}

	public void setElementos(List unArray)
	{
		if (unArray != null)
		{

			for (int i = 0; i < unArray.size(); i++)
			{
				List unaColumna = (List) unArray.get(i);
				addRow(unaColumna.toArray());
			}
		}
	}
	
	@SuppressWarnings("unchecked")
	public void setElementosVector(Vector<Object> lista)
	{
		if(lista == null)
			return;
		
		for (Object object : lista) 
		{
			Vector<Object> renglon = (Vector<Object>)object;
			addRow(renglon);
		}
		
	}
	
	public void setElementosFromList(List<List<Object>> unArray)
	{
		if (unArray == null)
			return;

		for (List<Object> renglon : unArray) {
			addRow(renglon.toArray());
		}
	}

	public void setElementos(Hashtable unaHash)
	{
		if (unaHash != null)
		{
			Enumeration en = unaHash.elements();
			while (en.hasMoreElements())
			{
				Object unaColumna = en.nextElement();
				if (unaColumna instanceof ArrayList)
				{
					addRow(((ArrayList) unaColumna).toArray());
				}
				else
					if (unaColumna instanceof Vector)
					{
						addRow((Vector) unaColumna);
					}
			}
		}
	}
	
	public void setElementos(LinkedHashMap unaHash)
	{
		if (unaHash != null)
		{
			ArrayList lista = new ArrayList(unaHash.values());
			setElementos(lista);
		}
	}

	/**
	 * @author ynakagawa
	 * @param @param b
	 * @return @param b
	 * @fecha 22/11/2004
	 */
	public void setOrdena(boolean b)
	{
		ordena = b;
	}

    /** Yayesis
     * @return Regresa el valor de indexes.
     */
    public int[] getIndexes()
    {
        return indexes;
    }

 
}
