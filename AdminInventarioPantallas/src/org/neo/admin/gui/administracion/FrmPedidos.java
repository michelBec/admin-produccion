package org.neo.admin.gui.administracion;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.ImageIcon;
import javax.swing.JInternalFrame;
import javax.swing.JTabbedPane;

import org.neo.admin.gui.administracion.paneles.PnlPedidos;
import org.neo.admin.gui.administracion.paneles.PnlPedidosConsulta;
import org.neo.admin.gui.infraestructura.MenuEncabezado;

public class FrmPedidos extends JInternalFrame
{
	private static final long serialVersionUID = 1L;
	
	private MenuEncabezado pnlMenu;
	private JTabbedPane tbPane;
	
	private PnlPedidos pnlPedidos;
	private PnlPedidosConsulta pnlConsulta;
	
	public FrmPedidos() 
	{
		initialize();
	}
	
	private void initialize() 
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		getContentPane().setLayout(gridBagLayout);
		GridBagConstraints gbc_pnlMenu = new GridBagConstraints();
		gbc_pnlMenu.insets = new Insets(5,5,5,5);
		gbc_pnlMenu.fill = GridBagConstraints.HORIZONTAL;
		gbc_pnlMenu.gridx = 0;
		gbc_pnlMenu.gridy = 0;
		getContentPane().add(getPnlMenu(), gbc_pnlMenu);
		GridBagConstraints gbc_tbPane = new GridBagConstraints();
		gbc_tbPane.fill = GridBagConstraints.BOTH;
		gbc_tbPane.insets = new Insets(5,5,5,5);
		gbc_tbPane.gridx = 0;
		gbc_tbPane.gridy = 1;
		gbc_tbPane.weightx = 1;
		gbc_tbPane.weighty = 1;
		getContentPane().add(getTbPane(), gbc_tbPane);
	
		setTitle("ADMINISTRACION DE PEDIDOS");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setClosable(true);
		setMaximizable(true);
		setIconifiable(true);
		setSize(new Dimension(900,600));
		
		ImageIcon icono = new ImageIcon(getClass().getResource("../recursos/iCONO16.png"));
	    this.setFrameIcon(icono);
	}
	

	private MenuEncabezado getPnlMenu() 
	{
		if (pnlMenu == null) 
		{
			pnlMenu = new MenuEncabezado();
		}
		return pnlMenu;
	}
	
	private JTabbedPane getTbPane() 
	{
		if (tbPane == null) 
		{
			tbPane = new JTabbedPane(JTabbedPane.TOP);
			tbPane.add("Pedidos", getPnlPedidos());
			tbPane.add("Consulta pedidos", getPnlConsulta());
		}
		return tbPane;
	}
	
	public PnlPedidos getPnlPedidos() 
	{
		if(pnlPedidos == null)
		{
			pnlPedidos = new PnlPedidos();
		}
		
		return pnlPedidos;
	}
	public PnlPedidosConsulta getPnlConsulta() 
	{
		if(pnlConsulta == null)
		{
			pnlConsulta = new PnlPedidosConsulta();
		}
		
		return pnlConsulta;
	}
	
}
