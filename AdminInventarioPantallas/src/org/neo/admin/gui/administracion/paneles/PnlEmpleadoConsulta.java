package org.neo.admin.gui.administracion.paneles;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import org.neo.admin.gui.administracion.FrmEmpleado;
import org.neo.admin.gui.infraestructura.GenericRenderer;
import org.neo.admin.gui.infraestructura.JIntegerField;
import org.neo.admin.gui.infraestructura.JUpperCaseField;
import org.neo.admin.gui.infraestructura.UtileriasCommonFrame;

import entidades.hibernate.catalogos.entidades.Almacen;
import entidades.hibernate.catalogos.entidades.Area;
import entidades.hibernate.catalogos.entidades.Empleado;
import entidades.hibernate.catalogos.entidades.Taller;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class PnlEmpleadoConsulta extends JPanel
{
	private static final long serialVersionUID = 1L;
	private JPanel pnlCampos;
	private JScrollPane spTabla;
	private JTable tblDatos;
	private JLabel lblNombreEmpleado;
	private JLabel lblTaller;
	private JLabel lblArea;
	private JLabel lblPaterno;
	private JLabel lblCveEmpleado;
	private JUpperCaseField txtNombre;
	private JUpperCaseField txtPaterno;
	private JIntegerField txtCveEmpleado;
	private JRadioButton rbCveEmpleado;
	private JRadioButton rbNombre;
	private JRadioButton rbPaterno;
	private JRadioButton rbArea;
	private JRadioButton rbTaller;
	private JRadioButton rbAlmacen;
	private JComboBox<Almacen> cboAlmacen;
	private JComboBox<Taller> cboTaller;
	private JComboBox<Area> cboArea;
	private FrmEmpleado padre;
	private JLabel lblAlmacen;
	
	public PnlEmpleadoConsulta(FrmEmpleado padre)
	{
		this.padre = padre;
		initialize();
		addListeners();
	}
	
	public void addListeners() 
	{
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
			
			Empleado vo = (Empleado) getTblDatos().getValueAt(tblDatos.getSelectedRow(), tblDatos.getColumnModel().getColumnIndex("OBJ"));
			padre.getCtrl().setUnEmpleado(vo);
			padre.muestraEmpleadoSelec();
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			padre.dialogo.dialogoMensajeError("Ocurrio un problema al mostrar el producto");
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
		gbc_spTabla.fill = GridBagConstraints.BOTH;
		gbc_spTabla.insets = new Insets(5, 5, 5, 5);
		gbc_spTabla.gridx = 0;
		gbc_spTabla.gridy = 1;
		gbc_spTabla.weightx = 1;
		gbc_spTabla.weighty = 1;
		add(getSpTabla(), gbc_spTabla);
		
		ButtonGroup bg = new ButtonGroup();
		bg.add(rbCveEmpleado);
		bg.add(rbNombre);
		bg.add(rbPaterno);
		bg.add(rbAlmacen);
		bg.add(rbArea);
		bg.add(rbTaller);
		
		rbCveEmpleado.setSelected(true);
	}
	
	private JPanel getPnlCampos() 
	{
		if (pnlCampos == null) 
		{
			pnlCampos = new JPanel();
			GridBagLayout gbl_pnlCampos = new GridBagLayout();
			pnlCampos.setLayout(gbl_pnlCampos);
			
			GridBagConstraints gbc_lblCveEmpleado = new GridBagConstraints();
			gbc_lblCveEmpleado.anchor = GridBagConstraints.EAST;
			gbc_lblCveEmpleado.insets = new Insets(5,5,5,5);
			gbc_lblCveEmpleado.gridx = 0;
			gbc_lblCveEmpleado.gridy = 0;
			pnlCampos.add(getLblCveEmpleado(), gbc_lblCveEmpleado);
			
			GridBagConstraints gbc_txtCveEmpleado = new GridBagConstraints();
			gbc_txtCveEmpleado.anchor = GridBagConstraints.WEST;
			gbc_txtCveEmpleado.insets = new Insets(5,5,5,5);
			gbc_txtCveEmpleado.gridx = 1;
			gbc_txtCveEmpleado.gridy = 0;
			pnlCampos.add(getTxtCveEmpleado(), gbc_txtCveEmpleado);
			
			GridBagConstraints gbc_lblNombreEmpleado = new GridBagConstraints();
			gbc_lblNombreEmpleado.insets = new Insets(5,5,5,5);
			gbc_lblNombreEmpleado.anchor = GridBagConstraints.EAST;
			gbc_lblNombreEmpleado.gridx = 0;
			gbc_lblNombreEmpleado.gridy = 1;
			pnlCampos.add(getLblNombreEmpleado(), gbc_lblNombreEmpleado);
			
			GridBagConstraints gbc_rbCveEmpleado = new GridBagConstraints();
			gbc_rbCveEmpleado.insets = new Insets(5,5,5,5);
			gbc_rbCveEmpleado.fill = GridBagConstraints.WEST;
			gbc_rbCveEmpleado.gridx = 2;
			gbc_rbCveEmpleado.gridy = 0;
			pnlCampos.add(getRbCveEmpleado(), gbc_rbCveEmpleado);
			
			GridBagConstraints gbc_txtNombre = new GridBagConstraints();
			gbc_txtNombre.insets = new Insets(5,5,5,5);
			gbc_txtNombre.anchor = GridBagConstraints.WEST;
			gbc_txtNombre.gridx = 1;
			gbc_txtNombre.gridy = 1;
			pnlCampos.add(getTxtNombre(), gbc_txtNombre);
			
			GridBagConstraints gbc_rbNombre = new GridBagConstraints();
			gbc_rbNombre.anchor = GridBagConstraints.WEST;
			gbc_rbNombre.insets = new Insets(5,5,5,5);
			gbc_rbNombre.gridx = 2;
			gbc_rbNombre.gridy = 1;
			pnlCampos.add(getRbNombre(), gbc_rbNombre);
			
			GridBagConstraints gbc_lblPaterno = new GridBagConstraints();
			gbc_lblPaterno.anchor = GridBagConstraints.EAST;
			gbc_lblPaterno.insets = new Insets(5,5,5,5);
			gbc_lblPaterno.gridx = 0;
			gbc_lblPaterno.gridy = 2;
			pnlCampos.add(getLblPaterno(), gbc_lblPaterno);
			
			GridBagConstraints gbc_txtPaterno = new GridBagConstraints();
			gbc_txtPaterno.anchor = GridBagConstraints.WEST;
			gbc_txtPaterno.insets = new Insets(5,5,5,5);
			gbc_txtPaterno.gridx = 1;
			gbc_txtPaterno.gridy = 2;
			pnlCampos.add(getTxtPaterno(), gbc_txtPaterno);
			
			GridBagConstraints gbc_rbPaterno = new GridBagConstraints();
			gbc_rbPaterno.anchor = GridBagConstraints.WEST;
			gbc_rbPaterno.insets = new Insets(5, 5, 5, 0);
			gbc_rbPaterno.gridx = 2;
			gbc_rbPaterno.gridy = 2;
			
			pnlCampos.add(getRbPaterno(), gbc_rbPaterno);
			GridBagConstraints gbc_lblAlmacen = new GridBagConstraints();
			gbc_lblAlmacen.anchor = GridBagConstraints.EAST;
			gbc_lblAlmacen.insets = new Insets(0, 0, 5, 5);
			gbc_lblAlmacen.gridx = 0;
			gbc_lblAlmacen.gridy = 3;
			pnlCampos.add(getLblAlmacen(), gbc_lblAlmacen);
			
			GridBagConstraints gbc_cboAlmacen = new GridBagConstraints();
			gbc_cboAlmacen.anchor = GridBagConstraints.WEST;
			gbc_cboAlmacen.insets = new Insets(5,5,5,5);
			gbc_cboAlmacen.gridx = 1;
			gbc_cboAlmacen.gridy = 3;
			pnlCampos.add(getCboAlmacen(), gbc_cboAlmacen);
			
			GridBagConstraints gbc_rbAlmacen = new GridBagConstraints();
			gbc_rbAlmacen.anchor = GridBagConstraints.WEST;
			gbc_rbAlmacen.insets = new Insets(5, 5, 5, 5);
			gbc_rbAlmacen.gridx = 2;
			gbc_rbAlmacen.gridy = 3;
			pnlCampos.add(getRbAlmacen(), gbc_rbAlmacen);
			
			GridBagConstraints gbc_lblArea = new GridBagConstraints();
			gbc_lblArea.anchor = GridBagConstraints.EAST;
			gbc_lblArea.insets = new Insets(5, 5, 5, 5);
			gbc_lblArea.gridx = 0;
			gbc_lblArea.gridy = 4;
			pnlCampos.add(getLblArea(), gbc_lblArea);
			
			GridBagConstraints gbc_cboArea = new GridBagConstraints();
			gbc_cboArea.anchor = GridBagConstraints.WEST;
			gbc_cboArea.insets = new Insets(5, 5, 5, 5);
			gbc_cboArea.gridx = 1;
			gbc_cboArea.gridy = 4;
			pnlCampos.add(getCboArea(), gbc_cboArea);
			
			GridBagConstraints gbc_rbArea = new GridBagConstraints();
			gbc_rbArea.anchor = GridBagConstraints.WEST;
			gbc_rbArea.insets = new Insets(5,5,5,5);
			gbc_rbArea.gridx = 2;
			gbc_rbArea.gridy = 4;
			pnlCampos.add(getRbArea(), gbc_rbArea);
			
			GridBagConstraints gbc_lblTaller = new GridBagConstraints();
			gbc_lblTaller.anchor = GridBagConstraints.EAST;
			gbc_lblTaller.insets = new Insets(5,5,5,5);
			gbc_lblTaller.gridx = 0;
			gbc_lblTaller.gridy = 5;
			pnlCampos.add(getLblTaller(), gbc_lblTaller);
			
			GridBagConstraints gbc_cboTaller = new GridBagConstraints();
			gbc_cboTaller.anchor = GridBagConstraints.WEST;
			gbc_cboTaller.insets = new Insets(5,5,5,5);
			gbc_cboTaller.gridx = 1;
			gbc_cboTaller.gridy = 5;
			pnlCampos.add(getCboTaller(), gbc_cboTaller);
			
			GridBagConstraints gbc_rbTaller = new GridBagConstraints();
			gbc_rbTaller.insets = new Insets(5,5,5,5);
			gbc_rbTaller.anchor = GridBagConstraints.WEST;
			gbc_rbTaller.gridx = 2;
			gbc_rbTaller.gridy = 5;
			pnlCampos.add(getRbTaller(), gbc_rbTaller);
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
			
			String columns[] = {"CVE. EMPLEADO","NOMBRE","PATERNO","MATERNO","TELEFONO", "ALMACEN", "AREA","TALLER","FECHA ALTA", "FECHA BAJA", "CORREO", "STATUS","OBJ"};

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
	
	private JLabel getLblNombreEmpleado()
	{
		if (lblNombreEmpleado == null)
		{
			lblNombreEmpleado = new JLabel("Nombre:");
		}
		return lblNombreEmpleado;
	}
	
	private JUpperCaseField getTxtNombre() 
	{
		if (txtNombre == null) 
		{
			txtNombre = new JUpperCaseField();
			txtNombre.setMinimumSize(new Dimension(300,22));
			txtNombre.setMaximumSize(new Dimension(300,22));
			txtNombre.setPreferredSize(new Dimension(300,22));
		}
		return txtNombre;
	}
	
	private JRadioButton getRbCveEmpleado() 
	{
		if (rbCveEmpleado == null) 
		{
			rbCveEmpleado = new JRadioButton("");
		}
		return rbCveEmpleado;
	}
	
	private JLabel getLblArea() 
	{
		if (lblArea == null) 
		{
			lblArea = new JLabel("Area:");
		}
		return lblArea;
	}
	
	private JComboBox<Area> getCboArea() 
	{
		if (cboArea == null) 
		{
			cboArea = new JComboBox<Area>();
			cboArea.setMinimumSize(new Dimension(300,22));
			cboArea.setMaximumSize(new Dimension(300,22));
			cboArea.setPreferredSize(new Dimension(300,22));
			
			Area unArea = new Area();
			unArea.setId(new Integer(-1));
			unArea.setNombreArea("Seleccione una area");
			cboArea.addItem(unArea);

			cboArea.setRenderer(new renderCboAreas());
		}
		return cboArea;
	}
	
	class renderCboAreas extends GenericRenderer
    {
		private static final long serialVersionUID = 1L;

		public String getTexto(Object val)
        {
			Area unTipo = (Area) val;
            return unTipo.getNombreArea();
        }
    }
	
	public void llenaComboAreas(List<Area> lstAreas) 
	{
		lstAreas.stream().forEach(e -> cboArea.addItem(e));
	}

	public void llenaComboTaller(List<Taller> lstTalleres)
	{
		lstTalleres.stream().forEach(e -> cboTaller.addItem(e));
	}
	
	private JLabel getLblPaterno() 
	{
		if (lblPaterno == null) 
		{
			lblPaterno = new JLabel("Paterno:");
		}
		return lblPaterno;
	}
	
	private JUpperCaseField getTxtPaterno() 
	{
		if (txtPaterno == null) 
		{
			txtPaterno = new JUpperCaseField();
			txtPaterno.setMinimumSize(new Dimension(300,22));
			txtPaterno.setMaximumSize(new Dimension(300,22));
			txtPaterno.setPreferredSize(new Dimension(300,22));
		}
		return txtPaterno;
	}
	
	private JLabel getLblCveEmpleado()
	{
		if (lblCveEmpleado == null) 
		{
			lblCveEmpleado = new JLabel("Clave de empleado:");
		}
		return lblCveEmpleado;
	}
	
	private JIntegerField getTxtCveEmpleado() 
	{
		if (txtCveEmpleado == null) 
		{
			txtCveEmpleado = new JIntegerField();
			txtCveEmpleado.setMinimumSize(new Dimension(300,22));
			txtCveEmpleado.setMaximumSize(new Dimension(300,22));
			txtCveEmpleado.setPreferredSize(new Dimension(300,22));
		}
		return txtCveEmpleado;
	}
	
	private JRadioButton getRbNombre() 
	{
		if (rbNombre == null) 
		{
			rbNombre = new JRadioButton("");
		}
		return rbNombre;
	}
	
	private JRadioButton getRbPaterno() 
	{
		if (rbPaterno == null) 
		{
			rbPaterno = new JRadioButton("");
		}
		return rbPaterno;
	}
	
	private JRadioButton getRbArea()
	{
		if (rbArea == null)
		{
			rbArea = new JRadioButton("");
		}
		return rbArea;
	}
	
	public void eventoNuevo() 
	{
		txtCveEmpleado.setText("");
		txtPaterno.setText("");
		txtNombre.setText("");
		
		padre.utilerias.borraTabla(tblDatos);

		cboArea.setSelectedIndex(0);
		cboTaller.setSelectedIndex(0);
	
		padre.getCtrl().setUnEmpleado(null);	
	}
	
	public void eventoBuscar() 
	{
		try 
		{
			Empleado vo = new Empleado();
			
			if (rbCveEmpleado.isSelected()) 
				vo.setCveEmpleado( (txtCveEmpleado.getInteger() == null || txtCveEmpleado.getInteger().intValue() == 0)? null : txtCveEmpleado.getInteger());
		
			if (rbNombre.isSelected()) 
				vo.setNombre(txtNombre.getText().trim().equalsIgnoreCase("")? null : txtNombre.getText().trim());
			
			if (rbPaterno.isSelected()) 
				vo.setPaterno(txtPaterno.getText().trim().equalsIgnoreCase("")? null : txtPaterno.getText().trim());
			
			if(rbAlmacen.isSelected())
			{
				if(cboAlmacen.getSelectedIndex() == 0)
				{
					padre.dialogo.dialogoMensajeAdvertencia("No ha seleccionado un almacen");
					return;
				}
				
				vo.setAlmacen((Almacen) cboAlmacen.getSelectedItem());
			}
			
			if(rbArea.isSelected())
			{
				if(cboArea.getSelectedIndex() == 0)
				{
					padre.dialogo.dialogoMensajeAdvertencia("No ha seleccionado una area");
					return;
				}
				vo.setArea((Area) cboArea.getSelectedItem());
			}
			
			if(rbTaller.isSelected())
			{
				if(cboTaller.getSelectedIndex() == 0)
				{
					padre.dialogo.dialogoMensajeAdvertencia("No ha seleccionado untaller");
					return;
				}
				vo.setTaller((Taller) cboTaller.getSelectedItem());
			}
			
			List<Empleado> lst = padre.getCtrl().buscaEmpleadosFiltrados(vo);
			
			if(lst.isEmpty())
			{
				padre.dialogo.dialogoMensajeAdvertencia("No se encontraron empleados con el filtro seleccionado");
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
	
	public void eventoImprimir()
	{
		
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
			cboTaller.setMinimumSize(new Dimension(300,22));
			cboTaller.setMaximumSize(new Dimension(300,22));
			cboTaller.setPreferredSize(new Dimension(300,22));
	
			Taller unTaller = new Taller();
			unTaller.setId(new Integer(-1));
			unTaller.setNombreTaller("Seleccione un taller");
			cboTaller.addItem(unTaller);

			cboTaller.setRenderer(new renderCboTalleres());
		}
		
		return cboTaller;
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
	
	private JRadioButton getRbTaller()
	{
		if (rbTaller == null) 
		{
			rbTaller = new JRadioButton("");
		}
		return rbTaller;
	}
	
	private JLabel getLblAlmacen() 
	{
		if (lblAlmacen == null) 
		{
			lblAlmacen = new JLabel("Almacen:");
		}
		return lblAlmacen;
	}
	
	private JComboBox<Almacen> getCboAlmacen() 
	{
		if (cboAlmacen == null) 
		{
			cboAlmacen = new JComboBox<Almacen>();
			cboAlmacen.setMinimumSize(new Dimension(300,22));
			cboAlmacen.setMaximumSize(new Dimension(300,22));
			cboAlmacen.setPreferredSize(new Dimension(300,22));
			
			Almacen unArea = new Almacen();
			unArea.setId(new Integer(-1));
			unArea.setNombreAlmacen("Seleccione un almacen");
			cboAlmacen.addItem(unArea);
	
			cboAlmacen.setRenderer(new renderCboAlmacen());
		}
		return cboAlmacen;
	}
	
	class renderCboAlmacen extends GenericRenderer
    {
		private static final long serialVersionUID = 1L;

		public String getTexto(Object val)
        {
			Almacen unTipo = (Almacen) val;
            return unTipo.getNombreAlmacen();
        }
    }
	
	private JRadioButton getRbAlmacen() 
	{
		if (rbAlmacen == null) 
		{
			rbAlmacen = new JRadioButton("");
		}
		return rbAlmacen;
	}
}
