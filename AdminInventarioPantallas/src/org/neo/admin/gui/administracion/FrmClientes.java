package org.neo.admin.gui.administracion;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JTabbedPane;

import org.admin.ctrl.administracion.CtrlCliente;
import org.neo.admin.gui.catalogos.paneles.PnlClientes;
import org.neo.admin.gui.catalogos.paneles.PnlClientesConsulta;
import org.neo.admin.gui.infraestructura.CommonIFrame;

import entidades.hibernate.catalogos.entidades.Empleado;

public class FrmClientes extends CommonIFrame
{
	private static final long serialVersionUID = 1L;
	
	private JTabbedPane tabPnls;
	
	private PnlClientes pnlCliente;
	private PnlClientesConsulta pnlClienteConsulta;
	
	private CtrlCliente ctrl = new CtrlCliente();
	
	public FrmClientes() 
	{
		initialize();
	}
	
	@Override
	public void inicioPrograma(String titulo, Empleado emp) 
	{
		setTitle("CLIENTES");
		addListeners();
	}
	
	private void addListeners() 
	{
		
	}
	
	@Override
	public void guardar() 
	{
		pnlCliente.eventoGuardar();
	}

	@Override
	public void nuevo() 
	{
		if(tabPnls.getSelectedIndex() == 0)
			pnlCliente.eventoNuevo();
		else
			pnlClienteConsulta.eventoNuevo();
	}
	
	private void initialize() 
	{
		setSize(new Dimension(700,400));
		
		GridBagLayout gridBagLayout = new GridBagLayout();
		getContentPane().setLayout(gridBagLayout);
		
		GridBagConstraints gbc_tabPnls = new GridBagConstraints();
		gbc_tabPnls.fill = GridBagConstraints.BOTH;
		gbc_tabPnls.gridx = 0;
		gbc_tabPnls.gridy = 1;
		gbc_tabPnls.weightx = 1;
		gbc_tabPnls.weighty = 1;
		
		getContentPane().add(getTabPnls(), gbc_tabPnls);
	}

	private JTabbedPane getTabPnls() 
	{
		if (tabPnls == null) 
		{
			tabPnls = new JTabbedPane(JTabbedPane.TOP);
			tabPnls.add("Alta", getPnlCliente());
			tabPnls.add("Consulta", getPnlClientesConsulta());
		}
		return tabPnls;
	}

	public PnlClientes getPnlCliente() 
	{
		if(pnlCliente == null)
		{
			pnlCliente = new PnlClientes(this);
		}
		return pnlCliente;
	}

	public PnlClientesConsulta getPnlClientesConsulta() 
	{
		if(pnlClienteConsulta == null)
		{
			pnlClienteConsulta = new PnlClientesConsulta();
		}
		return pnlClienteConsulta;
	}

	public CtrlCliente getCtrl() 
	{
		return ctrl;
	}
}
