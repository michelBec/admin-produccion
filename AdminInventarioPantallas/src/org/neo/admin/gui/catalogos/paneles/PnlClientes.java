package org.neo.admin.gui.catalogos.paneles;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Date;

import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.neo.admin.gui.administracion.FrmClientes;
import org.neo.admin.gui.infraestructura.JIntegerField;
import org.neo.admin.gui.infraestructura.JUpperCaseField;

import entidades.hibernate.administracion.entidades.Cliente;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class PnlClientes extends JPanel
{
	private static final long serialVersionUID = 1L;
	private JPanel pnlCampos;
	private JLabel lblCodigo;
	private JUpperCaseField txtCodigoCliente;
	private JLabel lblNombre;
	private JUpperCaseField txtNombre;
	private JLabel lblRFC;
	private JUpperCaseField txtRFC;
	private JLabel lblDireccion;
	private JUpperCaseField txtDireccion;
	private JLabel lblTelefono1;
	private JIntegerField txtTelefono1;
	private JLabel lblTelefono2;
	private JIntegerField txtTelefono2;
	private JCheckBox chkActivo;
	private FrmClientes padre;
	
	public PnlClientes(FrmClientes frmClientes) 
	{
		this.padre = frmClientes;
		initialize();
	}
	
	public void eventoGuardar() 
	{
		try 
		{
			if(!validaFormlario())
				return;
			
			Cliente vo;
			if(padre.getCtrl().getUnCliente() != null)
			{
				vo = padre.getCtrl().getUnCliente();
				vo.setUserModif(1);
				vo.setDateModif(new Date());
			}
			else 
			{
				vo = new Cliente();
				vo.setUserCreate(1);
				vo.setDateCreate(new Date());
			}
			
			vo.setCodigoCliente(txtCodigoCliente.getText().trim());
			vo.setNombre(txtNombre.getText().trim());
			vo.setDireccion(txtDireccion.getText().trim());
			vo.setRfc(txtRFC.getText().trim());
			vo.setTelefono1(txtTelefono1.getInteger());
			vo.setTelefono2(txtTelefono2.getInteger());
			vo.setStatus(chkActivo.isSelected()? 1:0);
			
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
	
	public void eventoNuevo() 
	{
		txtCodigoCliente.setText("");
		txtNombre.setText("");
		txtDireccion.setText("");
		txtRFC.setText("");
		txtTelefono1.setText("");
		txtTelefono2.setText("");
		chkActivo.setSelected(true);
		
		padre.getCtrl().setUnCliente(null);
	}

	private boolean validaFormlario() throws Exception 
	{
		if(getTxtCodigoCliente().getText().trim().equalsIgnoreCase(""))
		{
			padre.dialogo.dialogoMensajeAdvertencia("No se ha dado un codigo de cliente");
			return false;
		}
		
		if(getTxtNombre().getText().trim().equalsIgnoreCase(""))
		{
			padre.dialogo.dialogoMensajeAdvertencia("No se ha dado un nombre de cliente");
			return false;
		}
		
		if(getTxtRFC().getText().trim().equalsIgnoreCase(""))
		{
			padre.dialogo.dialogoMensajeAdvertencia("No se ha dado un RFC de cliente");
			return false;
		}
		
		if(padre.getCtrl().getUnCliente() != null)
		{
			if(! padre.getCtrl().getUnCliente().getCodigoCliente().equalsIgnoreCase(getTxtCodigoCliente().getText().trim()))
			{
				Cliente vo = new Cliente();
				vo.setCodigoCliente(getTxtCodigoCliente().getText().trim());
				vo = padre.getCtrl().buscaClienteXclave(vo);
				
				if(vo != null)
				{
					padre.dialogo.dialogoMensajeAdvertencia("El codigo de cliente ya existe, ingresar otro diferente");
					padre.getCtrl().setUnCliente(null);
					return false;
				}
			}
			
			if(! padre.getCtrl().getUnCliente().getRfc().equalsIgnoreCase(getTxtRFC().getText().trim()))
			{
				Cliente vo = new Cliente();
				vo.setRfc(getTxtRFC().getText().trim());
				vo = padre.getCtrl().buscaClienteXRFC(vo);
				
				if(vo != null)
				{
					padre.dialogo.dialogoMensajeAdvertencia("El RFC de cliente ya existe, ingresar otro diferente");
					padre.getCtrl().setUnCliente(null);
					return false;
				}
			}
		}
		else
		{
			Cliente vo = new Cliente();
			vo.setCodigoCliente(getTxtCodigoCliente().getText().trim());
			vo = padre.getCtrl().buscaClienteXclave(vo);
			
			if(vo != null)
			{
				padre.dialogo.dialogoMensajeAdvertencia("El RFC de cliente ya existe, ingresar otro diferente");
				padre.getCtrl().setUnCliente(null);
				return false;
			}
			
			vo = new Cliente();
			vo.setRfc(getTxtRFC().getText().trim());
			vo = padre.getCtrl().buscaClienteXRFC(vo);
			
			if(vo != null)
			{
				padre.dialogo.dialogoMensajeAdvertencia("El RFC de cliente ya existe, ingresar otro diferente");
				padre.getCtrl().setUnCliente(null);
				return false;
			}
		}
		
		return true;
	}

	private void initialize() 
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		setLayout(gridBagLayout);
		GridBagConstraints gbc_pnlCampos = new GridBagConstraints();
		gbc_pnlCampos.fill = GridBagConstraints.BOTH;
		gbc_pnlCampos.gridx = 0;
		gbc_pnlCampos.gridy = 0;
		gbc_pnlCampos.weightx = 1;
		gbc_pnlCampos.weighty = 1;
		add(getPnlCampos(), gbc_pnlCampos);
	}

	private JPanel getPnlCampos() 
	{
		if (pnlCampos == null) 
		{
			pnlCampos = new JPanel();
			GridBagLayout gbl_pnlCampos = new GridBagLayout();
			pnlCampos.setLayout(gbl_pnlCampos);
			GridBagConstraints gbc_lblCodigo = new GridBagConstraints();
			gbc_lblCodigo.insets = new Insets(5,5,5,5);
			gbc_lblCodigo.anchor = GridBagConstraints.EAST;
			gbc_lblCodigo.gridx = 0;
			gbc_lblCodigo.gridy = 0;
			pnlCampos.add(getLblCodigo(), gbc_lblCodigo);
			GridBagConstraints gbc_txtCodigoCliente = new GridBagConstraints();
			gbc_txtCodigoCliente.insets = new Insets(5,5,5,5);
			gbc_txtCodigoCliente.anchor = GridBagConstraints.WEST;
			gbc_txtCodigoCliente.gridx = 1;
			gbc_txtCodigoCliente.gridy = 0;
			pnlCampos.add(getTxtCodigoCliente(), gbc_txtCodigoCliente);
			GridBagConstraints gbc_lblNombre = new GridBagConstraints();
			gbc_lblNombre.anchor = GridBagConstraints.EAST;
			gbc_lblNombre.insets = new Insets(5,5,5,5);
			gbc_lblNombre.gridx = 0;
			gbc_lblNombre.gridy = 1;
			pnlCampos.add(getLblNombre(), gbc_lblNombre);
			GridBagConstraints gbc_txtNombre = new GridBagConstraints();
			gbc_txtNombre.insets = new Insets(5,5,5,5);
			gbc_txtNombre.anchor = GridBagConstraints.WEST;
			gbc_txtNombre.gridx = 1;
			gbc_txtNombre.gridy = 1;
			pnlCampos.add(getTxtNombre(), gbc_txtNombre);
			GridBagConstraints gbc_lblRFC = new GridBagConstraints();
			gbc_lblRFC.anchor = GridBagConstraints.EAST;
			gbc_lblRFC.insets = new Insets(5,5,5,5);
			gbc_lblRFC.gridx = 0;
			gbc_lblRFC.gridy = 2;
			pnlCampos.add(getLblRFC(), gbc_lblRFC);
			GridBagConstraints gbc_txtRFC = new GridBagConstraints();
			gbc_txtRFC.insets = new Insets(5,5,5,5);
			gbc_txtRFC.anchor = GridBagConstraints.WEST;
			gbc_txtRFC.gridx = 1;
			gbc_txtRFC.gridy = 2;
			pnlCampos.add(getTxtRFC(), gbc_txtRFC);
			GridBagConstraints gbc_lblDireccion = new GridBagConstraints();
			gbc_lblDireccion.anchor = GridBagConstraints.EAST;
			gbc_lblDireccion.insets = new Insets(5,5,5,5);
			gbc_lblDireccion.gridx = 0;
			gbc_lblDireccion.gridy = 3;
			pnlCampos.add(getLblDireccion(), gbc_lblDireccion);
			GridBagConstraints gbc_txtDireccion = new GridBagConstraints();
			gbc_txtDireccion.insets = new Insets(5,5,5,5);
			gbc_txtDireccion.anchor = GridBagConstraints.WEST;
			gbc_txtDireccion.gridx = 1;
			gbc_txtDireccion.gridy = 3;
			pnlCampos.add(getTxtDireccion(), gbc_txtDireccion);
			GridBagConstraints gbc_lblTelefono1 = new GridBagConstraints();
			gbc_lblTelefono1.anchor = GridBagConstraints.EAST;
			gbc_lblTelefono1.insets = new Insets(5,5,5,5);
			gbc_lblTelefono1.gridx = 0;
			gbc_lblTelefono1.gridy = 4;
			pnlCampos.add(getLblTelefono1(), gbc_lblTelefono1);
			GridBagConstraints gbc_txtTelefono1 = new GridBagConstraints();
			gbc_txtTelefono1.insets = new Insets(5,5,5,5);
			gbc_txtTelefono1.anchor = GridBagConstraints.WEST;
			gbc_txtTelefono1.gridx = 1;
			gbc_txtTelefono1.gridy = 4;
			pnlCampos.add(getTxtTelefono1(), gbc_txtTelefono1);
			GridBagConstraints gbc_lblTelefono2 = new GridBagConstraints();
			gbc_lblTelefono2.anchor = GridBagConstraints.EAST;
			gbc_lblTelefono2.insets = new Insets(5,5,5,5);
			gbc_lblTelefono2.gridx = 0;
			gbc_lblTelefono2.gridy = 5;
			pnlCampos.add(getLblTelefono2(), gbc_lblTelefono2);
			GridBagConstraints gbc_txtTelefono2 = new GridBagConstraints();
			gbc_txtTelefono2.insets = new Insets(5,5,5,5);
			gbc_txtTelefono2.anchor = GridBagConstraints.WEST;
			gbc_txtTelefono2.gridx = 1;
			gbc_txtTelefono2.gridy = 5;
			pnlCampos.add(getTxtTelefono2(), gbc_txtTelefono2);
			GridBagConstraints gbc_chkActivo = new GridBagConstraints();
			gbc_chkActivo.insets = new Insets(5,5,5,5);
			gbc_chkActivo.anchor = GridBagConstraints.WEST;
			gbc_chkActivo.gridx = 1;
			gbc_chkActivo.gridy = 6;
			pnlCampos.add(getChkActivo(), gbc_chkActivo);
		}
		return pnlCampos;
	}
	
	private JLabel getLblCodigo() 
	{
		if (lblCodigo == null) 
		{
			lblCodigo = new JLabel("Codigo de Cliente:");
		}
		return lblCodigo;
	}
	
	private JUpperCaseField getTxtCodigoCliente() 
	{
		if (txtCodigoCliente == null)
		{
			txtCodigoCliente = new JUpperCaseField();
			txtCodigoCliente.setMinimumSize(new Dimension(300,22));
			txtCodigoCliente.setMaximumSize(new Dimension(300,22));
			txtCodigoCliente.setPreferredSize(new Dimension(300,22));
		}
		return txtCodigoCliente;
	}
	
	private JLabel getLblNombre() 
	{
		if (lblNombre == null) 
		{
			lblNombre = new JLabel("Nombre:");
		}
		return lblNombre;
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
	
	private JLabel getLblRFC() 
	{
		if (lblRFC == null) 
		{
			lblRFC = new JLabel("RFC:");
		}
		return lblRFC;
	}
	
	private JUpperCaseField getTxtRFC() 
	{
		if (txtRFC == null)
		{
			txtRFC = new JUpperCaseField();
			txtRFC.setMinimumSize(new Dimension(300,22));
			txtRFC.setMaximumSize(new Dimension(300,22));
			txtRFC.setPreferredSize(new Dimension(300,22));
		}
		return txtRFC;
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
			txtDireccion.setMinimumSize(new Dimension(300,22));
			txtDireccion.setMaximumSize(new Dimension(300,22));
			txtDireccion.setPreferredSize(new Dimension(300,22));
		}
		return txtDireccion;
	}
	
	private JLabel getLblTelefono1()
	{
		if (lblTelefono1 == null) 
		{
			lblTelefono1 = new JLabel("Telefono 1:");
		}
		return lblTelefono1;
	}
	
	private JIntegerField getTxtTelefono1() 
	{
		if (txtTelefono1 == null) 
		{
			txtTelefono1 = new JIntegerField(12);
			txtTelefono1.setMinimumSize(new Dimension(120,22));
			txtTelefono1.setMaximumSize(new Dimension(120,22));
			txtTelefono1.setPreferredSize(new Dimension(120,22));
		}
		return txtTelefono1;
	}
	
	private JLabel getLblTelefono2() 
	{
		if (lblTelefono2 == null)
		{
			lblTelefono2 = new JLabel("Telefono 2:");
		}
		return lblTelefono2;
	}
	
	private JIntegerField getTxtTelefono2() 
	{
		if (txtTelefono2 == null) 
		{
			txtTelefono2 = new JIntegerField(12);
			txtTelefono2.setMinimumSize(new Dimension(120,22));
			txtTelefono2.setMaximumSize(new Dimension(120,22));
			txtTelefono2.setPreferredSize(new Dimension(120,22));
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
