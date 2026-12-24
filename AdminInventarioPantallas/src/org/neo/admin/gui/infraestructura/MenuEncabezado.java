package org.neo.admin.gui.infraestructura;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JToolBar;
import javax.swing.JToolBar.Separator;

public class MenuEncabezado extends JPanel
{
	private static final long serialVersionUID = 1L;
	private JToolBar tbBotones;
	
	private JButton cmdNuevo;
	private Separator sepCmdNuevo1 = new Separator();
	
	private JButton cmdBuscar;
	private Separator sepcmdBuscar1 = new Separator();
	
	private JButton cmdGuardar;
	private Separator sepcmdGuardar1 = new Separator();
	
	private JButton cmdImprimir;
	private Separator sepcmdImprimir1 = new Separator();
	
	private JButton cmdEliminar;
	private Separator sepcmdEliminar1 = new Separator();
	
	private JProgressBar barraProgreso;
	
	public MenuEncabezado() 
	{
		setBorder(BorderFactory.createEtchedBorder());
		initialize();
	}
	
	public void inhabilitaBotones(boolean nuevo, boolean buscar, boolean guardar, boolean imprimir, boolean eliminar)
	{
		getCmdNuevo().setVisible(nuevo);
		sepCmdNuevo1.setVisible(nuevo);
		
		getCmdBuscar().setVisible(buscar);
		sepcmdBuscar1.setVisible(buscar);
		
		getCmdGuardar().setVisible(guardar);
		sepcmdGuardar1.setVisible(guardar);
		
		getCmdImprimir().setVisible(imprimir);
		sepcmdImprimir1.setVisible(imprimir);
		
		getCmdEliminar().setVisible(eliminar);
		sepcmdEliminar1.setVisible(eliminar);
		
	}
	
	private void initialize()
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		setLayout(gridBagLayout);
		GridBagConstraints gbc_tbBotones = new GridBagConstraints();
		gbc_tbBotones.insets = new Insets(3,3,3,3);
		gbc_tbBotones.gridx = 0;
		gbc_tbBotones.gridy = 0;
		add(getTbBotones(), gbc_tbBotones);
		
		GridBagConstraints gbc_barraProgreso = new GridBagConstraints();
		gbc_barraProgreso.insets = new Insets(3,3,3,3);
		gbc_barraProgreso.gridx = 0;
		gbc_barraProgreso.gridy = 1;
		add(getBarraProgreso(), gbc_barraProgreso);
		
		getBarraProgreso().setVisible(false);
	}

	private JToolBar getTbBotones() 
	{
		if (tbBotones == null) 
		{
			tbBotones = new JToolBar();
			tbBotones.addSeparator();
			
			tbBotones.add(getCmdNuevo());
			tbBotones.add(sepCmdNuevo1);
			
			tbBotones.add(getCmdBuscar());
			tbBotones.add(sepcmdBuscar1);

			tbBotones.add(getCmdGuardar());
			tbBotones.add(sepcmdGuardar1);
			
			tbBotones.add(getCmdImprimir());
			tbBotones.add(sepcmdImprimir1);
			
			tbBotones.add(getCmdEliminar());
			tbBotones.add(sepcmdEliminar1);
			
			tbBotones.setFloatable(false);
		}
		return tbBotones;
	}
	
	public JButton getCmdNuevo() 
	{
		if (cmdNuevo == null) {
			cmdNuevo = new JButton("Nuevo");
			ImageIcon icono = new ImageIcon(getClass().getResource("../recursos/nuevo.png"));
			cmdNuevo.setIcon(icono);
			cmdNuevo.setBorderPainted(true);
			
			cmdNuevo.setMinimumSize(new Dimension(100,40));
			cmdNuevo.setMaximumSize(new Dimension(100,40));
			cmdNuevo.setPreferredSize(new Dimension(100,40));
			
		}
		return cmdNuevo;
	}
	
	public JButton getCmdBuscar() 
	{
		if (cmdBuscar == null)
		{
			cmdBuscar = new JButton("Buscar");
			ImageIcon icono = new ImageIcon(getClass().getResource("../recursos/lupa.png"));
			cmdBuscar.setIcon(icono);
			
			cmdBuscar.setMinimumSize(new Dimension(100,40));
			cmdBuscar.setMaximumSize(new Dimension(100,40));
			cmdBuscar.setPreferredSize(new Dimension(100,40));
		}
		return cmdBuscar;
	}
	
	public JButton getCmdGuardar() 
	{
		if (cmdGuardar == null) {
			cmdGuardar = new JButton("Guardar");
			ImageIcon icono = new ImageIcon(getClass().getResource("../recursos/disquete.png"));
			cmdGuardar.setIcon(icono);
			cmdGuardar.setMinimumSize(new Dimension(100,40));
			cmdGuardar.setMaximumSize(new Dimension(100,40));
			cmdGuardar.setPreferredSize(new Dimension(100,40));
		}
		return cmdGuardar;
	}
	
	public JButton getCmdEliminar() 
	{
		if (cmdEliminar == null) {
			cmdEliminar = new JButton("Eliminar");
			ImageIcon icono = new ImageIcon(getClass().getResource("../recursos/basura.png"));
			cmdEliminar.setIcon(icono);
			cmdEliminar.setMinimumSize(new Dimension(100,40));
			cmdEliminar.setMaximumSize(new Dimension(100,40));
			cmdEliminar.setPreferredSize(new Dimension(100,40));
		}
		return cmdEliminar;
	}
	public JButton getCmdImprimir() 
	{
		if (cmdImprimir == null) {
			cmdImprimir = new JButton("Exportar");
			ImageIcon icono = new ImageIcon(getClass().getResource("../recursos/excel.png"));
			cmdImprimir.setIcon(icono);
			cmdImprimir.setMinimumSize(new Dimension(100,40));
			cmdImprimir.setMaximumSize(new Dimension(100,40));
			cmdImprimir.setPreferredSize(new Dimension(100,40));
		}
		return cmdImprimir;
	}
	
	public JProgressBar getBarraProgreso() 
   	{
    	if(barraProgreso == null)
    	{
    		barraProgreso = new JProgressBar();
    		barraProgreso.setMinimumSize(new Dimension(500,10));
    		barraProgreso.setMaximumSize(new Dimension(500,10));
    		barraProgreso.setPreferredSize(new Dimension(500,10));
    		barraProgreso.setIndeterminate(true); // Animación infinita
//    		barraProgreso.setStringPainted(true);
//    		barraProgreso.setString("Cargando informacion...");
    		barraProgreso.setForeground(Color.YELLOW);
    	}
	   
    	return barraProgreso;
   }
	
	
	
}
