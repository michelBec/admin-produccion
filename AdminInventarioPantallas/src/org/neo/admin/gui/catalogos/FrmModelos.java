package org.neo.admin.gui.catalogos;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Vector;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import org.admin.ctrl.catalogos.CtrlModelo;
import org.neo.admin.gui.infraestructura.CommonIFrame;
import org.neo.admin.gui.infraestructura.GenericRenderer;
import org.neo.admin.gui.infraestructura.JUpperCaseField;
import org.neo.admin.gui.infraestructura.SaveTableModel;
import org.neo.admin.gui.infraestructura.UtileriasCommonFrame;

import entidades.hibernate.catalogos.entidades.Empleado;
import entidades.hibernate.catalogos.entidades.Marca;
import entidades.hibernate.catalogos.entidades.Modelo;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class FrmModelos extends CommonIFrame 
{
	private static final long serialVersionUID = 1L;
	private JPanel pnlCampos;
	private JScrollPane spTabla;
	private JLabel lblNombreModelo;
	private JUpperCaseField txtModelo;
	private JCheckBox chkStatus;
	private JTable tblDatos;
	
	private CtrlModelo ctrl = new CtrlModelo();
	private JLabel lblMarca;
	private JComboBox<Marca> cboMarcas;
	
	public FrmModelos() 
	{
		initialize();
		inicioPrograma("MODELOS", null);
	}

	@Override
	public void inicioPrograma(String titulo, Empleado emp) 
	{
		setTitle(titulo);
		setSize(new Dimension(700,500));
		menu.inhabilitaBotones(true, false, true, true, false);
		addListeners();
		llenaComboMarcas();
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
			
			Modelo vo = (Modelo) getTblDatos().getValueAt(row, getTblDatos().getColumnModel().getColumnIndex("OBJ"));
			
			txtModelo.setText(vo.getNombreModelo());
			chkStatus.setSelected(vo.getStatus() == 1 ? true : false);
			cboMarcas.setSelectedItem(vo.getMarca());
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
		txtModelo.setText("");
		chkStatus.setSelected(true);
		cboMarcas.setSelectedIndex(0);
	}
	
	@Override
	public void guardar() 
	{
		try 
		{
			if(txtModelo.getText().trim().equalsIgnoreCase(""))
			{
				dialogo.dialogoMensajeAdvertencia("Ingrese el nombre del modelo");
				return;
			}
			
			if(getCboMarcas().getSelectedIndex() < 1)
			{
				dialogo.dialogoMensajeAdvertencia("Seleccione una marca para el modelo");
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
		Modelo vo = (Modelo) getTblDatos().getValueAt(row, getTblDatos().getColumnModel().getColumnIndex("OBJ"));
		
		if(!vo.getNombreModelo().equalsIgnoreCase(txtModelo.getText().trim().toUpperCase()))
		{
			boolean continuar = validaNombre();
			if(!continuar)
			{
				dialogo.dialogoMensajeAdvertencia("El nombre del modelo ya existe, ingrese uno diferente");
				return;
			}
		}
		
		vo.setNombreModelo(txtModelo.getText().toUpperCase().trim());
		vo.setStatus(chkStatus.isSelected()? 1 : 0);
		vo.setUserCreate(1);
		vo.setDateCreate(new Date());
		vo.setMarca((Marca) cboMarcas.getSelectedItem());
		
		ctrl.modificaEntidad(vo);
		dialogo.dialogoMensaje("Se actualizo correctamente");
		iniciaPantalla();
	}

	private void guardaNuevo() throws Exception
	{
		boolean continuar = validaNombre();
		if(!continuar)
		{
			dialogo.dialogoMensajeAdvertencia("El nombre de modelo ya existe, ingrese uno diferente");
			return;
		}
		
		Modelo vo = new Modelo();
		vo.setNombreModelo(txtModelo.getText().toUpperCase().trim());
		vo.setStatus(chkStatus.isSelected()? 1 : 0);
		vo.setUserCreate(1);
		vo.setDateCreate(new Date());
		vo.setMarca((Marca) cboMarcas.getSelectedItem());
		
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
	        Modelo vo = (Modelo) e.get(e.size()-1);
	        return vo.getNombreModelo().trim().equalsIgnoreCase(txtModelo.getText());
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
			
			String columns[] = {"MODELO", "MARCA", "STATUS"};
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
			
			Vector<Vector<Object>> lst = ctrl.buscaTodosModelos();
			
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
	
	private void llenaComboMarcas() 
	{
		try 
		{
			List<Marca> lst = ctrl.buscaMarcas();
			
			Marca unTipo = new Marca();
			unTipo.setId(new Integer(-1));
			unTipo.setNombreMarca("Seleccione una marca");
			cboMarcas.addItem(unTipo);
			
			lst.stream().forEach(e -> cboMarcas.addItem(e));
		}
		catch (Exception e1) 
		{
			ImprimeConsola.imprimeMensaje(e1);
			dialogo.dialogoMensaje("Ocurrio un error al llenar combo de marcas");
		}
	}

	private JPanel getPnlCampos() 
	{
		if (pnlCampos == null) 
		{
			pnlCampos = new JPanel();
			GridBagLayout gbl_pnlCampos = new GridBagLayout();
			pnlCampos.setLayout(gbl_pnlCampos);
			GridBagConstraints gbc_lblNombreModelo = new GridBagConstraints();
			gbc_lblNombreModelo.insets = new Insets(5,5,5,5);
			gbc_lblNombreModelo.anchor = GridBagConstraints.EAST;
			gbc_lblNombreModelo.gridx = 0;
			gbc_lblNombreModelo.gridy = 0;
			pnlCampos.add(getLblNombreModelo(), gbc_lblNombreModelo);
			GridBagConstraints gbc_txtModelo = new GridBagConstraints();
			gbc_txtModelo.insets = new Insets(5,5,5,5);
			gbc_txtModelo.anchor = GridBagConstraints.WEST;
			gbc_txtModelo.gridx = 1;
			gbc_txtModelo.gridy = 0;
			pnlCampos.add(getTxtModelo(), gbc_txtModelo);
			
			GridBagConstraints gbc_lblMarca = new GridBagConstraints();
			gbc_lblMarca.anchor = GridBagConstraints.EAST;
			gbc_lblMarca.insets = new Insets(5,5,5,5);
			gbc_lblMarca.gridx = 0;
			gbc_lblMarca.gridy = 1;
			pnlCampos.add(getLblMarca(), gbc_lblMarca);
			
			GridBagConstraints gbc_cboMarcas = new GridBagConstraints();
			gbc_cboMarcas.insets = new Insets(5,5,5,5);
			gbc_cboMarcas.anchor = GridBagConstraints.WEST;
			gbc_cboMarcas.gridx = 1;
			gbc_cboMarcas.gridy = 1;
			pnlCampos.add(getCboMarcas(), gbc_cboMarcas);
			
			GridBagConstraints gbc_chkStatus = new GridBagConstraints();
			gbc_chkStatus.insets = new Insets(5,5,5,5);
			gbc_chkStatus.anchor = GridBagConstraints.WEST;
			gbc_chkStatus.gridx = 1;
			gbc_chkStatus.gridy = 2;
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
	
	private JLabel getLblNombreModelo() 
	{
		if (lblNombreModelo == null) 
		{
			lblNombreModelo = new JLabel("Modelo:");
		}
		return lblNombreModelo;
	}
	
	private JUpperCaseField getTxtModelo() 
	{
		if (txtModelo == null)
		{
			txtModelo = new JUpperCaseField();
			txtModelo.setMinimumSize(new Dimension(350,22));
			txtModelo.setMaximumSize(new Dimension(350,22));
			txtModelo.setPreferredSize(new Dimension(350,22));
		}
		return txtModelo;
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
			
			String columns[] = {"MODELO", "MARCA","STATUS", "OBJ"};
		
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(columns);
			
			tblDatos.setModel(dtm);
//			tblDatos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			UtileriasCommonFrame.ocultaColumna(tblDatos, tblDatos.getColumnModel().getColumnIndex("OBJ"));

		}
		
		return tblDatos;
	}

	private JLabel getLblMarca() 
	{
		if (lblMarca == null) 
		{
			lblMarca = new JLabel("Marca:");
		}
		return lblMarca;
	}
	
	private JComboBox<Marca> getCboMarcas() 
	{
		if (cboMarcas == null) 
		{
			cboMarcas = new JComboBox<Marca>();
			cboMarcas.setMinimumSize(new Dimension(300,24));
			cboMarcas.setMaximumSize(new Dimension(300,24));
			cboMarcas.setPreferredSize(new Dimension(300,24));
			cboMarcas.setRenderer(new renderCboMarcas());
		}
		return cboMarcas;
	}
	
	class renderCboMarcas extends GenericRenderer
    {
		private static final long serialVersionUID = 1L;

		public String getTexto(Object val)
        {
			Marca unTipo = (Marca) val;
            return unTipo.getNombreMarca();
        }
    }
}
