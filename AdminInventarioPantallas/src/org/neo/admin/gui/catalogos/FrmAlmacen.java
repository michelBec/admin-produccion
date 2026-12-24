package org.neo.admin.gui.catalogos;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Vector;

import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import org.admin.ctrl.catalogos.CtrlAlmacen;
import org.neo.admin.gui.infraestructura.CommonIFrame;
import org.neo.admin.gui.infraestructura.JIntegerField;
import org.neo.admin.gui.infraestructura.JUpperCaseField;
import org.neo.admin.gui.infraestructura.SaveTableModel;
import org.neo.admin.gui.infraestructura.UtileriasCommonFrame;

import entidades.hibernate.catalogos.entidades.Almacen;
import entidades.hibernate.catalogos.entidades.Empleado;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class FrmAlmacen extends CommonIFrame 
{
	private static final long serialVersionUID = 1L;
	private JPanel pnlCampos;
	private JScrollPane spTabla;
	private JLabel lblNombreAlmacen;
	private JUpperCaseField txtNombreAlmacen;
	private JTable tblDatos;
	private JLabel lblDireccion;
	private JUpperCaseField txtDireccion;
	private JLabel lblTel1;
	private JIntegerField txtTelefono1;
	private JLabel lblTel2;
	private JIntegerField txtTelefono2;
	private JCheckBox chkActivo;
	
	private CtrlAlmacen ctrl = new CtrlAlmacen();
	
	public FrmAlmacen() 
	{
		initialize();
		inicioPrograma("ALMACENES MEC", null);
	}
	
	@Override
	public void inicioPrograma(String titulo, Empleado emp) 
	{
		setTitle(titulo);
		setSize(new Dimension(700,500));
		menu.inhabilitaBotones(true, false, true, true, false);
		addListeners();
		iniciaPantalla();
	}

	private void addListeners() 
	{
		getTblDatos().addMouseListener(new MouseAdapter() 
		{
			@Override
			public void mouseReleased(MouseEvent e) 
			{
				eventoSeleccionTabla();
			}
		});
	}
	
	protected void eventoSeleccionTabla() 
	{
		try 
		{
			int row = getTblDatos().getSelectedRow();
			if(row < 0)
			{
				dialogo.dialogoMensajeAdvertencia("No ha seleccionado un registro de la tabla");
				return;
			}
			
			Almacen vo = (Almacen) getTblDatos().getValueAt(row, getTblDatos().getColumnModel().getColumnIndex("OBJ"));
			
			txtNombreAlmacen.setText(vo.getNombreAlmacen());
			txtDireccion.setText(vo.getDireccionAlmacen());
			txtTelefono1.setInteger(vo.getTelefono1());
			txtTelefono2.setInteger(vo.getTelefono2());
			chkActivo.setSelected(vo.getStatus() == 1 ? true : false);
		} 
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			dialogo.dialogoMensajeError("Ocurrio un error al seleccionar el registro");
		}
	}
	
	@Override
	public void nuevo() 
	{
		txtNombreAlmacen.setText("");
		txtDireccion.setText("");
		txtTelefono1.setInteger(null);
		txtTelefono2.setInteger(null);
		chkActivo.setSelected(true);
		getTblDatos().clearSelection();
	}
	
	@Override
	public void guardar() 
	{
		try 
		{
			if(txtNombreAlmacen.getText().trim().equalsIgnoreCase(""))
			{
				dialogo.dialogoMensajeAdvertencia("Ingrese el nombre del taller");
				return;
			}
			
			int row = getTblDatos().getSelectedRow();
			if(row < 0)
				guardaNuevo();
			else
				guardaModif(row);
		} 
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			dialogo.dialogoMensajeError("Ocurrio un error guardar la informacion");
		}
	}
	
	private void guardaModif(int row) throws Exception
	{
		Almacen vo = (Almacen) getTblDatos().getValueAt(row, getTblDatos().getColumnModel().getColumnIndex("OBJ"));
		
		if(!vo.getNombreAlmacen().equalsIgnoreCase(txtNombreAlmacen.getText().trim().toUpperCase()))
		{
			boolean continuar = validaNombre();
			if(!continuar)
			{
				dialogo.dialogoMensajeAdvertencia("El nombre de taller ya existe, ingrese uno diferente");
				return;
			}
		}
		
		vo.setNombreAlmacen(txtNombreAlmacen.getText().toUpperCase().trim());
		vo.setDireccionAlmacen(txtDireccion.getText().toUpperCase().trim());
		vo.setTelefono1(txtTelefono1.getInteger() == null || txtTelefono1.getInteger().intValue() == 0? null : txtTelefono1.getInteger());
		vo.setTelefono2(txtTelefono2.getInteger() == null || txtTelefono2.getInteger().intValue() == 0? null : txtTelefono2.getInteger());
		vo.setStatus(chkActivo.isSelected()? 1 : 0);
		vo.setUserModif(1);
		vo.setDateModif(new Date());
		
		ctrl.modificaEntidad(vo);
		dialogo.dialogoMensaje("Se actualizo correctamente");
		iniciaPantalla();
	}

	private void guardaNuevo() throws Exception
	{
		boolean continuar = validaNombre();
		if(!continuar)
		{
			dialogo.dialogoMensajeAdvertencia("El nombre de taller ya existe, ingrese uno diferente");
			return;
		}
		
		Almacen vo = new Almacen();
		vo.setNombreAlmacen(txtNombreAlmacen.getText().trim());
		vo.setDireccionAlmacen(txtDireccion.getText().toUpperCase().trim());
		vo.setTelefono1(txtTelefono1.getInteger() == null || txtTelefono1.getInteger().intValue() == 0? null : txtTelefono1.getInteger());
		vo.setTelefono2(txtTelefono2.getInteger() == null || txtTelefono2.getInteger().intValue() == 0? null : txtTelefono2.getInteger());
		vo.setStatus(chkActivo.isSelected()? 1 : 0);
		vo.setUserCreate(1);
		vo.setDateCreate(new Date());
		
		ctrl.guardaEntidad(vo);
		dialogo.dialogoMensaje("Guardado exitoso");
		iniciaPantalla();
	}
	
	@SuppressWarnings("unchecked")
	private boolean validaNombre() 
	{
		DefaultTableModel dtm = (DefaultTableModel) getTblDatos().getModel();;
		Vector<Vector<Object>> dataVector = dtm.getDataVector();
		
	    boolean existeCoincidencia = dataVector.stream().anyMatch(e -> 
	    {
	        Almacen vo = (Almacen) e.get(e.size()-1);
	        return vo.getNombreAlmacen().trim().equalsIgnoreCase(txtNombreAlmacen.getText().trim());
	    });
	    
	    return !existeCoincidencia; 
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public void imprimir() 
	{
		try 
		{
			LinkedHashMap<String, String> encabezado = UtileriasCommonFrame.generaEncabezadostandar(this.getTitle(), "MICHEL BECERRA");
		
			DefaultTableModel dtmImp = new DefaultTableModel();
			DefaultTableModel dtm = (DefaultTableModel) getTblDatos().getModel();
			
			Vector<Vector<Object>> dataVector = dtm.getDataVector();
			if(dataVector.isEmpty())
			{
				dialogo.dialogoMensajeAdvertencia("No datos para exportar");
				return;
			}
			
			String columns[] = {"NOMBRE ALMACEN","DIRECCION", "TELEFONO 1", "TELEFONO 2", "ACTIVO"};
			dtmImp.setColumnIdentifiers(columns);
			
			dataVector.stream().forEach( e -> dtmImp.addRow(new Vector<Object>(e.subList(0, e.size() -1))));
			
			SaveTableModel.getInstance().sendTableToFile(dtmImp, encabezado);
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			dialogo.dialogoMensajeError("Ocurrio un problema al exportar la informacion");
		}
	}
	
	private void initialize() 
	{
		GridBagConstraints gbc_pnlCampos = new GridBagConstraints();
		gbc_pnlCampos.insets = new Insets(5, 5, 5, 5);
		gbc_pnlCampos.fill = GridBagConstraints.HORIZONTAL;
		gbc_pnlCampos.gridx = 0;
		gbc_pnlCampos.gridy = 1;
		getContentPane().add(getPnlCampos(), gbc_pnlCampos);
		
		GridBagConstraints gbc_spTabla = new GridBagConstraints();
		gbc_spTabla.insets = new Insets(5, 5, 5, 5);
		gbc_spTabla.fill = GridBagConstraints.BOTH;
		gbc_spTabla.gridx = 0;
		gbc_spTabla.gridy = 2;
		gbc_spTabla.weightx = 1;
		gbc_spTabla.weighty = 1;
		getContentPane().add(getSpTabla(), gbc_spTabla);
	}
	
	private void iniciaPantalla()
	{
		try 
		{
			borraTabla(getTblDatos());
			
			Vector<Vector<Object>> lst = ctrl.buscaTodosAlmacenes();
			
			DefaultTableModel  mdl = (DefaultTableModel) getTblDatos().getModel();
			lst.stream().forEach( a-> mdl.addRow(a));
			
			nuevo();
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			dialogo.dialogoMensajeError("Se produjo un error al realizar la busqueda");
		}
	}

	private JPanel getPnlCampos() 
	{
		if (pnlCampos == null) 
		{
			pnlCampos = new JPanel();
			GridBagLayout gbl_pnlCampos = new GridBagLayout();
			pnlCampos.setLayout(gbl_pnlCampos);
			
			GridBagConstraints gbc_lblNombreAlmacen = new GridBagConstraints();
			gbc_lblNombreAlmacen.insets = new Insets(5,5,5,5);
			gbc_lblNombreAlmacen.anchor = GridBagConstraints.EAST;
			gbc_lblNombreAlmacen.gridx = 0;
			gbc_lblNombreAlmacen.gridy = 0;
			
			pnlCampos.add(getLblNombreAlmacen(), gbc_lblNombreAlmacen);
			GridBagConstraints gbc_txtNombreAlmacen = new GridBagConstraints();
			gbc_txtNombreAlmacen.anchor = GridBagConstraints.WEST;
			gbc_txtNombreAlmacen.insets = new Insets(5,5,5,5);
			gbc_txtNombreAlmacen.gridx = 1;
			gbc_txtNombreAlmacen.gridy = 0;
			pnlCampos.add(getTxtNombreAlmacen(), gbc_txtNombreAlmacen);
			
			GridBagConstraints gbc_lblDireccion = new GridBagConstraints();
			gbc_lblDireccion.anchor = GridBagConstraints.EAST;
			gbc_lblDireccion.insets = new Insets(5,5,5,5);
			gbc_lblDireccion.gridx = 0;
			gbc_lblDireccion.gridy = 1;
			pnlCampos.add(getLblDireccion(), gbc_lblDireccion);
			
			GridBagConstraints gbc_txtDireccion = new GridBagConstraints();
			gbc_txtDireccion.insets = new Insets(5,5,5,5);
			gbc_txtDireccion.fill = GridBagConstraints.WEST;
			gbc_txtDireccion.gridx = 1;
			gbc_txtDireccion.gridy = 1;
			pnlCampos.add(getTxtDireccion(), gbc_txtDireccion);
			
			GridBagConstraints gbc_lblTel1 = new GridBagConstraints();
			gbc_lblTel1.anchor = GridBagConstraints.EAST;
			gbc_lblTel1.insets = new Insets(5,5,5,5);
			gbc_lblTel1.gridx = 0;
			gbc_lblTel1.gridy = 2;
			pnlCampos.add(getLblTel1(), gbc_lblTel1);
			
			GridBagConstraints gbc_txtTelefono1 = new GridBagConstraints();
			gbc_txtTelefono1.anchor = GridBagConstraints.WEST;
			gbc_txtTelefono1.insets = new Insets(5,5,5,5);
			gbc_txtTelefono1.gridx = 1;
			gbc_txtTelefono1.gridy = 2;
			pnlCampos.add(getTxtTelefono1(), gbc_txtTelefono1);
			
			GridBagConstraints gbc_lblTel2 = new GridBagConstraints();
			gbc_lblTel2.anchor = GridBagConstraints.EAST;
			gbc_lblTel2.insets = new Insets(5,5,5,5);
			gbc_lblTel2.gridx = 0;
			gbc_lblTel2.gridy = 3;
			pnlCampos.add(getLblTel2(), gbc_lblTel2);
			
			GridBagConstraints gbc_txtTelefono2 = new GridBagConstraints();
			gbc_txtTelefono2.anchor = GridBagConstraints.WEST;
			gbc_txtTelefono2.insets = new Insets(5,5,5,5);
			gbc_txtTelefono2.gridx = 1;
			gbc_txtTelefono2.gridy = 3;
			pnlCampos.add(getTxtTelefono2(), gbc_txtTelefono2);
			
			GridBagConstraints gbc_chkActivo = new GridBagConstraints();
			gbc_chkActivo.anchor = GridBagConstraints.WEST;
			gbc_chkActivo.insets = new Insets(5,5,5,5);
			gbc_chkActivo.gridx = 1;
			gbc_chkActivo.gridy = 4;
			pnlCampos.add(getChkActivo(), gbc_chkActivo);
		}
		return pnlCampos;
	}
	
	private JScrollPane getSpTabla()
	{
		if (spTabla == null) {
			spTabla = new JScrollPane();
			spTabla.setViewportView(getTblDatos());
		}
		return spTabla;
	}
	
	private JLabel getLblNombreAlmacen() 
	{
		if (lblNombreAlmacen == null) 
		{
			lblNombreAlmacen = new JLabel("Nombre Almacen:");
		}
		return lblNombreAlmacen;
	}
	
	private JUpperCaseField getTxtNombreAlmacen() 
	{
		if (txtNombreAlmacen == null)
		{
			txtNombreAlmacen = new JUpperCaseField();
			txtNombreAlmacen.setMinimumSize(new Dimension(280,22));
			txtNombreAlmacen.setMaximumSize(new Dimension(280,22));
			txtNombreAlmacen.setPreferredSize(new Dimension(280,22));
		}
		return txtNombreAlmacen;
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
			
			String columns[] = {"NOMBRE ALMACEN","DIRECCION", "TELEFONO 1", "TELEFONO 2", "ACTIVO", "OBJ"};
		
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(columns);
			
			tblDatos.setModel(dtm);
			tblDatos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			UtileriasCommonFrame.ocultaColumna(tblDatos, tblDatos.getColumnModel().getColumnIndex("OBJ"));
		
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("NOMBRE ALMACEN")).setPreferredWidth(150);  
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("DIRECCION")).setPreferredWidth(220);  
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("TELEFONO 1")).setPreferredWidth(100);  
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("TELEFONO 2")).setPreferredWidth(100);  
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("ACTIVO")).setPreferredWidth(100);  
		}
		
		return tblDatos;
	}
	
	private JLabel getLblDireccion() 
	{
		if (lblDireccion == null) 
		{
			lblDireccion = new JLabel("Direccion:");
		}
		return lblDireccion;
	}
	
	private JUpperCaseField getTxtDireccion() 
	{
		if (txtDireccion == null) 
		{
			txtDireccion = new JUpperCaseField();
			txtDireccion.setMinimumSize(new Dimension(500,22));
			txtDireccion.setMaximumSize(new Dimension(500,22));
			txtDireccion.setPreferredSize(new Dimension(500,22));
		}
		return txtDireccion;
	}
	
	private JLabel getLblTel1() 
	{
		if (lblTel1 == null) 
		{
			lblTel1 = new JLabel("Telefono 1:");
		}
		return lblTel1;
	}
	private JIntegerField getTxtTelefono1() 
	{
		if (txtTelefono1 == null) 
		{
			txtTelefono1 = new JIntegerField(12);
			txtTelefono1.setMinimumSize(new Dimension(110,22));
			txtTelefono1.setMaximumSize(new Dimension(110, 22));
			txtTelefono1.setPreferredSize(new Dimension(110,22));
		}
		return txtTelefono1;
	}
	
	private JLabel getLblTel2()
	{
		if (lblTel2 == null) 
		{
			lblTel2 = new JLabel("Telefono 2:");
		}
		return lblTel2;
	}
	
	private JIntegerField getTxtTelefono2()
	{
		if (txtTelefono2 == null) 
		{
			txtTelefono2 = new JIntegerField(12);
			txtTelefono2.setMinimumSize(new Dimension(110,22));
			txtTelefono2.setMaximumSize(new Dimension(110,22));
			txtTelefono2.setPreferredSize(new Dimension(110,22));
		}
		return txtTelefono2;
	}
	
	private JCheckBox getChkActivo() 
	{
		if (chkActivo == null) 
		{
			chkActivo = new JCheckBox("Activo");
		}
		return chkActivo;
	}
	
}
