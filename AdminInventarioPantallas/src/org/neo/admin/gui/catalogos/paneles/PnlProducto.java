package org.neo.admin.gui.catalogos.paneles;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ItemEvent;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import org.neo.admin.gui.catalogos.FrmProducto;
import org.neo.admin.gui.infraestructura.EjecutaAccion;
import org.neo.admin.gui.infraestructura.EjecutaProceso;
import org.neo.admin.gui.infraestructura.GenericRenderer;
import org.neo.admin.gui.infraestructura.JUpperCaseField;
import org.neo.admin.gui.infraestructura.SaveTableModel;
import org.neo.admin.gui.infraestructura.UtileriasCommonFrame;

import entidades.hibernate.catalogos.entidades.CaracteristicaProducto;
import entidades.hibernate.catalogos.entidades.Marca;
import entidades.hibernate.catalogos.entidades.Modelo;
import entidades.hibernate.catalogos.entidades.OrientacionProducto;
import entidades.hibernate.catalogos.entidades.Producto;
import entidades.hibernate.catalogos.entidades.ProductoTaller;
import entidades.hibernate.catalogos.entidades.ProductoTallerPK;
import entidades.hibernate.catalogos.entidades.Taller;
import entidades.hibernate.catalogos.entidades.TipoProducto;
import sesion.infraestructura.utilerias.ImprimeConsola;
import javax.swing.JCheckBox;

public class PnlProducto extends JPanel
{
	private static final long serialVersionUID = 1L;

	private JPanel pnlCampos;;
	private JPanel pnlTaller;
	private JScrollPane spTabla;
	private JUpperCaseField txtDescripcion;
	private JUpperCaseField txtCodigoProducto;
	private JTable tblDatos;
	private JLabel lblDescripcion;
	private JLabel lblMarca;
	private JLabel lblModelo;
	private JLabel lblTipoProducto;
	private JLabel lblCaracteristicaProd;
	private JLabel lblTaller;
	private JComboBox<OrientacionProducto> cboLado;
	private JComboBox<CaracteristicaProducto> cboCaracteristicaProd;
	private JComboBox<Taller> cboTaller;
	private JComboBox<TipoProducto> cboTipoProducto;
	private JComboBox<Marca> cboMarca;
	private JComboBox<Modelo> cboModelo;
	private JButton cmdAgregar;
	private JButton cmdQuitar;
	
	private FrmProducto padre;
	private JCheckBox chkActivo;
	
	public PnlProducto(FrmProducto padre) 
	{
		this.padre = padre;
		initialize();
		addListeners();
	}
	
	private void addListeners() 
	{
		getCboMarca().addItemListener(e -> seleccionComboMarca(e));
		getCmdAgregar().addActionListener(e -> eventoAgregar());
		getCmdQuitar().addActionListener(e -> eventoQuitar());
		getTxtCodigoProducto().addActionListener(e -> eventoTxtCodProducto());
	}
	
	private void eventoTxtCodProducto() 
	{
		EjecutaProceso.ejecutaAccion(new EjecutaAccion() 
		{
			@Override
			public void metodoAEjecutar() 
			{
				padre.buscar();
			}
			
			@Override
			public void finalizar(){}
		}, padre);
	}

	public void eventoNuevo() 
	{
		txtDescripcion.setText("");
		txtCodigoProducto.setText("");
		
		padre.utilerias.borraTabla(tblDatos);

		cboTipoProducto.setSelectedIndex(0);
		cboLado.setSelectedIndex(0);
		cboCaracteristicaProd.setSelectedIndex(0);
		cboTaller.setSelectedIndex(0);
		cboMarca.setSelectedIndex(0);
	
		padre.getCtrl().setUnProducto(null);	
	}

	@SuppressWarnings("unchecked")
	public void eventoGuardar() 
	{
		try 
		{
			if(!validaDatosFormulario())
				return;
			
			Producto vo = new Producto();
			
			if(padre.getCtrl().getUnProducto() != null)
				vo = padre.getCtrl().getUnProducto();
				
			vo.setNombre(txtDescripcion.getText().trim());
			vo.setCodigoProducto(txtCodigoProducto.getText().trim());
			vo.setTipoProducto((TipoProducto) cboTipoProducto.getSelectedItem());
			vo.setOrientacionProducto((OrientacionProducto)cboLado.getSelectedItem());
			vo.setModelo((Modelo)cboModelo.getSelectedItem());
			vo.setCaracteristicaProducto((CaracteristicaProducto) cboCaracteristicaProd.getSelectedItem());
			vo.setStatus(chkActivo.isSelected()? 1 : 0);
			vo.setDateCreate(new Date());
			vo.setUserCreate(1);
			
			DefaultTableModel dtm = (DefaultTableModel) getTblDatos().getModel();
			Vector<Vector<Object>> dv = dtm.getDataVector();
			
			List<ProductoTaller> lst = new ArrayList<ProductoTaller>();
			
			for (Vector<Object> vec : dv) 
			{
				ProductoTaller voP = (ProductoTaller) vec.get(vec.size()-1);
				voP.getPk().setProducto(vo);
				lst.add(voP);
			}
			
			vo.setLstProductoTaller(lst);
			
			if(vo.getId() == null)
			{
				padre.getCtrl().guardaEntidad(vo);
				padre.dialogo.dialogoMensaje("Se guardo correctamente la informacion");
			}
			else
			{
				padre.getCtrl().modificaEntidad(vo);
				padre.dialogo.dialogoMensaje("Se actualizo correctamente la informacion");
			}

			eventoNuevo();
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			padre.dialogo.dialogoMensajeError("Ocurrio un problema al guardar");
		}
	}

	private boolean validaDatosFormulario() throws Exception 
	{
		if(getTxtDescripcion().getText().trim().equalsIgnoreCase("")) 
		{
			padre.dialogo.dialogoMensajeAdvertencia("No se ha dado un nombre de producto");
			return false;
		}
		
		if(getTxtCodigoProducto().getText().trim().equalsIgnoreCase("")) 
		{
			padre.dialogo.dialogoMensajeAdvertencia("No se ha dado un codigo de producto");
			return false;
		}
		
		if(padre.getCtrl().getUnProducto() != null)
		{
			if(! padre.getCtrl().getUnProducto().getCodigoProducto().equalsIgnoreCase(getTxtCodigoProducto().getText().trim()))
			{
				Producto p = new Producto();
				p.setCodigoProducto(getTxtCodigoProducto().getText().trim());
				p = padre.getCtrl().buscaProductoXclave(p);
				
				if(p != null)
				{
					padre.dialogo.dialogoMensajeAdvertencia("El codigo de producto ya existe, ingresar otro diferente");
					padre.getCtrl().setUnProducto(null);
					return false;
				}
			}
		}
		else
		{
			Producto p = new Producto();
			p.setCodigoProducto(getTxtCodigoProducto().getText().trim());
			p = padre.getCtrl().buscaProductoXclave(p);
			
			if(p != null)
			{
				padre.dialogo.dialogoMensajeAdvertencia("El codigo de producto ya existe, ingresar otro diferente");
				padre.getCtrl().setUnProducto(null);
				return false;
			}
		}
		
		if(cboTipoProducto.getSelectedIndex() == 0)
		{
			padre.dialogo.dialogoMensajeAdvertencia("No se ha seleccionado un tipo de producto");
			return false;
		}
		
		if(cboLado.getSelectedIndex() == 0)
		{
			padre.dialogo.dialogoMensajeAdvertencia("No se ha seleccionado un lado de producto");
			return false;
		}
		
		if(cboMarca.getSelectedIndex() == 0)
		{
			padre.dialogo.dialogoMensajeAdvertencia("No se ha seleccionado una marca de producto");
			return false;
		}
		
		if(cboModelo.getSelectedIndex() == 0)
		{
			padre.dialogo.dialogoMensajeAdvertencia("No se ha seleccionado un modelo de producto");
			return false;
		}
		
		if(cboCaracteristicaProd.getSelectedIndex() == 0)
		{
			padre.dialogo.dialogoMensajeAdvertencia("No se ha seleccionado la caracteristica de producto");
			return false;
		}
		
		DefaultTableModel dtm = (DefaultTableModel) getTblDatos().getModel();
		if(dtm.getDataVector().isEmpty())
		{
			padre.dialogo.dialogoMensajeAdvertencia("No se ha agregado taller(es) para el proceso de elaboracion del producto");
			return false;
		}
		
		return true;
	}

	@SuppressWarnings("unchecked")
	private void eventoAgregar()
	{
		try 
		{
			if(cboTaller.getSelectedIndex() == 0)
			{
				padre.dialogo.dialogoMensajeAdvertencia("Seleccione un taller");
				return;
			}
			
			Taller t = (Taller) cboTaller.getSelectedItem();
			
			DefaultTableModel dtm = (DefaultTableModel) getTblDatos().getModel();
			Vector<Vector<Object>> dv = dtm.getDataVector();
			
			boolean existe = dv.stream().anyMatch(e -> ((ProductoTaller)  e.get(e.size()-1)).getPk().getTaller().getId().intValue() == t.getId().intValue());
			if(existe)
			{
				padre.dialogo.dialogoMensajeAdvertencia("Ya existe agregado el taller seleccionado");
				return;
			}
			
			ProductoTaller pt = new ProductoTaller();
			ProductoTallerPK pk = new ProductoTallerPK();
			pk.setTaller(t);
			pk.setProducto(padre.getCtrl().getUnProducto());
			pt.setPk(pk);
			pt.setStatus(new Integer(1));
			pt.setDateCreate(new Date());
			pt.setUserCreate(1);
			
			dtm.addRow(pt.toVectoPnlProducto());
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			padre.dialogo.dialogoMensajeError("Ocurrio un problema al agregar");
		}
	}

	public void eventoQuitar()
	{
		try 
		{
			int row = getTblDatos().getSelectedRow();
			if(row < 0)
			{
				padre.dialogo.dialogoMensajeAdvertencia("No ha seleccionado un taller de la tabla");
				return;
			}

			ProductoTaller pt = (ProductoTaller) getTblDatos().getValueAt(row, getTblDatos().getColumnModel().getColumnIndex("OBJ"));
			
			if(padre.getCtrl().getUnProducto() != null)
			{
				padre.getCtrl().eliminaEntidad(pt);
				padre.getCtrl().getUnProducto().getLstProductoTaller().remove(pt);
			}
			
			DefaultTableModel dtm = (DefaultTableModel) getTblDatos().getModel();
			dtm.removeRow(row);
		} 
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			padre.dialogo.dialogoMensajeError("Ocurrio un error en el sistema al quitar el taller");
		}
	}
	
	public void eventoBuscar() 
	{
		try 
		{
			if(getTxtCodigoProducto().getText().trim().equalsIgnoreCase(""))
			{
				padre.dialogo.dialogoMensajeAdvertencia("No ha ingresado un codigo de producto");
				return;
			}
			
			Producto p = new Producto();
			p.setCodigoProducto(getTxtCodigoProducto().getText().trim());
			p = padre.getCtrl().buscaProductoXclave(p);
		
			if(p == null)
			{
				padre.dialogo.dialogoMensajeAdvertencia("No se encontro un producto con la clave ingresada");
				eventoNuevo();
				return;
			}
		
			padre.getCtrl().setUnProducto(p);
			muestraDetalleProducto();
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			padre.dialogo.dialogoMensajeError("Ocurrio un problema al buscar el codigo de producto");
		}
	}
	
	public void muestraDetalleProducto() 
	{
		padre.utilerias.borraTabla(tblDatos);
		
		txtDescripcion.setText(padre.getCtrl().getUnProducto().getNombre());
		txtCodigoProducto.setText(padre.getCtrl().getUnProducto().getCodigoProducto());
		cboTipoProducto.setSelectedItem(padre.getCtrl().getUnProducto().getTipoProducto());
		cboLado.setSelectedItem(padre.getCtrl().getUnProducto().getOrientacionProducto());
		cboMarca.setSelectedItem(padre.getCtrl().getUnProducto().getModelo().getMarca());
		cboModelo.setSelectedItem(padre.getCtrl().getUnProducto().getModelo());
		cboCaracteristicaProd.setSelectedItem(padre.getCtrl().getUnProducto().getCaracteristicaProducto());
		
		chkActivo.setSelected(padre.getCtrl().getUnProducto().getStatus().intValue() == 1? true : false);
	
		DefaultTableModel dtm = (DefaultTableModel) getTblDatos().getModel();
		padre.getCtrl().getUnProducto().getLstProductoTaller().stream().forEach(e -> dtm.addRow(e.toVectoPnlProducto()));
		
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
	
	public void llenaComboHorientacion(List<OrientacionProducto> lstHorientaciones) 
	{
		OrientacionProducto unTipo = new OrientacionProducto();
		unTipo.setId(new Integer(-1));
		unTipo.setNombre("Seleccione una orientacion del producto");
		cboLado.addItem(unTipo);
		
		lstHorientaciones.stream().forEach(e -> cboLado.addItem(e));
	}

	public void llenaTiposProducto(List<TipoProducto> lstTiposProductos)
	{
		TipoProducto unTipo = new TipoProducto();
		unTipo.setId(new Integer(-1));
		unTipo.setNombre("Seleccione un tipo de producto");
		cboTipoProducto.addItem(unTipo);
		
		lstTiposProductos.stream().forEach(e -> cboTipoProducto.addItem(e));
	}

	public void llenaCaracteristicaProducto(List<CaracteristicaProducto> lstCaracteristicas) 
	{
		CaracteristicaProducto unTipo = new CaracteristicaProducto();
		unTipo.setId(new Integer(-1));
		unTipo.setNombre("Seleccione una caracteristica del producto");
		cboCaracteristicaProd.addItem(unTipo);
		
		lstCaracteristicas.stream().forEach(e -> cboCaracteristicaProd.addItem(e));
	}
	
	public void llenaComboTaller(List<Taller> lstTalleres) 
	{
		Taller unTipo = new Taller();
		unTipo.setId(new Integer(-1));
		unTipo.setNombreTaller("Seleccione un taller");
		cboTaller.addItem(unTipo);
		
		lstTalleres.stream().forEach(e -> cboTaller.addItem(e));
	}
	
	private void initialize() 
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		setLayout(gridBagLayout);
		
		GridBagConstraints gbc_pnlCampos = new GridBagConstraints();
		gbc_pnlCampos.insets = new Insets(5, 5, 5, 5);
		gbc_pnlCampos.fill = GridBagConstraints.HORIZONTAL;
		gbc_pnlCampos.gridx = 0;
		gbc_pnlCampos.gridy = 0;
		gbc_pnlCampos.gridwidth = 2;
		add(getPnlCampos(), gbc_pnlCampos);
		GridBagConstraints gbc_pnlTaller = new GridBagConstraints();
		gbc_pnlTaller.insets = new Insets(5, 5, 5, 5);
		gbc_pnlTaller.fill = GridBagConstraints.BOTH;
		gbc_pnlTaller.gridx = 0;
		gbc_pnlTaller.gridy = 1;
		gbc_pnlTaller.weighty = 1.0;
		gbc_pnlTaller.weightx = 1.0;
		add(getPnlTaller(), gbc_pnlTaller);
		
		GridBagConstraints gbc_spTabla = new GridBagConstraints();
		gbc_spTabla.insets = new Insets(5, 5, 5, 5);
		gbc_spTabla.fill = GridBagConstraints.BOTH;
		gbc_spTabla.gridx = 1;
		gbc_spTabla.gridy = 1;
		gbc_spTabla.weighty = 2.0;
		gbc_spTabla.weightx = 2.0;
		add(getSpTabla(), gbc_spTabla);
		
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
			
			lblDescripcion = new JLabel("Nombre de producto:");
			GridBagConstraints gbc_lblDescripcion = new GridBagConstraints();
			gbc_lblDescripcion.insets = new Insets(5,5,5,5);
			gbc_lblDescripcion.anchor = GridBagConstraints.EAST;
			gbc_lblDescripcion.gridx = 0;
			gbc_lblDescripcion.gridy = 0;
			pnlCampos.add(lblDescripcion, gbc_lblDescripcion);
			
			GridBagConstraints gbc_txtDescripcion = new GridBagConstraints();
			gbc_txtDescripcion.insets = new Insets(5, 5, 5, 5);
			gbc_txtDescripcion.fill = GridBagConstraints.WEST;
			gbc_txtDescripcion.gridx = 1;
			gbc_txtDescripcion.gridy = 0;
			pnlCampos.add(getTxtDescripcion(), gbc_txtDescripcion);
			
			JLabel lblCodigoPro = new JLabel("Codigo de producto:");
			GridBagConstraints gbc_lblCodigoPro = new GridBagConstraints();
			gbc_lblCodigoPro.anchor = GridBagConstraints.EAST;
			gbc_lblCodigoPro.insets = new Insets(5, 5, 5, 5);
			gbc_lblCodigoPro.gridx = 0;
			gbc_lblCodigoPro.gridy = 1;
			pnlCampos.add(lblCodigoPro, gbc_lblCodigoPro);
			
			GridBagConstraints gbc_txtCodigoProducto = new GridBagConstraints();
			gbc_txtCodigoProducto.anchor = GridBagConstraints.WEST;
			gbc_txtCodigoProducto.insets = new Insets(5, 5, 5, 5);
			gbc_txtCodigoProducto.gridx = 1;
			gbc_txtCodigoProducto.gridy = 1;
			pnlCampos.add(getTxtCodigoProducto(), gbc_txtCodigoProducto);
			GridBagConstraints gbc_lblTipoProducto = new GridBagConstraints();
			gbc_lblTipoProducto.anchor = GridBagConstraints.EAST;
			gbc_lblTipoProducto.insets = new Insets(5, 5, 5, 5);
			gbc_lblTipoProducto.gridx = 0;
			gbc_lblTipoProducto.gridy = 2;
			pnlCampos.add(getLblTipoProducto(), gbc_lblTipoProducto);
			GridBagConstraints gbc_cboTipoProducto = new GridBagConstraints();
			gbc_cboTipoProducto.anchor = GridBagConstraints.WEST;
			gbc_cboTipoProducto.insets = new Insets(5, 5, 5, 5);
			gbc_cboTipoProducto.gridx = 1;
			gbc_cboTipoProducto.gridy = 2;
			pnlCampos.add(getCboTipoProducto(), gbc_cboTipoProducto);
			
			JLabel lblLado = new JLabel("Lado:");
			GridBagConstraints gbc_lblLado = new GridBagConstraints();
			gbc_lblLado.anchor = GridBagConstraints.EAST;
			gbc_lblLado.insets = new Insets(5, 5, 5, 5);
			gbc_lblLado.gridx = 0;
			gbc_lblLado.gridy = 3;
			pnlCampos.add(lblLado, gbc_lblLado);
			
			GridBagConstraints gbc_txtLado = new GridBagConstraints();
			gbc_txtLado.anchor = GridBagConstraints.WEST;
			gbc_txtLado.gridx = 1;
			gbc_txtLado.gridy = 3;
			gbc_txtLado.insets = new Insets(5, 5, 5, 5);
			pnlCampos.add(getCboLado(), gbc_txtLado);
			GridBagConstraints gbc_lblMarca = new GridBagConstraints();
			gbc_lblMarca.anchor = GridBagConstraints.EAST;
			gbc_lblMarca.insets = new Insets(5,5,5,5);
			gbc_lblMarca.gridx = 0;
			gbc_lblMarca.gridy = 4;
			pnlCampos.add(getLblMarca(), gbc_lblMarca);
			GridBagConstraints gbc_cboMarca = new GridBagConstraints();
			gbc_cboMarca.insets = new Insets(5,5,5,5);
			gbc_cboMarca.anchor = GridBagConstraints.WEST;
			gbc_cboMarca.gridx = 1;
			gbc_cboMarca.gridy = 4;
			pnlCampos.add(getCboMarca(), gbc_cboMarca);
			
			GridBagConstraints gbc_lblModelo = new GridBagConstraints();
			gbc_lblModelo.anchor = GridBagConstraints.EAST;
			gbc_lblModelo.insets = new Insets(5, 5, 5, 5);
			gbc_lblModelo.gridx = 0;
			gbc_lblModelo.gridy = 5;
			pnlCampos.add(getLblModelo(), gbc_lblModelo);
			
			GridBagConstraints gbc_cboModelo = new GridBagConstraints();
			gbc_cboModelo.anchor = GridBagConstraints.WEST;
			gbc_cboModelo.insets = new Insets(5, 5, 5, 5);
			gbc_cboModelo.gridx = 1;
			gbc_cboModelo.gridy = 5;
			pnlCampos.add(getCboModelo(), gbc_cboModelo);
			
			GridBagConstraints gbc_lblCaracteristicaProd = new GridBagConstraints();
			gbc_lblCaracteristicaProd.anchor = GridBagConstraints.EAST;
			gbc_lblCaracteristicaProd.insets = new Insets(5, 5, 5, 5);
			gbc_lblCaracteristicaProd.gridx = 0;
			gbc_lblCaracteristicaProd.gridy = 6;
			pnlCampos.add(getLblCaracteristicaProd(), gbc_lblCaracteristicaProd);
			
			GridBagConstraints gbc_cboCaracteristicaProd = new GridBagConstraints();
			gbc_cboCaracteristicaProd.anchor = GridBagConstraints.WEST;
			gbc_cboCaracteristicaProd.insets = new Insets(5, 5, 5, 5);
			gbc_cboCaracteristicaProd.gridx = 1;
			gbc_cboCaracteristicaProd.gridy = 6;
			pnlCampos.add(getCboCaracteristicaProd(), gbc_cboCaracteristicaProd);
			
			pnlCampos.setBorder(BorderFactory.createLineBorder(Color.YELLOW));

			GridBagConstraints gbc_chkActivo = new GridBagConstraints();
			gbc_chkActivo.anchor = GridBagConstraints.WEST;
			gbc_chkActivo.insets = new Insets(5, 5, 5, 5);
			gbc_chkActivo.gridx = 1;
			gbc_chkActivo.gridy = 7;
			pnlCampos.add(getChkActivo(), gbc_chkActivo);

		}
		
		return pnlCampos;
	}
	
	public JScrollPane getSpTabla() 
	{
		if(spTabla == null)
		{
			spTabla = new JScrollPane();
			spTabla.setViewportView(getTblDatos());
			spTabla.setBorder(BorderFactory.createLoweredSoftBevelBorder());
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
			
			String columns[] = {"TALLLER","OBJ"};
			
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(columns);
			
			tblDatos.setModel(dtm);
			tblDatos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			
			UtileriasCommonFrame.ocultaColumna(tblDatos, tblDatos.getColumnModel().getColumnIndex("OBJ"));
			
		}
		
		return tblDatos;
	}
	
	public JUpperCaseField getTxtDescripcion() 
	{
		if(txtDescripcion == null)
		{
			txtDescripcion = new JUpperCaseField();
			txtDescripcion.setMinimumSize(new Dimension(450,22));
			txtDescripcion.setMaximumSize(new Dimension(450,22));
			txtDescripcion.setPreferredSize(new Dimension(450,22));
		}
		return txtDescripcion;
	}
	
	public JUpperCaseField getTxtCodigoProducto()
	{
		if(txtCodigoProducto == null)
		{
			txtCodigoProducto = new JUpperCaseField();
			txtCodigoProducto.setMinimumSize(new Dimension(300,22));
			txtCodigoProducto.setMaximumSize(new Dimension(300,22));
			txtCodigoProducto.setPreferredSize(new Dimension(300,22));
			txtCodigoProducto.setToolTipText("ENTER para realizar busqueda");
		}
		return txtCodigoProducto;
	}
	
	public JComboBox<OrientacionProducto> getCboLado() 
	{
		if(cboLado == null)
		{
			cboLado = new JComboBox<OrientacionProducto>();
			cboLado.setMinimumSize(new Dimension(300,24));
			cboLado.setMaximumSize(new Dimension(300,24));
			cboLado.setPreferredSize(new Dimension(300,24));
			cboLado.setRenderer(new renderHorientacionroducto());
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
			cboModelo.setMinimumSize(new Dimension(300,24));
			cboModelo.setMaximumSize(new Dimension(300,24));
			cboModelo.setPreferredSize(new Dimension(300,24));
			cboModelo.setRenderer(new renderCboModelo());
			
		}
		return cboModelo;
	}
	
	private JLabel getLblCaracteristicaProd() 
	{
		if (lblCaracteristicaProd == null) 
		{
			lblCaracteristicaProd = new JLabel("Caracteristica producto:");
		}
		return lblCaracteristicaProd;
	}
	
	private JComboBox<CaracteristicaProducto> getCboCaracteristicaProd() 
	{
		if (cboCaracteristicaProd == null) 
		{
			cboCaracteristicaProd = new JComboBox<CaracteristicaProducto>();
			cboCaracteristicaProd.setMinimumSize(new Dimension(300,24));
			cboCaracteristicaProd.setMaximumSize(new Dimension(300,24));
			cboCaracteristicaProd.setPreferredSize(new Dimension(300,24));
			cboCaracteristicaProd.setRenderer(new renderCboCaracteristicaPro());
		}
		return cboCaracteristicaProd;
	}
	
	private JPanel getPnlTaller() 
	{
		if (pnlTaller == null) 
		{
			pnlTaller = new JPanel();
			GridBagLayout gbl_pnlTaller = new GridBagLayout();
			pnlTaller.setLayout(gbl_pnlTaller);
			GridBagConstraints gbc_lblTaller = new GridBagConstraints();
			gbc_lblTaller.insets = new Insets(5,5,5,5);
			gbc_lblTaller.gridx = 0;
			gbc_lblTaller.gridy = 0;
			pnlTaller.add(getLblTaller(), gbc_lblTaller);
			GridBagConstraints gbc_cboTaller = new GridBagConstraints();
			gbc_cboTaller.insets = new Insets(5,5,5,5);
			gbc_cboTaller.fill = GridBagConstraints.HORIZONTAL;
			gbc_cboTaller.gridx = 0;
			gbc_cboTaller.gridy = 1;
			pnlTaller.add(getCboTaller(), gbc_cboTaller);
			GridBagConstraints gbc_btnAgregar = new GridBagConstraints();
			gbc_cboTaller.fill = GridBagConstraints.HORIZONTAL;
			gbc_btnAgregar.insets = new Insets(5,5,5,5);
			gbc_btnAgregar.gridx = 0;
			gbc_btnAgregar.gridy = 2;
			pnlTaller.add(getCmdAgregar(), gbc_btnAgregar);
			GridBagConstraints gbc_btnQuitar = new GridBagConstraints();
			gbc_btnQuitar.insets = new Insets(5,5,5,5);
			gbc_btnQuitar.gridx = 0;
			gbc_btnQuitar.gridy = 3;
			pnlTaller.add(getCmdQuitar(), gbc_btnQuitar);
			
			pnlTaller.setBorder(BorderFactory.createLoweredSoftBevelBorder());
		}
		return pnlTaller;
	}
	
	private JLabel getLblTaller() 
	{
		if (lblTaller == null) 
		{
			lblTaller = new JLabel("Taller:");
		}
		return lblTaller;
	}
	
	private JComboBox<Taller> getCboTaller() 
	{
		if (cboTaller == null) 
		{
			cboTaller = new JComboBox<Taller>();
			cboTaller.setMinimumSize(new Dimension(200,22));
			cboTaller.setMaximumSize(new Dimension(200,22));
			cboTaller.setPreferredSize(new Dimension(200,22));
			cboTaller.setRenderer(new renderCboTalleres());
		}
		return cboTaller;
	}
	
	private JButton getCmdAgregar() 
	{
		if (cmdAgregar == null) 
		{
			cmdAgregar = new JButton("+");
			cmdAgregar.setToolTipText("Agregar taller");
		}
		return cmdAgregar;
	}
	
	private JButton getCmdQuitar() 
	{
		if (cmdQuitar == null) 
		{
			cmdQuitar = new JButton("-");
			cmdQuitar.setToolTipText("Quitar taller");
		}
		return cmdQuitar;
	}
	
	private JLabel getLblTipoProducto() 
	{
		if (lblTipoProducto == null) 
		{
			lblTipoProducto = new JLabel("Tipo de producto:");
		}
		return lblTipoProducto;
	}
	private JComboBox<TipoProducto> getCboTipoProducto() 
	{
		if (cboTipoProducto == null) 
		{
			cboTipoProducto = new JComboBox<TipoProducto>();
			cboTipoProducto.setMinimumSize(new Dimension(300,24));
			cboTipoProducto.setMaximumSize(new Dimension(300,24));
			cboTipoProducto.setPreferredSize(new Dimension(300,24));
			cboTipoProducto.setRenderer(new renderCboTipoProducto());
		}
		return cboTipoProducto;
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
			cboMarca.setMinimumSize(new Dimension(300,24));
			cboMarca.setMaximumSize(new Dimension(300,24));
			cboMarca.setPreferredSize(new Dimension(300,24));
			cboMarca.setRenderer(new renderCboMarca());
		}
		return cboMarca;
	}
	
	class renderCboTipoProducto extends GenericRenderer
    {
		private static final long serialVersionUID = 1L;

		public String getTexto(Object val)
        {
			TipoProducto unTipo = (TipoProducto) val;
            return unTipo.getNombre();
        }
    }

	class renderHorientacionroducto extends GenericRenderer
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

	class renderCboTalleres extends GenericRenderer
    {
		private static final long serialVersionUID = 1L;

		public String getTexto(Object val)
        {
			Taller unTipo = (Taller) val;
            return unTipo.getNombreTaller();
        }
    }
	
	private JCheckBox getChkActivo() 
	{
		if (chkActivo == null) 
		{
			chkActivo = new JCheckBox("Activo");
		}
		return chkActivo;
	}

	@SuppressWarnings("unchecked")
	public void eventoImprimir() 
	{
		try 
		{
			LinkedHashMap<String, String> encabezado = UtileriasCommonFrame.generaEncabezadostandar(padre.getTitle(), "MBECERRA");
			
			encabezado.put("NOMBRE DE PRODUCTO:", getTxtDescripcion().getText().trim());
			encabezado.put("CODIGO DE PRODUCTO:", getTxtCodigoProducto().getText().trim());
			encabezado.put("TIPO DE PRODUCTO:", ((TipoProducto) getCboTipoProducto().getSelectedItem()).getNombre());
			encabezado.put("LADO:", ((OrientacionProducto) getCboLado().getSelectedItem()).getNombre());
			encabezado.put("MARCA:", ((Marca) getCboMarca().getSelectedItem()).getNombreMarca());
			encabezado.put("MODELO:", ((Modelo) getCboModelo().getSelectedItem()).getNombreModelo());
			encabezado.put("CARACTERISTICA:", ((CaracteristicaProducto) getCboCaracteristicaProd().getSelectedItem()).getNombre());
			encabezado.put("STATUS:", chkActivo.isSelected()? "ACTIVO" : "INACTIVO");
			
			DefaultTableModel dtmImp = new DefaultTableModel();
			DefaultTableModel dtm = (DefaultTableModel) getTblDatos().getModel();
			
			Vector<Vector<Object>> dataVector = dtm.getDataVector();
			if(dataVector.isEmpty())
			{
				padre.dialogo.dialogoMensajeAdvertencia("No datos para exportar");
				return;
			}
			
			String columns[] = {"TALLER:"};
			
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
