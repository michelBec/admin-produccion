package org.neo.admin.gui.administracion.paneles;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Vector;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class PnlProductoRemanofacturado extends JPanel
{
	private static final long serialVersionUID = 1L;
	private JPanel pnlCampos;
	private JScrollPane spTabla;
	private JTable tblDatos;
	private JLabel lblCodigoProducto;
	private JTextField txtCodigoProducto;
	private JLabel lblDescripcion;
	private JTextField txtDescripcion;
	private JLabel lblLado;
	private JTextField txtLado;
	private JLabel lblCantidad;
	private JTextField txtCantidad;
	private JLabel lblAlmacen;
	private JComboBox cboAlmacen;
	
	public PnlProductoRemanofacturado() 
	{
		initialize();
		inicioPrograma();
	}
	
	private void inicioPrograma()
	{
//		String columns[]= {"CODIGO PRODUCTO","DESCRIPCION","LADO","MODELO",  "ALMACEN", "STOCK", "CANTIDAD SOLICITADA"};
		
		DefaultTableModel dtm = (DefaultTableModel) getTblDatos().getModel();
		
		Vector<Object> v1 = new Vector<Object>();
		v1.add("SMERI8I");
		v1.add("ESPEJO RETROVISOR I8 CON CONECTOR MERCEDES IZQUIERDO REMANUFACTURADO");
		v1.add("IZQUIERDO");
		v1.add("AYATS");
		v1.add("LEON");
		v1.add("2");
		
		Vector<Object> v2 = new Vector<Object>();
		v2.add("SMERI8D");
		v2.add("ESPEJO RETROVISOR I8 CON CONECTOR MERCEDES DERECHO REMANUFACTURADO");
		v2.add("DERECHO");
		v2.add("AYATS");
		v2.add("PACHUCA");
		v2.add("0");
		
		dtm.addRow(v1);
		dtm.addRow(v2);
		
		getTblDatos().setModel(dtm);
		
	}

	private void initialize() 
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		setLayout(gridBagLayout);
		GridBagConstraints gbc_pnlCampos = new GridBagConstraints();
		gbc_pnlCampos.insets = new Insets(5,5,5,5);
		gbc_pnlCampos.fill = GridBagConstraints.HORIZONTAL;
		gbc_pnlCampos.gridx = 0;
		gbc_pnlCampos.gridy = 0;
		add(getPnlCampos(), gbc_pnlCampos);
		GridBagConstraints gbc_spTabla = new GridBagConstraints();
		gbc_spTabla.fill = GridBagConstraints.BOTH;
		gbc_spTabla.gridx = 0;
		gbc_spTabla.gridy = 1;
		gbc_spTabla.weightx = 1;
		gbc_spTabla.weighty = 1;
		gbc_spTabla.insets = new Insets(5,5,5,5);
		add(getSpTabla(), gbc_spTabla);
	}
	
	private JPanel getPnlCampos() 
	{
		if (pnlCampos == null) 
		{
			pnlCampos = new JPanel();
			GridBagLayout gbl_pnlCampos = new GridBagLayout();
			pnlCampos.setLayout(gbl_pnlCampos);
			GridBagConstraints gbc_lblCodigoProducto = new GridBagConstraints();
			gbc_lblCodigoProducto.insets = new Insets(5,5,5,5);
			gbc_lblCodigoProducto.anchor = GridBagConstraints.EAST;
			gbc_lblCodigoProducto.gridx = 0;
			gbc_lblCodigoProducto.gridy = 0;
			pnlCampos.add(getLblCodigoProducto(), gbc_lblCodigoProducto);
			GridBagConstraints gbc_txtCodigoProducto = new GridBagConstraints();
			gbc_txtCodigoProducto.insets = new Insets(5,5,5,5);
			gbc_txtCodigoProducto.fill = GridBagConstraints.WEST;
			gbc_txtCodigoProducto.gridx = 1;
			gbc_txtCodigoProducto.gridy = 0;
			pnlCampos.add(getTxtCodigoProducto(), gbc_txtCodigoProducto);
			GridBagConstraints gbc_lblDescripcion = new GridBagConstraints();
			gbc_lblDescripcion.anchor = GridBagConstraints.EAST;
			gbc_lblDescripcion.insets = new Insets(5,5,5,5);
			gbc_lblDescripcion.gridx = 0;
			gbc_lblDescripcion.gridy = 1;
			pnlCampos.add(getLblDescripcion(), gbc_lblDescripcion);
			GridBagConstraints gbc_txtDescripcion = new GridBagConstraints();
			gbc_txtDescripcion.insets = new Insets(5,5,5,5);
			gbc_txtDescripcion.fill = GridBagConstraints.WEST;
			gbc_txtDescripcion.gridx = 1;
			gbc_txtDescripcion.gridy = 1;
			pnlCampos.add(getTxtDescripcion(), gbc_txtDescripcion);
			GridBagConstraints gbc_lblLado = new GridBagConstraints();
			gbc_lblLado.anchor = GridBagConstraints.EAST;
			gbc_lblLado.insets = new Insets(5,5,5,5);
			gbc_lblLado.gridx = 0;
			gbc_lblLado.gridy = 2;
			pnlCampos.add(getLblLado(), gbc_lblLado);
			GridBagConstraints gbc_txtLado = new GridBagConstraints();
			gbc_txtLado.insets = new Insets(5,5,5,5);
			gbc_txtLado.fill = GridBagConstraints.WEST;
			gbc_txtLado.gridx = 1;
			gbc_txtLado.gridy = 2;
			pnlCampos.add(getTxtLado(), gbc_txtLado);
			GridBagConstraints gbc_lblCantidad = new GridBagConstraints();
			gbc_lblCantidad.anchor = GridBagConstraints.EAST;
			gbc_lblCantidad.insets = new Insets(5,5,5,5);
			gbc_lblCantidad.gridx = 0;
			gbc_lblCantidad.gridy = 3;
			pnlCampos.add(getLblCantidad(), gbc_lblCantidad);
			GridBagConstraints gbc_txtCantidad = new GridBagConstraints();
			gbc_txtCantidad.anchor = GridBagConstraints.WEST;
			gbc_txtCantidad.insets = new Insets(5,5,5,5);
			gbc_txtCantidad.gridx = 1;
			gbc_txtCantidad.gridy = 3;
			pnlCampos.add(getTxtCantidad(), gbc_txtCantidad);
			GridBagConstraints gbc_lblAlmacen = new GridBagConstraints();
			gbc_lblAlmacen.anchor = GridBagConstraints.EAST;
			gbc_lblAlmacen.insets = new Insets(5,5,5,5);
			gbc_lblAlmacen.gridx = 0;
			gbc_lblAlmacen.gridy = 4;
			pnlCampos.add(getLblAlmacen(), gbc_lblAlmacen);
			GridBagConstraints gbc_cboAlmacen = new GridBagConstraints();
			gbc_cboAlmacen.fill = GridBagConstraints.WEST;
			gbc_cboAlmacen.insets = new Insets(5,5,5,5);
			gbc_cboAlmacen.gridx = 1;
			gbc_cboAlmacen.gridy = 4;
			pnlCampos.add(getCboAlmacen(), gbc_cboAlmacen);
		}
		return pnlCampos;
	}
	private JScrollPane getSpTabla() 
	{
		if (spTabla == null) 
		{
			spTabla = new JScrollPane();
			spTabla.setViewportView(getTblDatos());
		}
		return spTabla;
	}

	private JTable getTblDatos() 
	{
		if (tblDatos == null) 
		{
			tblDatos = new JTable()
			{
				private static final long serialVersionUID = 1L;

				@Override
				public boolean isCellEditable(int row, int column) 
				{
					return false;
				}
			};
		
			String columns[]= {"CODIGO PRODUCTO","DESCRIPCION","LADO","MODELO",  "ALMACEN", "STOCK"};
			
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(columns);
			
			tblDatos.setModel(dtm);
			
		}
		return tblDatos;
	}
	
	private JLabel getLblCodigoProducto() 
	{
		if (lblCodigoProducto == null) 
		{
			lblCodigoProducto = new JLabel("Codigo de Producto:");
		}
		return lblCodigoProducto;
	}
	
	private JTextField getTxtCodigoProducto() 
	{
		if (txtCodigoProducto == null) 
		{
			txtCodigoProducto = new JTextField();
			txtCodigoProducto.setMinimumSize(new Dimension(350,22));
			txtCodigoProducto.setMaximumSize(new Dimension(350,22));
			txtCodigoProducto.setPreferredSize(new Dimension(350,22));
		}
		return txtCodigoProducto;
	}
	private JLabel getLblDescripcion() 
	{
		if (lblDescripcion == null) 
		{
			lblDescripcion = new JLabel("Descripcion:");
		}
		return lblDescripcion;
	}
	private JTextField getTxtDescripcion() 
	{
		if (txtDescripcion == null) 
		{
			txtDescripcion = new JTextField();
			txtDescripcion.setMinimumSize(new Dimension(350,22));
			txtDescripcion.setMaximumSize(new Dimension(350,22));
			txtDescripcion.setPreferredSize(new Dimension(350,22));
		}
		return txtDescripcion;
	}
	
	private JLabel getLblLado() 
	{
		if (lblLado == null) 
		{
			lblLado = new JLabel("Lado:");
		}
		return lblLado;
	}
	
	private JTextField getTxtLado() 
	{
		if (txtLado == null) 
		{
			txtLado = new JTextField();
			txtLado.setMinimumSize(new Dimension(350,22));
			txtLado.setMaximumSize(new Dimension(350,22));
			txtLado.setPreferredSize(new Dimension(350,22));
		}
		return txtLado;
	}
	private JLabel getLblCantidad()
	{
		if (lblCantidad == null) 
		{
			lblCantidad = new JLabel("Cantidad:");
		}
		return lblCantidad;
	}
	
	private JTextField getTxtCantidad() 
	{
		if (txtCantidad == null) 
		{
			txtCantidad = new JTextField();
			txtCantidad.setMinimumSize(new Dimension(50,22));
			txtCantidad.setMaximumSize(new Dimension(50,22));
			txtCantidad.setPreferredSize(new Dimension(50,22));
		}
		return txtCantidad;
	}
	
	private JLabel getLblAlmacen() {
		if (lblAlmacen == null) {
			lblAlmacen = new JLabel("Almacen:");
		}
		return lblAlmacen;
	}
	
	private JComboBox getCboAlmacen() 
	{
		if (cboAlmacen == null) 
		{
			cboAlmacen = new JComboBox();
			cboAlmacen.setMinimumSize(new Dimension(350,22));
			cboAlmacen.setMaximumSize(new Dimension(350,22));
			cboAlmacen.setPreferredSize(new Dimension(350,22));
		}
		return cboAlmacen;
	}
}
