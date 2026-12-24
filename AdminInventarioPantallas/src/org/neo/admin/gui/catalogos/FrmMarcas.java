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

import org.admin.ctrl.catalogos.CtrlMarca;
import org.neo.admin.gui.infraestructura.CommonIFrame;
import org.neo.admin.gui.infraestructura.JUpperCaseField;
import org.neo.admin.gui.infraestructura.SaveTableModel;
import org.neo.admin.gui.infraestructura.UtileriasCommonFrame;

import entidades.hibernate.catalogos.entidades.Empleado;
import entidades.hibernate.catalogos.entidades.Marca;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class FrmMarcas extends CommonIFrame 
{
	private static final long serialVersionUID = 1L;
	private JPanel pnlCampos;
	private JScrollPane spTabla;
	private JLabel lblNombre;
	private JUpperCaseField txtNombre;
	private JCheckBox chkStatus;
	private JTable tblDatos;
	
	private CtrlMarca ctrl = new CtrlMarca();
	
	public FrmMarcas() 
	{
		initialize();
		inicioPrograma("MARCAS", null);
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
			
			Marca vo = (Marca) getTblDatos().getValueAt(row, getTblDatos().getColumnModel().getColumnIndex("OBJ"));
			
			txtNombre.setText(vo.getNombreMarca());
			chkStatus.setSelected(vo.getStatus() == 1 ? true : false);
			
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
		txtNombre.setText("");
		chkStatus.setSelected(true);
	}
	
	@Override
	public void guardar() 
	{
		try 
		{
			if(txtNombre.getText().trim().equalsIgnoreCase(""))
			{
				dialogo.dialogoMensajeAdvertencia("Ingrese el nombre dela marca");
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
		Marca vo = (Marca) getTblDatos().getValueAt(row, getTblDatos().getColumnModel().getColumnIndex("OBJ"));
		
		if(!vo.getNombreMarca().equalsIgnoreCase(txtNombre.getText().trim().toUpperCase()))
		{
			boolean continuar = validaNombre();
			if(!continuar)
			{
				dialogo.dialogoMensajeAdvertencia("El nombre de la marca ya existe, ingrese uno diferente");
				return;
			}
		}
		
		vo.setNombreMarca(txtNombre.getText().toUpperCase().trim());
		vo.setStatus(chkStatus.isSelected()? 1 : 0);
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
			dialogo.dialogoMensajeAdvertencia("El nombre de la marca ya existe, ingrese uno diferente");
			return;
		}
		
		Marca vo = new Marca();
		vo.setNombreMarca(txtNombre.getText().toUpperCase().trim());
		vo.setStatus(chkStatus.isSelected()? 1 : 0);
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
	    	Marca vo = (Marca) e.get(e.size()-1);
	        return vo.getNombreMarca().trim().equalsIgnoreCase(txtNombre.getText());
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
			
			String columns[] = {"MARCA","STATUS"};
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
			
			Vector<Vector<Object>> lst = ctrl.buscaTodasMarcas();
			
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
			GridBagConstraints gbc_lblNombre = new GridBagConstraints();
			gbc_lblNombre.insets = new Insets(0, 0, 5, 5);
			gbc_lblNombre.anchor = GridBagConstraints.EAST;
			gbc_lblNombre.gridx = 0;
			gbc_lblNombre.gridy = 0;
			pnlCampos.add(getLblNombre(), gbc_lblNombre);
			GridBagConstraints gbc_txtNombre = new GridBagConstraints();
			gbc_txtNombre.insets = new Insets(0, 0, 5, 0);
			gbc_txtNombre.fill = GridBagConstraints.WEST;
			gbc_txtNombre.gridx = 1;
			gbc_txtNombre.gridy = 0;
			pnlCampos.add(getTxtNombre(), gbc_txtNombre);
			GridBagConstraints gbc_chkStatus = new GridBagConstraints();
			gbc_chkStatus.anchor = GridBagConstraints.WEST;
			gbc_chkStatus.gridx = 1;
			gbc_chkStatus.gridy = 1;
			pnlCampos.add(getChkStatus(), gbc_chkStatus);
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
	
	private JLabel getLblNombre() 
	{
		if (lblNombre == null) 
		{
			lblNombre = new JLabel("Modelo:");
		}
		return lblNombre;
	}
	
	private JUpperCaseField getTxtNombre() 
	{
		if (txtNombre == null)
		{
			txtNombre = new JUpperCaseField();
			txtNombre.setMinimumSize(new Dimension(350,22));
			txtNombre.setMaximumSize(new Dimension(350,22));
			txtNombre.setPreferredSize(new Dimension(350,22));
		}
		return txtNombre;
	}
	
	private JCheckBox getChkStatus()
	{
		if (chkStatus == null) 
		{
			chkStatus = new JCheckBox("Activo");
			chkStatus.setSelected(true);
		}
		return chkStatus;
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
			
			String columns[] = {"MARCA","STATUS", "OBJ"};
		
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(columns);
			
			tblDatos.setModel(dtm);
//			tblDatos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			UtileriasCommonFrame.ocultaColumna(tblDatos, tblDatos.getColumnModel().getColumnIndex("OBJ"));

		}
		
		return tblDatos;
	}

}
