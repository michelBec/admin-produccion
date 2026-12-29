package org.neo.admin.gui.administracion.paneles;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import org.neo.admin.gui.administracion.FrmEmpleado;
import org.neo.admin.gui.infraestructura.GenericRenderer;
import org.neo.admin.gui.infraestructura.JDate;
import org.neo.admin.gui.infraestructura.JIntegerField;
import org.neo.admin.gui.infraestructura.JUpperCaseField;

import entidades.hibernate.catalogos.entidades.Almacen;
import entidades.hibernate.catalogos.entidades.Area;
import entidades.hibernate.catalogos.entidades.Empleado;
import entidades.hibernate.catalogos.entidades.Taller;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class PnlEmpleado extends JPanel
{
	private static final long serialVersionUID = 1L;
	private JPanel panel;
	private JLabel lblCveEmpleado;
	private JIntegerField txtCveEmpleado;
	private JLabel lblNombre;
	private JUpperCaseField txtNombre;
	private JLabel lblDireccion;
	private JUpperCaseField txtDireccion;
	private JLabel lblTelefono;
	private JIntegerField txtTelefono;
	private JLabel lblPaterno;
	private JUpperCaseField txtPaterno;
	private JLabel lblMaterno;
	private JUpperCaseField txtMaterno;
	private JLabel lblArea;
	private JComboBox<Area> cboArea;
	private JLabel lblFechaAlta;
	private JDate txtFechaAlta;
	private JLabel lblFechaBaja;
	private JDate txtFechaBaja;
	private JLabel lblStatus;
	private JCheckBox chkActivo;
	private JLabel lblCorreo;
	private JTextField txtCorreo;
	private JLabel lblCodigoPostal;
	private JIntegerField txtCodigoPostal;
	private JLabel lblTaller;
	private JComboBox<Taller> cboTaller;
	private FrmEmpleado unPadre;
	private JLabel lblAlmacen;
	private JComboBox<Almacen> cboAlmacen;
	
	public PnlEmpleado(FrmEmpleado unPadre)
	{
		this.unPadre = unPadre;
		initialize();
		addListeners();
	}
	
	private void addListeners() 
	{
		getTxtCveEmpleado().addActionListener(e -> eventoTxtCveEmpleado());
	}
	
	private void eventoTxtCveEmpleado() 
	{
		unPadre.eventoTxtCveEmpleado();
	}

	public void eventoBuscarXClaveEmpleado() 
	{
		try 
		{
			if(getTxtCveEmpleado().getInteger() == null || getTxtCveEmpleado().getInteger().intValue() == 0)
			{
				unPadre.dialogo.dialogoMensajeAdvertencia("No ha ingresado una clave de empleado");
				return;
			}
			
			Empleado vo = new Empleado();
			vo.setCveEmpleado(getTxtCveEmpleado().getInteger());
			unPadre.getCtrl().buscaEmpleadoXclave(vo);
		
			if(unPadre.getCtrl().getUnEmpleado() == null)
			{
				unPadre.dialogo.dialogoMensajeAdvertencia("No se encontro la clave de empleado");
				eventoNuevo();
				return;
			}
		
			muestraDetalleEmpleado();
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			unPadre.dialogo.dialogoMensajeError("Ocurrio un problema al buscar la clave de empleado");
		}
	}
	
	public void eventoNuevo() 
	{
		txtCveEmpleado.setInteger(null);
		txtNombre.setText("");
		txtPaterno.setText("");
		txtMaterno.setText("");
		txtCodigoPostal.setInteger(null);
		txtCorreo.setText("");
		txtDireccion.setText("");
		txtTelefono.setInteger(null);
		txtFechaBaja.setDate(null);
		chkActivo.setSelected(true);
	
		unPadre.getCtrl().setUnEmpleado(null);	
	}
	
	public void eventoGuardar() 
	{
		try 
		{
			if(!validaDatosFormulario())
				return;
			
			Empleado vo = null;
			
			if(unPadre.getCtrl().getUnEmpleado() != null)
			{
				vo = unPadre.getCtrl().getUnEmpleado();
				vo.setUserModif(null);
				vo.setDateModif(new Date());
			}
			else
			{
				vo = new Empleado();
				vo.setUserCreate(null);
				vo.setDateCreate(new Date());
			}
			
			vo.setCveEmpleado(txtCveEmpleado.getInteger());
			vo.setNombre(txtNombre.getText().trim());
			vo.setPaterno(txtPaterno.getText().trim());
			vo.setMaterno(txtMaterno.getText().trim());
			vo.setDireccion(txtDireccion.getText().trim());
			vo.setCodigoPostal(txtCodigoPostal.getInteger());
			vo.setTelefono(txtTelefono.getInteger());
			vo.setAlmacen(null);
			vo.setArea(null);
			vo.setTaller(null);

			if(cboAlmacen.getSelectedIndex() > 0)
				vo.setAlmacen( (Almacen) cboAlmacen.getSelectedItem());
			
			if(cboArea.getSelectedIndex() > 0)
				vo.setArea( (Area) cboArea.getSelectedItem());

			if(cboTaller.getSelectedIndex() > 0)
				vo.setTaller( (Taller) cboTaller.getSelectedItem());
			
			
			
			vo.setEmail(txtCorreo.getText().trim());
			vo.setStatus(chkActivo.isSelected()? 1 : 0);
			
			if(vo.getId() == null)
			{
				vo.setFechaAlta(new Date());
				
				unPadre.getCtrl().guardaEntidad(vo);
				unPadre.dialogo.dialogoMensaje("Se guardo correctamente la informacion del empleado");
			}
			else
			{
				if(!chkActivo.isSelected())
				{
					if(!unPadre.dialogo.dialogoPregunta("Esta seguro que desea inactivar al empleado?"))
						return;
				
					vo.setFechaBaja(new Date());
				}
				
				unPadre.getCtrl().modificaEntidad(vo);
				unPadre.dialogo.dialogoMensaje("Se actualizo correctamente la informacion del empleado");
			}

			eventoNuevo();
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			unPadre.dialogo.dialogoMensajeError("Ocurrio un problema al guardar");
		}
	}
	
	private boolean validaDatosFormulario() throws Exception 
	{
		if(getTxtCveEmpleado().getInteger() == null || getTxtCveEmpleado().getInteger().intValue() == 0) 
		{
			unPadre.dialogo.dialogoMensajeAdvertencia("No se ha dado una clave de empleado");
			return false;
		}
		
		if(getTxtNombre().getText().trim().equalsIgnoreCase("")) 
		{
			unPadre.dialogo.dialogoMensajeAdvertencia("No se ha dado un nombre de empleado");
			return false;
		}
		
		if(getTxtPaterno().getText().trim().equalsIgnoreCase("")) 
		{
			unPadre.dialogo.dialogoMensajeAdvertencia("No se ha dado un apellido paterno del empleado");
			return false;
		}
		
		if(getCboAlmacen().getSelectedIndex() == 0)
		{
			unPadre.dialogo.dialogoMensajeAdvertencia("No ha seleccionado un almacen para el empleado");
			return false;
		}
		
		if(getCboArea().getSelectedIndex() == 0)
		{
			unPadre.dialogo.dialogoMensajeAdvertencia("No ha seleccionado un area para el empleado");
			return false;
		}
		
		if(getTxtFechaAlta().getDate() == null)
		{
			unPadre.dialogo.dialogoMensajeAdvertencia("No se ha dado la fecha de alta");
			return false;
		}
		
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		cal.set(Calendar.HOUR, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND, 0);
		
		if(getTxtFechaAlta().getDate().after(cal.getTime()))
		{
			unPadre.dialogo.dialogoMensajeAdvertencia("La fecha de alta no debe ser mayor a la fecha actual");
			return false;
		}
		
		return true;
	}

	private void initialize() 
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		setLayout(gridBagLayout);
		
		GridBagConstraints gbc_panel = new GridBagConstraints();
		gbc_panel.fill = GridBagConstraints.BOTH;
		gbc_panel.gridx = 0;
		gbc_panel.gridy = 0;
		add(getPanel(), gbc_panel);
	}
	
	private JPanel getPanel() 
	{
		if (panel == null) 
		{
			panel = new JPanel();
			GridBagLayout gbl_panel = new GridBagLayout();
			panel.setLayout(gbl_panel);
			GridBagConstraints gbc_lblCveEmpleado = new GridBagConstraints();
			gbc_lblCveEmpleado.insets = new Insets(5,5,5,5);
			gbc_lblCveEmpleado.anchor = GridBagConstraints.EAST;
			gbc_lblCveEmpleado.gridx = 0;
			gbc_lblCveEmpleado.gridy = 0;
			panel.add(getLblCveEmpleado(), gbc_lblCveEmpleado);
			GridBagConstraints gbc_txtCveEmpleado = new GridBagConstraints();
			gbc_txtCveEmpleado.anchor = GridBagConstraints.WEST;
			gbc_txtCveEmpleado.insets = new Insets(5,5,5,5);
			gbc_txtCveEmpleado.gridx = 1;
			gbc_txtCveEmpleado.gridy = 0;
			panel.add(getTxtCveEmpleado(), gbc_txtCveEmpleado);
			GridBagConstraints gbc_lblNombre = new GridBagConstraints();
			gbc_lblNombre.anchor = GridBagConstraints.EAST;
			gbc_lblNombre.insets = new Insets(5,5,5,5);
			gbc_lblNombre.gridx = 0;
			gbc_lblNombre.gridy = 1;
			panel.add(getLblNombre(), gbc_lblNombre);
			GridBagConstraints gbc_txtNombre = new GridBagConstraints();
			gbc_txtNombre.anchor = GridBagConstraints.WEST;
			gbc_txtNombre.insets = new Insets(5,5,5,5);
			gbc_txtNombre.gridx = 1;
			gbc_txtNombre.gridy = 1;
			panel.add(getTxtNombre(), gbc_txtNombre);
			GridBagConstraints gbc_lblPaterno = new GridBagConstraints();
			gbc_lblPaterno.anchor = GridBagConstraints.EAST;
			gbc_lblPaterno.insets = new Insets(5,5,5,5);
			gbc_lblPaterno.gridx = 0;
			gbc_lblPaterno.gridy = 2;
			panel.add(getLblPaterno(), gbc_lblPaterno);
			GridBagConstraints gbc_txtPaterno = new GridBagConstraints();
			gbc_txtPaterno.anchor = GridBagConstraints.WEST;
			gbc_txtPaterno.insets = new Insets(5,5,5,5);
			gbc_txtPaterno.gridx = 1;
			gbc_txtPaterno.gridy = 2;
			panel.add(getTxtPaterno(), gbc_txtPaterno);
			GridBagConstraints gbc_lblMaterno = new GridBagConstraints();
			gbc_lblMaterno.anchor = GridBagConstraints.EAST;
			gbc_lblMaterno.insets = new Insets(5,5,5,5);
			gbc_lblMaterno.gridx = 0;
			gbc_lblMaterno.gridy = 3;
			panel.add(getLblMaterno(), gbc_lblMaterno);
			GridBagConstraints gbc_txtMaterno = new GridBagConstraints();
			gbc_txtMaterno.anchor = GridBagConstraints.WEST;
			gbc_txtMaterno.insets = new Insets(5,5,5,5);
			gbc_txtMaterno.gridx = 1;
			gbc_txtMaterno.gridy = 3;
			panel.add(getTxtMaterno(), gbc_txtMaterno);
			GridBagConstraints gbc_lblDireccion = new GridBagConstraints();
			gbc_lblDireccion.anchor = GridBagConstraints.EAST;
			gbc_lblDireccion.insets = new Insets(5,5,5,5);
			gbc_lblDireccion.gridx = 0;
			gbc_lblDireccion.gridy = 4;
			panel.add(getLblDireccion(), gbc_lblDireccion);
			GridBagConstraints gbc_txtDireccion = new GridBagConstraints();
			gbc_txtDireccion.insets = new Insets(5,5,5,5);
			gbc_txtDireccion.fill = GridBagConstraints.WEST;
			gbc_txtDireccion.gridx = 1;
			gbc_txtDireccion.gridy = 4;
			panel.add(getTxtDireccion(), gbc_txtDireccion);
			GridBagConstraints gbc_lblCodigoPostal = new GridBagConstraints();
			gbc_lblCodigoPostal.anchor = GridBagConstraints.EAST;
			gbc_lblCodigoPostal.insets = new Insets(5,5,5,5);
			gbc_lblCodigoPostal.gridx = 0;
			gbc_lblCodigoPostal.gridy = 5;
			panel.add(getLblCodigoPostal(), gbc_lblCodigoPostal);
			GridBagConstraints gbc_txtCodigoPostal = new GridBagConstraints();
			gbc_txtCodigoPostal.anchor = GridBagConstraints.WEST;
			gbc_txtCodigoPostal.insets = new Insets(5,5,5,5);
			gbc_txtCodigoPostal.gridx = 1;
			gbc_txtCodigoPostal.gridy = 5;
			panel.add(getTxtCodigoPostal(), gbc_txtCodigoPostal);
			GridBagConstraints gbc_lblTelefono = new GridBagConstraints();
			gbc_lblTelefono.anchor = GridBagConstraints.EAST;
			gbc_lblTelefono.insets = new Insets(5,5,5,5);
			gbc_lblTelefono.gridx = 0;
			gbc_lblTelefono.gridy = 6;
			panel.add(getLblTelefono(), gbc_lblTelefono);
			GridBagConstraints gbc_txtTelefono = new GridBagConstraints();
			gbc_txtTelefono.anchor = GridBagConstraints.WEST;
			gbc_txtTelefono.insets = new Insets(5,5,5,5);
			gbc_txtTelefono.gridx = 1;
			gbc_txtTelefono.gridy = 6;
			panel.add(getTxtTelefono(), gbc_txtTelefono);
			GridBagConstraints gbc_lblAlmacen = new GridBagConstraints();
			gbc_lblAlmacen.anchor = GridBagConstraints.EAST;
			gbc_lblAlmacen.insets = new Insets(5,5,5,5);
			gbc_lblAlmacen.gridx = 0;
			gbc_lblAlmacen.gridy = 7;
			panel.add(getLblAlmacen(), gbc_lblAlmacen);
			GridBagConstraints gbc_cboAlmacen = new GridBagConstraints();
			gbc_cboAlmacen.insets = new Insets(5,5,5,5);
			gbc_cboAlmacen.anchor = GridBagConstraints.WEST;
			gbc_cboAlmacen.gridx = 1;
			gbc_cboAlmacen.gridy = 7;
			panel.add(getCboAlmacen(), gbc_cboAlmacen);
			GridBagConstraints gbc_lblArea = new GridBagConstraints();
			gbc_lblArea.anchor = GridBagConstraints.EAST;
			gbc_lblArea.insets = new Insets(5,5,5,5);
			gbc_lblArea.gridx = 0;
			gbc_lblArea.gridy = 8;
			panel.add(getLblArea(), gbc_lblArea);
			GridBagConstraints gbc_cboArea = new GridBagConstraints();
			gbc_cboArea.anchor = GridBagConstraints.WEST;
			gbc_cboArea.insets = new Insets(5, 5, 5, 5);
			gbc_cboArea.gridx = 1;
			gbc_cboArea.gridy = 8;
			panel.add(getCboArea(), gbc_cboArea);
			GridBagConstraints gbc_lblTaller = new GridBagConstraints();
			gbc_lblTaller.anchor = GridBagConstraints.EAST;
			gbc_lblTaller.insets = new Insets(5,5,5,5);
			gbc_lblTaller.gridx = 0;
			gbc_lblTaller.gridy = 9;
			panel.add(getLblTaller(), gbc_lblTaller);
			GridBagConstraints gbc_cboTaller = new GridBagConstraints();
			gbc_cboTaller.anchor = GridBagConstraints.WEST;
			gbc_cboTaller.insets = new Insets(5,5,5,5);
			gbc_cboTaller.gridx = 1;
			gbc_cboTaller.gridy = 9;
			panel.add(getCboTaller(), gbc_cboTaller);
			GridBagConstraints gbc_lblFechaAlta = new GridBagConstraints();
			gbc_lblFechaAlta.anchor = GridBagConstraints.EAST;
			gbc_lblFechaAlta.insets = new Insets(5,5,5,5);
			gbc_lblFechaAlta.gridx = 0;
			gbc_lblFechaAlta.gridy = 10;
			panel.add(getLblFechaAlta(), gbc_lblFechaAlta);
			GridBagConstraints gbc_txtFechaAlta = new GridBagConstraints();
			gbc_txtFechaAlta.anchor = GridBagConstraints.WEST;
			gbc_txtFechaAlta.insets = new Insets(5,5,5,5);
			gbc_txtFechaAlta.gridx = 1;
			gbc_txtFechaAlta.gridy = 10;
			panel.add(getTxtFechaAlta(), gbc_txtFechaAlta);
			GridBagConstraints gbc_lblFechaBaja = new GridBagConstraints();
			gbc_lblFechaBaja.anchor = GridBagConstraints.EAST;
			gbc_lblFechaBaja.insets = new Insets(5,5,5,5);
			gbc_lblFechaBaja.gridx = 0;
			gbc_lblFechaBaja.gridy = 11;
			panel.add(getLblFechaBaja(), gbc_lblFechaBaja);
			GridBagConstraints gbc_txtFechaBaja = new GridBagConstraints();
			gbc_txtFechaBaja.anchor = GridBagConstraints.WEST;
			gbc_txtFechaBaja.insets = new Insets(5,5,5,5);
			gbc_txtFechaBaja.gridx = 1;
			gbc_txtFechaBaja.gridy = 11;
			panel.add(getTxtFechaBaja(), gbc_txtFechaBaja);
			GridBagConstraints gbc_lblCorreo = new GridBagConstraints();
			gbc_lblCorreo.anchor = GridBagConstraints.EAST;
			gbc_lblCorreo.insets = new Insets(5,5,5,5);
			gbc_lblCorreo.gridx = 0;
			gbc_lblCorreo.gridy = 12;
			panel.add(getLblCorreo(), gbc_lblCorreo);
			GridBagConstraints gbc_txtCorreo = new GridBagConstraints();
			gbc_txtCorreo.anchor = GridBagConstraints.WEST;
			gbc_txtCorreo.insets = new Insets(5,5,5,5);
			gbc_txtCorreo.gridx = 1;
			gbc_txtCorreo.gridy = 12;
			panel.add(getTxtCorreo(), gbc_txtCorreo);
			GridBagConstraints gbc_lblStatus = new GridBagConstraints();
			gbc_lblStatus.anchor = GridBagConstraints.EAST;
			gbc_lblStatus.insets = new Insets(5,5,5,5);
			gbc_lblStatus.gridx = 0;
			gbc_lblStatus.gridy = 14;
			panel.add(getLblStatus(), gbc_lblStatus);
			GridBagConstraints gbc_chkActivo = new GridBagConstraints();
			gbc_chkActivo.anchor = GridBagConstraints.WEST;
			gbc_chkActivo.insets = new Insets(5,5,5,5);
			gbc_chkActivo.gridx = 1;
			gbc_chkActivo.gridy = 14;
			panel.add(getChkActivo(), gbc_chkActivo);
		}
		return panel;
	}
	
	private JLabel getLblCveEmpleado() 
	{
		if (lblCveEmpleado == null) 
		{
			lblCveEmpleado = new JLabel("Clave de Empleado:");
		}
		return lblCveEmpleado;
	}
	
	private JIntegerField getTxtCveEmpleado() 
	{
		if (txtCveEmpleado == null) 
		{
			txtCveEmpleado = new JIntegerField();
			txtCveEmpleado.setMinimumSize(new Dimension(100,22));
			txtCveEmpleado.setMaximumSize(new Dimension(100,22));
			txtCveEmpleado.setPreferredSize(new Dimension(100,22));
		}
		return txtCveEmpleado;
	}
	
	private JLabel getLblNombre()
	{
		if (lblNombre == null) 
		{
			lblNombre = new JLabel("Nombre(s) de empleado:");
		}
		return lblNombre;
	}
	private JUpperCaseField getTxtNombre() 
	{
		if (txtNombre == null) 
		{
			txtNombre = new JUpperCaseField();
			txtNombre.setMinimumSize(new Dimension(200,22));
			txtNombre.setMaximumSize(new Dimension(200,22));
			txtNombre.setPreferredSize(new Dimension(200,22));
		}
		return txtNombre;
	}
	
	private JLabel getLblDireccion() 
	{
		if (lblDireccion == null) 
		{
			lblDireccion = new JLabel("Domicilio:");
		}
		return lblDireccion;
	}
	
	private JUpperCaseField getTxtDireccion() 
	{
		if (txtDireccion == null) 
		{
			txtDireccion = new JUpperCaseField();
			txtDireccion.setMinimumSize(new Dimension(450,22));
			txtDireccion.setMaximumSize(new Dimension(450,22));
			txtDireccion.setPreferredSize(new Dimension(450,22));
		}
		return txtDireccion;
	}
	
	private JLabel getLblTelefono() 
	{
		if (lblTelefono == null) 
		{
			lblTelefono = new JLabel("Telefono:");
		}
		return lblTelefono;
	}
	
	private JIntegerField getTxtTelefono() 
	{
		if (txtTelefono == null) 
		{
			txtTelefono = new JIntegerField();
			txtTelefono.setMinimumSize(new Dimension(120,22));
			txtTelefono.setMaximumSize(new Dimension(120,22));
			txtTelefono.setPreferredSize(new Dimension(120,22));
		}
		return txtTelefono;
	}
	
	private JLabel getLblPaterno()
	{
		if (lblPaterno == null) 
		{
			lblPaterno = new JLabel("Apellido paterno:");
		}
		return lblPaterno;
	}
	
	private JUpperCaseField getTxtPaterno() 
	{
		if (txtPaterno == null)
		{
			txtPaterno = new JUpperCaseField();
			txtPaterno.setMinimumSize(new Dimension(200,22));
			txtPaterno.setMaximumSize(new Dimension(200,22));
			txtPaterno.setPreferredSize(new Dimension(200,22));
		}
		return txtPaterno;
	}
	
	private JLabel getLblMaterno() 
	{
		if (lblMaterno == null) 
		{
			lblMaterno = new JLabel("Apellido materno:");
		}
		return lblMaterno;
	}
	private JUpperCaseField getTxtMaterno() 
	{
		if (txtMaterno == null) 
		{
			txtMaterno = new JUpperCaseField();
			txtMaterno.setMinimumSize(new Dimension(200,22));
			txtMaterno.setMaximumSize(new Dimension(200,22));
			txtMaterno.setPreferredSize(new Dimension(200,22));
		}
		return txtMaterno;
	}
	
	private JLabel getLblArea() 
	{
		if (lblArea == null) 
		{
			lblArea = new JLabel("Area:");
		}
		return lblArea;
	}
	
	private JLabel getLblFechaAlta() 
	{
		if (lblFechaAlta == null) 
		{
			lblFechaAlta = new JLabel("Fecha de alta:");
		}
		return lblFechaAlta;
	}
	
	private JDate getTxtFechaAlta() 
	{
		if (txtFechaAlta == null) 
		{
			txtFechaAlta = new JDate();
			txtFechaAlta.setMinimumSize(new Dimension(120,22));
			txtFechaAlta.setMaximumSize(new Dimension(120,22));
			txtFechaAlta.setPreferredSize(new Dimension(120,22));
			txtFechaAlta.setDate(new Date());
			txtFechaAlta.setEditable(false);
		}
		return txtFechaAlta;
	}
	
	private JLabel getLblFechaBaja() 
	{
		if (lblFechaBaja == null) 
		{
			lblFechaBaja = new JLabel("Fecha de baja:");
		}
		return lblFechaBaja;
	}
	
	private JDate getTxtFechaBaja() 
	{
		if (txtFechaBaja == null)
		{
			txtFechaBaja = new JDate();
			txtFechaBaja.setMinimumSize(new Dimension(120,22));
			txtFechaBaja.setMaximumSize(new Dimension(120,22));
			txtFechaBaja.setPreferredSize(new Dimension(120,22));
		}
		return txtFechaBaja;
	}
	
	private JLabel getLblStatus() 
	{
		if (lblStatus == null)
		{
			lblStatus = new JLabel("Estatus:");
		}
		return lblStatus;
	}
	
	private JCheckBox getChkActivo() 
	{
		if (chkActivo == null) 
		{
			chkActivo = new JCheckBox("Activo");
			chkActivo.setSelected(true);
		}
		return chkActivo;
	}
	
	private JLabel getLblCorreo()
{
		if (lblCorreo == null) 
		{
			lblCorreo = new JLabel("Correo electronico:");
		}
		return lblCorreo;
	}
	
	private JTextField getTxtCorreo() 
	{
		if (txtCorreo == null) 
		{
			txtCorreo = new JTextField();
			txtCorreo.setMinimumSize(new Dimension(300,26));
			txtCorreo.setMaximumSize(new Dimension(300,26));
			txtCorreo.setPreferredSize(new Dimension(300,26));
		}
		return txtCorreo;
	}
	private JLabel getLblCodigoPostal() 
	{
		if (lblCodigoPostal == null) 
		{
			lblCodigoPostal = new JLabel("Codigo postal:");
		}
		return lblCodigoPostal;
	}
	
	private JIntegerField getTxtCodigoPostal() 
	{
		if (txtCodigoPostal == null) 
		{
			txtCodigoPostal = new JIntegerField();
			txtCodigoPostal.setMinimumSize(new Dimension(80,22));
			txtCodigoPostal.setMaximumSize(new Dimension(80,22));
			txtCodigoPostal.setPreferredSize(new Dimension(80,22));
		}
		return txtCodigoPostal;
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
			cboTaller.setMinimumSize(new Dimension(250,22));
			cboTaller.setMaximumSize(new Dimension(250,22));
			cboTaller.setPreferredSize(new Dimension(250,22));
			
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
	
	private JComboBox<Area> getCboArea() 
	{
		if (cboArea == null) 
		{
			cboArea = new JComboBox<Area>();
			cboArea.setMinimumSize(new Dimension(250,22));
			cboArea.setMaximumSize(new Dimension(250,22));
			cboArea.setPreferredSize(new Dimension(250,22));
			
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
	
	public void llenaComboAlmacenes(List<Almacen> lstAlmacenes) 
	{
		lstAlmacenes.stream().forEach(e -> cboAlmacen.addItem(e));
	}

	public void llenaComboAreas(List<Area> lstAreas) 
	{
		lstAreas.stream().forEach(e -> cboArea.addItem(e));
	}

	public void llenaComboTaller(List<Taller> lstTalleres)
	{
		lstTalleres.stream().forEach(e -> cboTaller.addItem(e));
	}

	public void muestraDetalleEmpleado() 
	{
		txtCveEmpleado.setInteger(unPadre.getCtrl().getUnEmpleado().getCveEmpleado());
		txtNombre.setText(unPadre.getCtrl().getUnEmpleado().getNombre());
		txtPaterno.setText(unPadre.getCtrl().getUnEmpleado().getPaterno());
		txtMaterno.setText(unPadre.getCtrl().getUnEmpleado().getMaterno());
		txtCodigoPostal.setInteger(unPadre.getCtrl().getUnEmpleado().getCodigoPostal());
		txtCorreo.setText(unPadre.getCtrl().getUnEmpleado().getEmail());
		txtDireccion.setText(unPadre.getCtrl().getUnEmpleado().getDireccion());
		txtTelefono.setText("" +unPadre.getCtrl().getUnEmpleado().getTelefono());
		txtFechaAlta.setDate(unPadre.getCtrl().getUnEmpleado().getFechaAlta());
		txtFechaBaja.setDate(unPadre.getCtrl().getUnEmpleado().getFechaBaja());
		chkActivo.setSelected(unPadre.getCtrl().getUnEmpleado().getStatus().intValue() == 1? true : false);
		
		cboAlmacen.setSelectedIndex(0);
		cboArea.setSelectedIndex(0);
		cboTaller.setSelectedIndex(0);
		
		if(unPadre.getCtrl().getUnEmpleado().getAlmacen() != null)
			cboAlmacen.setSelectedItem(unPadre.getCtrl().getUnEmpleado().getAlmacen());
		
		if(unPadre.getCtrl().getUnEmpleado().getArea() != null)
			cboArea.setSelectedItem(unPadre.getCtrl().getUnEmpleado().getArea());
		
		if(unPadre.getCtrl().getUnEmpleado().getTaller() != null)
			cboTaller.setSelectedItem(unPadre.getCtrl().getUnEmpleado().getTaller());
	}
	
	private JLabel getLblAlmacen() 
	{
		if (lblAlmacen == null) {
			lblAlmacen = new JLabel("Almacen:");
		}
		return lblAlmacen;
	}
	
	private JComboBox<Almacen> getCboAlmacen() 
	{
		if (cboAlmacen == null) 
		{
			cboAlmacen = new JComboBox<Almacen>();
			cboAlmacen.setMinimumSize(new Dimension(250,22));
			cboAlmacen.setMaximumSize(new Dimension(250,22));
			cboAlmacen.setPreferredSize(new Dimension(250,22));
			
			Almacen unAlmacen = new Almacen();
			unAlmacen.setId(new Integer(-1));
			unAlmacen.setNombreAlmacen("Seleccione una almacen");
			cboAlmacen.addItem(unAlmacen);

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

	
}
