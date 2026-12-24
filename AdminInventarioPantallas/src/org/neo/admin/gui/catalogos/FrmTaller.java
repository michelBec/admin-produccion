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

import org.admin.ctrl.catalogos.CtrlTaller;
import org.neo.admin.gui.infraestructura.CommonIFrame;
import org.neo.admin.gui.infraestructura.JUpperCaseField;
import org.neo.admin.gui.infraestructura.SaveTableModel;
import org.neo.admin.gui.infraestructura.UtileriasCommonFrame;

import entidades.hibernate.catalogos.entidades.Empleado;
import entidades.hibernate.catalogos.entidades.Taller;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class FrmTaller extends CommonIFrame
{
	private static final long serialVersionUID = 1L;
	private JPanel pnlCampos;
	private JScrollPane spTabla;
	private JLabel lblDescripcion;
	private JUpperCaseField txtDescripcion;
	private JTable tblDatos;
	private JCheckBox ckActivo;
	
	private CtrlTaller ctrl = new CtrlTaller();
	
	public FrmTaller() 
	{
		initialize();
		inicioPrograma("TALLERES MEC", null);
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
	
	public void addListeners()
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
			
			Taller vo = (Taller) getTblDatos().getValueAt(row, getTblDatos().getColumnModel().getColumnIndex("OBJ"));
			
			txtDescripcion.setText(vo.getNombreTaller());
			ckActivo.setSelected(vo.getStatus() == 1 ? true : false);
			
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
		getTblDatos().clearSelection();
		txtDescripcion.setText("");
		ckActivo.setSelected(true);
	}
	
	@Override
	public void guardar() 
	{
		try 
		{
			if(txtDescripcion.getText().trim().equalsIgnoreCase(""))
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
		Taller vo = (Taller) getTblDatos().getValueAt(row, getTblDatos().getColumnModel().getColumnIndex("OBJ"));
		
		if(!vo.getNombreTaller().equalsIgnoreCase(txtDescripcion.getText().trim().toUpperCase()))
		{
			boolean continuar = validaNombre();
			if(!continuar)
			{
				dialogo.dialogoMensajeAdvertencia("El nombre de taller ya existe, ingrese uno diferente");
				return;
			}
		}
		
		vo.setNombreTaller(txtDescripcion.getText().toUpperCase().trim());
		vo.setStatus(ckActivo.isSelected()? 1 : 0);
		vo.setUserCreate(1);
		vo.setDateCreate(new Date());
		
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
		
		Taller vo = new Taller();
		vo.setNombreTaller(txtDescripcion.getText().toUpperCase().trim());
		vo.setStatus(ckActivo.isSelected()? 1 : 0);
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
	        Taller vo = (Taller) e.get(e.size()-1);
	        return vo.getNombreTaller().trim().equalsIgnoreCase(txtDescripcion.getText());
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
			
			String columns[] = {"NOMBRE","STATUS"};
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
		GridBagLayout gridBagLayout = new GridBagLayout();
		getContentPane().setLayout(gridBagLayout);
		
		GridBagConstraints gbc_pnlCampos = new GridBagConstraints();
		gbc_pnlCampos.insets = new Insets(5,5,5,5);
		gbc_pnlCampos.fill = GridBagConstraints.HORIZONTAL;
		gbc_pnlCampos.gridx = 0;
		gbc_pnlCampos.gridy = 1;
		getContentPane().add(getPnlCampos(), gbc_pnlCampos);
		
		GridBagConstraints gbc_spTabla = new GridBagConstraints();
		gbc_spTabla.insets = new Insets(5,5,5,5);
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
			
			Vector<Vector<Object>> lst = ctrl.buscaTodosTalleres();
			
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
			GridBagConstraints gbc_lblDescripcion = new GridBagConstraints();
			gbc_lblDescripcion.insets = new Insets(5,5,5,5);
			gbc_lblDescripcion.anchor = GridBagConstraints.EAST;
			gbc_lblDescripcion.gridx = 0;
			gbc_lblDescripcion.gridy = 0;
			pnlCampos.add(getLblDescripcion(), gbc_lblDescripcion);
			GridBagConstraints gbc_txtDescripcion = new GridBagConstraints();
			gbc_txtDescripcion.insets = new Insets(5, 5, 5, 5);
			gbc_txtDescripcion.fill = GridBagConstraints.WEST;
			gbc_txtDescripcion.gridx = 1;
			gbc_txtDescripcion.gridy = 0;
			gbc_txtDescripcion.insets = new Insets(5, 5, 5, 5);
			pnlCampos.add(getTxtDescripcion(), gbc_txtDescripcion);
			GridBagConstraints gbc_ckActivo = new GridBagConstraints();
			gbc_ckActivo.anchor = GridBagConstraints.WEST;
			gbc_ckActivo.gridx = 1;
			gbc_ckActivo.gridy = 1;
			pnlCampos.add(getCkActivo(), gbc_ckActivo);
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
	
	private JLabel getLblDescripcion() 
	{
		if (lblDescripcion == null)
		{
			lblDescripcion = new JLabel("Nombre de taller:");
		}
		return lblDescripcion;
	}
	
	private JUpperCaseField getTxtDescripcion() 
	{
		if (txtDescripcion == null) 
		{
			txtDescripcion = new JUpperCaseField();
			txtDescripcion.setMinimumSize(new Dimension(350,22));
			txtDescripcion.setMaximumSize(new Dimension(350,22));
			txtDescripcion.setPreferredSize(new Dimension(350,22));
		}
		return txtDescripcion;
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
			
			String columns[] = {"NOMBRE","STATUS", "OBJ"};
		
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(columns);
			
			tblDatos.setModel(dtm);
//			tblDatos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			UtileriasCommonFrame.ocultaColumna(tblDatos, tblDatos.getColumnModel().getColumnIndex("OBJ"));
		}
		
		return tblDatos;
	}
	
	private JCheckBox getCkActivo() 
	{
		if (ckActivo == null)
		{
			ckActivo = new JCheckBox("Activo");
			ckActivo.setSelected(true);
		}
		return ckActivo;
	}
	
}
