package org.neo.admin.gui.catalogos.paneles;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ItemEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Vector;

import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import org.neo.admin.gui.catalogos.FrmProducto;
import org.neo.admin.gui.infraestructura.GenericRenderer;
import org.neo.admin.gui.infraestructura.JUpperCaseField;
import org.neo.admin.gui.infraestructura.SaveTableModel;
import org.neo.admin.gui.infraestructura.UtileriasCommonFrame;

import entidades.hibernate.catalogos.entidades.CaracteristicaProducto;
import entidades.hibernate.catalogos.entidades.Marca;
import entidades.hibernate.catalogos.entidades.Modelo;
import entidades.hibernate.catalogos.entidades.OrientacionProducto;
import entidades.hibernate.catalogos.entidades.Producto;
import entidades.hibernate.catalogos.entidades.TipoProducto;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class PnlProductoConsulta extends JPanel
{
	private static final long serialVersionUID = 1L;
	private JTable tblDatos;
	private JPanel pnlCampos;;
	private JScrollPane spTabla;
	private JLabel lblModelo;
	private JLabel lblTipoProducto;
	private JLabel lblMarca;
	private JComboBox<OrientacionProducto> cboLado;
	private JComboBox<Modelo> cboModelo;
	private JComboBox<TipoProducto> cboTipoProducto;
	private JComboBox<Marca> cboMarca;
	private JRadioButton rbCodigoProd;
	private JRadioButton rbLado;
	private JRadioButton rbMarca;
	private JRadioButton rbModelo;
	private JRadioButton rbTipoProducto;
	private JUpperCaseField txtCodigoProducto;
	
	private FrmProducto padre;
	
	public PnlProductoConsulta(FrmProducto padre) 
	{
		this.padre = padre;
		initialize();
		addListeners();
	}
	
	public void addListeners() 
	{
		getCboMarca().addItemListener(e -> seleccionComboMarca(e));
		getTblDatos().addMouseListener(new MouseAdapter() 
		{
			@Override
			public void mouseReleased(MouseEvent e) 
			{
				if(e.getClickCount() == 2)
					eventoDobleClickTabla();
			}
		});
	}

	protected void eventoDobleClickTabla() 
	{
		try 
		{
			if(tblDatos.getSelectedRow() < 0)
				return;
			
			Producto vo = (Producto) getTblDatos().getValueAt(tblDatos.getSelectedRow(), tblDatos.getColumnModel().getColumnIndex("OBJ"));
		
			padre.getCtrl().setUnProducto(vo);
			
			padre.muestraProductoSelec();
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			padre.dialogo.dialogoMensajeError("Ocurrio un problema al mostrar el producto");
		}
	}

	protected void seleccionComboMarca(ItemEvent e) 
	{
		if(e.getStateChange() == ItemEvent.SELECTED)
			return;
		
		try 
		{
			if(cboMarca.getSelectedIndex() == 0) 
			{
				cboModelo.removeAllItems();
				
				Modelo unTipo = new Modelo();
				unTipo.setId(new Integer(-1));
				unTipo.setNombreModelo("Seleccione un modelo");
				cboModelo.addItem(unTipo);
				return;
			}
			
			Marca m = (Marca) cboMarca.getSelectedItem();
			
			List<Modelo> lstModelosProductos = padre.getCtrl().buscaModelosXMarca(m);
			llenaComboModelo(lstModelosProductos);
		}
		catch (Exception ex) 
		{
			ImprimeConsola.imprimeMensaje(ex);
			padre.dialogo.dialogoMensajeError("Ocurrio un problema al seleccionar la marca");
		}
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
		gbc_spTabla.insets = new Insets(5,5,5,5);
		gbc_spTabla.fill = GridBagConstraints.BOTH;
		gbc_spTabla.gridx = 0;
		gbc_spTabla.gridy = 1;
		gbc_spTabla.weighty = 1.0;
		gbc_spTabla.weightx = 1.0;
		add(getSpTabla(), gbc_spTabla);
	
		ButtonGroup bg = new ButtonGroup();
		bg.add(rbCodigoProd);
		bg.add(rbLado);
		bg.add(rbMarca);
		bg.add(rbModelo);
		bg.add(rbTipoProducto);
		
		rbCodigoProd.setSelected(true);
		
		Modelo unTipo = new Modelo();
		unTipo.setId(new Integer(-1));
		unTipo.setNombreModelo("Seleccione un modelo");
		cboModelo.addItem(unTipo);
	}
	
	public JPanel getPnlCampos() 
	{
		if(pnlCampos == null)
		{
			pnlCampos = new JPanel();
			GridBagLayout gbl_pnlCampos = new GridBagLayout();
			pnlCampos.setLayout(gbl_pnlCampos);
			
			JLabel lblCodigoPro = new JLabel("Codigo de producto:");
			GridBagConstraints gbc_lblCodigoPro = new GridBagConstraints();
			gbc_lblCodigoPro.anchor = GridBagConstraints.EAST;
			gbc_lblCodigoPro.insets = new Insets(5, 5, 5, 5);
			gbc_lblCodigoPro.gridx = 0;
			gbc_lblCodigoPro.gridy = 0;
			pnlCampos.add(lblCodigoPro, gbc_lblCodigoPro);
			
			GridBagConstraints gbc_txtCodigoProducto = new GridBagConstraints();
			gbc_txtCodigoProducto.anchor = GridBagConstraints.WEST;
			gbc_txtCodigoProducto.insets = new Insets(5, 5, 5, 5);
			gbc_txtCodigoProducto.gridx = 1;
			gbc_txtCodigoProducto.gridy = 0;
			pnlCampos.add(getTxtCodigoProducto(), gbc_txtCodigoProducto);
			
			GridBagConstraints gbc_rbCodigoProd = new GridBagConstraints();
			gbc_rbCodigoProd.insets = new Insets(5, 5, 5, 0);
			gbc_rbCodigoProd.anchor = GridBagConstraints.WEST;
			gbc_rbCodigoProd.gridx = 2;
			gbc_rbCodigoProd.gridy = 0;
			pnlCampos.add(getRbCodigoProd(), gbc_rbCodigoProd);
			
			GridBagConstraints gbc_lblTipoProducto = new GridBagConstraints();
			gbc_lblTipoProducto.anchor = GridBagConstraints.EAST;
			gbc_lblTipoProducto.insets = new Insets(5, 5, 5, 5);
			gbc_lblTipoProducto.gridx = 0;
			gbc_lblTipoProducto.gridy = 1;
			pnlCampos.add(getLblTipoProducto(), gbc_lblTipoProducto);
			
			GridBagConstraints gbc_cboTipoProducto = new GridBagConstraints();
			gbc_cboTipoProducto.anchor = GridBagConstraints.WEST;
			gbc_cboTipoProducto.insets = new Insets(5, 5, 5, 5);
			gbc_cboTipoProducto.gridx = 1;
			gbc_cboTipoProducto.gridy = 1;
			pnlCampos.add(getCboTipoProducto(), gbc_cboTipoProducto);
			
			GridBagConstraints gbc_rbTipoProducto = new GridBagConstraints();
			gbc_rbTipoProducto.anchor = GridBagConstraints.WEST;
			gbc_rbTipoProducto.insets = new Insets(5, 5, 5, 0);
			gbc_rbTipoProducto.gridx = 2;
			gbc_rbTipoProducto.gridy = 1;
			pnlCampos.add(getRbTipoProducto(), gbc_rbTipoProducto);
			
			JLabel lblLado = new JLabel("Lado:");
			GridBagConstraints gbc_lblLado = new GridBagConstraints();
			gbc_lblLado.anchor = GridBagConstraints.EAST;
			gbc_lblLado.insets = new Insets(5, 5, 5, 5);
			gbc_lblLado.gridx = 0;
			gbc_lblLado.gridy = 2;
			pnlCampos.add(lblLado, gbc_lblLado);
			
			GridBagConstraints gbc_txtLado = new GridBagConstraints();
			gbc_txtLado.anchor = GridBagConstraints.WEST;
			gbc_txtLado.gridx = 1;
			gbc_txtLado.gridy = 2;
			gbc_txtLado.insets = new Insets(5, 5, 5, 5);
			pnlCampos.add(getCboLado(), gbc_txtLado);
			
			GridBagConstraints gbc_rbLado = new GridBagConstraints();
			gbc_rbLado.anchor = GridBagConstraints.WEST;
			gbc_rbLado.insets = new Insets(5, 5, 5, 0);
			gbc_rbLado.gridx = 2;
			gbc_rbLado.gridy = 2;
			pnlCampos.add(getRbLado(), gbc_rbLado);
			
			GridBagConstraints gbc_lblMarca = new GridBagConstraints();
			gbc_lblMarca.insets = new Insets(5, 5, 5, 5);
			gbc_lblMarca.anchor = GridBagConstraints.EAST;
			gbc_lblMarca.gridx = 0;
			gbc_lblMarca.gridy = 3;
			pnlCampos.add(getLblMarca(), gbc_lblMarca);
			
			GridBagConstraints gbc_cboMarca = new GridBagConstraints();
			gbc_cboMarca.insets = new Insets(5, 5, 5, 5);
			gbc_cboMarca.anchor = GridBagConstraints.WEST;
			gbc_cboMarca.gridx = 1;
			gbc_cboMarca.gridy = 3;
			pnlCampos.add(getCboMarca(), gbc_cboMarca);
			
			GridBagConstraints gbc_rbMarca = new GridBagConstraints();
			gbc_rbMarca.anchor = GridBagConstraints.WEST;
			gbc_rbMarca.insets = new Insets(5, 5, 5, 0);
			gbc_rbMarca.gridx = 2;
			gbc_rbMarca.gridy = 3;
			pnlCampos.add(getRbMarca(), gbc_rbMarca);
			
			GridBagConstraints gbc_lblModelo = new GridBagConstraints();
			gbc_lblModelo.anchor = GridBagConstraints.EAST;
			gbc_lblModelo.insets = new Insets(5, 5, 5, 5);
			gbc_lblModelo.gridx = 0;
			gbc_lblModelo.gridy = 4;
			pnlCampos.add(getLblModelo(), gbc_lblModelo);
			
			GridBagConstraints gbc_cboModelo = new GridBagConstraints();
			gbc_cboModelo.anchor = GridBagConstraints.WEST;
			gbc_cboModelo.insets = new Insets(5, 5, 5, 5);
			gbc_cboModelo.gridx = 1;
			gbc_cboModelo.gridy = 4;
			pnlCampos.add(getCboModelo(), gbc_cboModelo);
		
			GridBagConstraints gbc_rbModelo = new GridBagConstraints();
			gbc_rbModelo.anchor = GridBagConstraints.WEST;
			gbc_rbModelo.insets = new Insets(5, 5, 5, 0);
			gbc_rbModelo.gridx = 2;
			gbc_rbModelo.gridy = 4;
			pnlCampos.add(getRbModelo(), gbc_rbModelo);
		}
		
		return pnlCampos;
	}
	
	public JScrollPane getSpTabla() 
	{
		if(spTabla == null)
		{
			spTabla = new JScrollPane();
			spTabla.setViewportView(getTblDatos());
		}
		
		return spTabla;
	}
	
	public JTable getTblDatos() 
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

			String columns[] = {"NOMBRE DE PRODUCTO", "CODIGO", "TIPO PRODUCTO", "LADO", "MARCA", "MODELO", "CARACTERISTICA","STATUS","OBJ"};
		
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(columns);
			tblDatos.setModel(dtm);
			tblDatos.setToolTipText("Doble click para ver detalle");
			tblDatos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			
			UtileriasCommonFrame.ajustaColumnas(tblDatos, 120);
			UtileriasCommonFrame.ocultaColumna(tblDatos, tblDatos.getColumnModel().getColumnIndex("OBJ"));
		}
		
		return tblDatos;
	}
	
	public JUpperCaseField getTxtCodigoProducto()
	{
		if(txtCodigoProducto == null)
		{
			txtCodigoProducto = new JUpperCaseField();
			txtCodigoProducto.setMinimumSize(new Dimension(300,22));
			txtCodigoProducto.setMaximumSize(new Dimension(300,22));
			txtCodigoProducto.setPreferredSize(new Dimension(300,22));
		}
		return txtCodigoProducto;
	}
	
	public JComboBox<OrientacionProducto> getCboLado() 
	{
		if(cboLado == null)
		{
			cboLado = new JComboBox<OrientacionProducto>();
			cboLado.setMinimumSize(new Dimension(300,22));
			cboLado.setMaximumSize(new Dimension(300,22));
			cboLado.setPreferredSize(new Dimension(300,22));
			cboLado.setRenderer(new renderOrientacionroducto());
		}
		return cboLado;
	}
	
	private JLabel getLblModelo() 
	{
		if (lblModelo == null) 
		{
			lblModelo = new JLabel("Modelo:");
		}
		return lblModelo;
	}
	
	private JComboBox<Modelo> getCboModelo()
	{
		if (cboModelo == null) 
		{
			cboModelo = new JComboBox<Modelo>();
			
			cboModelo.setMinimumSize(new Dimension(300,22));
			cboModelo.setMaximumSize(new Dimension(300,22));
			cboModelo.setPreferredSize(new Dimension(300,22));
			cboModelo.setRenderer(new renderCboModelo());
		}
		return cboModelo;
	}
	
	private JLabel getLblTipoProducto() 
	{
		if (lblTipoProducto == null) 
		{
			lblTipoProducto = new JLabel("Tipo producto:");
		}
		return lblTipoProducto;
	}
	
	private JComboBox<TipoProducto> getCboTipoProducto() 
	{
		if (cboTipoProducto == null) 
		{
			cboTipoProducto = new JComboBox<TipoProducto>();
			cboTipoProducto.setMinimumSize(new Dimension(300,22));
			cboTipoProducto.setMaximumSize(new Dimension(300,22));
			cboTipoProducto.setPreferredSize(new Dimension(300,22));
			cboTipoProducto.setRenderer(new renderTipoProducto());
		}
		return cboTipoProducto;
	}
	
	private JRadioButton getRbCodigoProd() 
	{
		if (rbCodigoProd == null) 
		{
			rbCodigoProd = new JRadioButton("");
		}
		return rbCodigoProd;
	}
	
	private JRadioButton getRbLado() 
	{
		if (rbLado == null)
		{
			rbLado = new JRadioButton("");
		}
		return rbLado;
	}
	
	private JRadioButton getRbModelo()
	{
		if (rbModelo == null) 
		{
			rbModelo = new JRadioButton("");
		}
		return rbModelo;
	}
	
	private JRadioButton getRbTipoProducto() 
	{
		if (rbTipoProducto == null) 
		{
			rbTipoProducto = new JRadioButton("");
		}
		return rbTipoProducto;
	}
	
	public void llenaTiposProducto(List<TipoProducto> lstTiposProductos)
	{
		TipoProducto unTipo = new TipoProducto();
		unTipo.setId(new Integer(-1));
		unTipo.setNombre("Seleccione un tipo de producto");
		cboTipoProducto.addItem(unTipo);
		
		lstTiposProductos.stream().forEach(e -> cboTipoProducto.addItem(e));
	}
	
	public void llenaComboMarca(List<Marca> lstMarcas) 
	{
		Marca unTipo = new Marca();
		unTipo.setId(new Integer(-1));
		unTipo.setNombreMarca("Seleccione una marca");
		cboMarca.addItem(unTipo);
		
		lstMarcas.stream().forEach(e -> cboMarca.addItem(e));
	}
	
	public void llenaComboModelo(List<Modelo> lstModelos) 
	{
		cboModelo.removeAllItems();
		
		Modelo unTipo = new Modelo();
		unTipo.setId(new Integer(-1));
		unTipo.setNombreModelo("Seleccione un modelo");
		cboModelo.addItem(unTipo);
		
		lstModelos.stream().forEach(e -> cboModelo.addItem(e));
	}
	
	public void llenaComboOrientacion(List<OrientacionProducto> lstHorientaciones) 
	{
		OrientacionProducto unTipo = new OrientacionProducto();
		unTipo.setId(new Integer(-1));
		unTipo.setNombre("Seleccione una orientacion del producto");
		cboLado.addItem(unTipo);
		
		lstHorientaciones.stream().forEach(e -> cboLado.addItem(e));
	}
	
	class renderTipoProducto extends GenericRenderer
    {
		private static final long serialVersionUID = 1L;

		public String getTexto(Object val)
        {
			TipoProducto unTipo = (TipoProducto) val;
            return unTipo.getNombre();
        }
    }
	
	class renderOrientacionroducto extends GenericRenderer
    {
		private static final long serialVersionUID = 1L;

		public String getTexto(Object val)
        {
			OrientacionProducto unTipo = (OrientacionProducto) val;
            return unTipo.getNombre();
        }
    }
	
	class renderCboModelo extends GenericRenderer
    {
		private static final long serialVersionUID = 1L;

		public String getTexto(Object val)
        {
			Modelo unTipo = (Modelo) val;
            return unTipo.getNombreModelo();
        }
    }
	
	class renderCboMarca extends GenericRenderer
    {
		private static final long serialVersionUID = 1L;

		public String getTexto(Object val)
        {
			Marca unTipo = (Marca) val;
            return unTipo.getNombreMarca();
        }
    }
	
	class renderCboCaracteristicaPro extends GenericRenderer
    {
		private static final long serialVersionUID = 1L;

		public String getTexto(Object val)
        {
			CaracteristicaProducto unTipo = (CaracteristicaProducto) val;
            return unTipo.getNombre();
        }
    }
	
	private JLabel getLblMarca() 
	{
		if (lblMarca == null) 
		{
			lblMarca = new JLabel("Marca:");
		}
		return lblMarca;
	}
	
	private JComboBox<Marca> getCboMarca() 
	{
		if (cboMarca == null) 
		{
			cboMarca = new JComboBox<Marca>();
			cboMarca.setMinimumSize(new Dimension(300,22));
			cboMarca.setMaximumSize(new Dimension(300,22));
			cboMarca.setPreferredSize(new Dimension(300,22));
			cboMarca.setRenderer(new renderCboMarca());
		}
		return cboMarca;
	}
	
	private JRadioButton getRbMarca() 
	{
		if (rbMarca == null) 
		{
			rbMarca = new JRadioButton("");
		}
		return rbMarca;
	}

	public void eventoNuevo() 
	{
		txtCodigoProducto.setText("");
		
		padre.utilerias.borraTabla(tblDatos);

		cboTipoProducto.setSelectedIndex(0);
		cboLado.setSelectedIndex(0);
		cboMarca.setSelectedIndex(0);
	
		padre.getCtrl().setUnProducto(null);	
	}

	public void eventoBuscar()
	{
		try 
		{
			Producto vo = new Producto();
			
			if (rbCodigoProd.isSelected()) 
				vo.setCodigoProducto(txtCodigoProducto.getText().trim().equalsIgnoreCase("")? null : txtCodigoProducto.getText().trim());
		
			if(rbTipoProducto.isSelected())
			{
				if(cboTipoProducto.getSelectedIndex() == 0)
				{
					padre.dialogo.dialogoMensajeAdvertencia("No ha seleccionado un tipo de producto");
					return;
				}
				vo.setTipoProducto((TipoProducto) cboTipoProducto.getSelectedItem());
			}
			
			if(rbLado.isSelected())
			{
				if(cboLado.getSelectedIndex() == 0)
				{
					padre.dialogo.dialogoMensajeAdvertencia("No ha seleccionado una orientacion de producto");
					return;
				}
				vo.setOrientacionProducto((OrientacionProducto) cboLado.getSelectedItem());
			}
			
			if(rbMarca.isSelected())
			{
				if(cboMarca.getSelectedIndex() == 0)
				{
					padre.dialogo.dialogoMensajeAdvertencia("No ha seleccionado una marca de producto");
					return;
				}
				
				Modelo m = new Modelo();
				m.setStatus(0);
				m.setMarca((Marca) cboMarca.getSelectedItem());
				vo.setModelo(m);
			}

			if(rbModelo.isSelected())
			{
				if(cboModelo.getSelectedIndex() == 0)
				{
					padre.dialogo.dialogoMensajeAdvertencia("No ha seleccionado un modelo de producto");
					return;
				}
				
				vo.setModelo((Modelo) cboModelo.getSelectedItem());
			}
			
			List<Producto> lst = padre.getCtrl().buscaProductosFiltrados(vo);
			
			if(lst.isEmpty())
			{
				padre.dialogo.dialogoMensajeAdvertencia("No se encontraron productos con el filtro seleccionado");
				return;
			}
			
			padre.utilerias.borraTabla(tblDatos);
			
			DefaultTableModel dtm = (DefaultTableModel) getTblDatos().getModel();
			lst.forEach(e -> dtm.addRow(e.toVector()));
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			padre.dialogo.dialogoMensajeError("Ocurrio un error al buscar los productos");
		}
	}

	@SuppressWarnings("unchecked")
	public void eventoImprimir() 
	{
		try 
		{
			LinkedHashMap<String, String> encabezado = UtileriasCommonFrame.generaEncabezadostandar(padre.getTitle(), "MBECERRA");
			
			DefaultTableModel dtmImp = new DefaultTableModel();
			DefaultTableModel dtm = (DefaultTableModel) getTblDatos().getModel();
			
			Vector<Vector<Object>> dataVector = dtm.getDataVector();
			if(dataVector.isEmpty())
			{
				padre.dialogo.dialogoMensajeAdvertencia("No datos para exportar");
				return;
			}
			
			String columns[] = {"NOMBRE DE PRODUCTO", "CODIGO", "TIPO PRODUCTO", "LADO", "MARCA", "MODELO", "CARACTERISTICA","STATUS"};
			
			dtmImp.setColumnIdentifiers(columns);
			
			dataVector.stream().forEach( e -> dtmImp.addRow(new Vector<Object>(e.subList(0, e.size() -1))));
			
			SaveTableModel.getInstance().sendTableToFile(dtmImp, encabezado);
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			padre.dialogo.dialogoMensajeError("Ocurrio un error al imprimir");
		}
	}

}
