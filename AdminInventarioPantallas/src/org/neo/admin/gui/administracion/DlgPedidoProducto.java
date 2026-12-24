package org.neo.admin.gui.administracion;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JTabbedPane;

import org.neo.admin.gui.administracion.paneles.PnlProductoNuevo;
import org.neo.admin.gui.administracion.paneles.PnlProductoRemanofacturado;
import org.neo.admin.gui.infraestructura.MenuEncabezado;

public class DlgPedidoProducto extends JDialog
{
	private static final long serialVersionUID = 1L;
	private MenuEncabezado pnlMenu;
	private JTabbedPane tbPane;
	
	private PnlProductoNuevo pnProductoNuevo;
	private PnlProductoRemanofacturado pnlProductoReman;
	
	public DlgPedidoProducto() 
	{
		initialize();
		
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setTitle("Seleccion de producto");
		setSize(900,600);
		setModal(true);
		
	}
	
	private void initialize() 
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		getContentPane().setLayout(gridBagLayout);
		
		GridBagConstraints gbc_pnlMenu = new GridBagConstraints();
		gbc_pnlMenu.insets = new Insets(5, 5, 5, 5);
		gbc_pnlMenu.fill = GridBagConstraints.HORIZONTAL;
		gbc_pnlMenu.gridx = 0;
		gbc_pnlMenu.gridy = 0;
		getContentPane().add(getPnlMenu(), gbc_pnlMenu);
		GridBagConstraints gbc_tbPane = new GridBagConstraints();
		gbc_tbPane.insets = new Insets(5, 5, 5, 5);
		gbc_tbPane.fill = GridBagConstraints.BOTH;
		gbc_tbPane.gridx = 0;
		gbc_tbPane.gridy = 1;
		gbc_tbPane.weightx = 1;
		gbc_tbPane.weighty = 1;
		
		getContentPane().add(getTbPane(), gbc_tbPane);
		
		ImageIcon icono = new ImageIcon(getClass().getResource("../recursos/iCONO16.png"));
	    Image imagen = icono.getImage();
	    this.setIconImage(imagen);
	}

	private MenuEncabezado getPnlMenu() 
	{
		if (pnlMenu == null)
		{
			pnlMenu = new MenuEncabezado();
		}
		return pnlMenu;
	}
	private JTabbedPane getTbPane() {
		if (tbPane == null) {
			tbPane = new JTabbedPane(JTabbedPane.TOP);
			tbPane.add("Nuevo", getPnProductoNuevo());
			tbPane.add("Remanofacturacion", getPnlProductoReman());
		}
		return tbPane;
	}

	public PnlProductoNuevo getPnProductoNuevo() 
	{
		if(pnProductoNuevo == null)
		{
			pnProductoNuevo = new PnlProductoNuevo();
		}
		
		return pnProductoNuevo;
	}

	public PnlProductoRemanofacturado getPnlProductoReman() 
	{
		if(pnlProductoReman == null)
		{
			pnlProductoReman = new PnlProductoRemanofacturado();
		}
		return pnlProductoReman;
	}
}
