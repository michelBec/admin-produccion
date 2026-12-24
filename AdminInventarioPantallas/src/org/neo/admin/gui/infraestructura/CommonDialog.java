package org.neo.admin.gui.infraestructura;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JTable;

import entidades.hibernate.catalogos.entidades.Empleado;

public abstract class CommonDialog extends JDialog
{
	private static final long serialVersionUID = 1L;

	public MenuEncabezado menu;
	public Dialogos dialogo = new Dialogos();
	public UtileriasCommonFrame utilerias = new UtileriasCommonFrame();
	
	public JPanel pnlCommonContent = null;
	
	public abstract void inicioPrograma(String titulo, Empleado emp);
	
	public CommonDialog() 
	{
		initialize();
		
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setSize(new Dimension(900,600));
		
		ImageIcon icono = new ImageIcon(getClass().getResource("../recursos/iCONO16.png"));
	    Image imagen = icono.getImage();
	    this.setIconImage(imagen);
	    
	    centrarPantalla(this);
	    addListeners();
	    setModal(true);
	}
	
	private void initialize()
	{
		super.setContentPane(getPnlCommonContent());
	}

	private void addListeners() 
	{
		getMenu().getCmdNuevo().addActionListener(e -> eventoNuevo());
		getMenu().getCmdBuscar().addActionListener(e -> eventoBuscar());
		getMenu().getCmdGuardar().addActionListener(e -> eventoGuardar());
		getMenu().getCmdImprimir().addActionListener(e -> eventoImprimir());
		getMenu().getCmdEliminar().addActionListener(e -> eventoEliminar());
	}

	private void eventoNuevo() 
	{
		EjecutaProceso.ejecutaAccion(new EjecutaAccion() 
		{
			@Override
			public void metodoAEjecutar() 
			{
				nuevo();
			}
			
			@Override
			public void finalizar() 
			{
				nuevoPost();
			}
		}, this);
	
	}
	
	protected void eventoBuscar()
	{
		EjecutaProceso.ejecutaAccion(new EjecutaAccion() 
		{
			@Override
			public void metodoAEjecutar() 
			{
				buscar();
			}
			
			@Override
			public void finalizar() 
			{
				buscarPost();
			}
		}, this);
	}

	private void eventoGuardar() 
	{
		EjecutaProceso.ejecutaAccion(new EjecutaAccion() 
		{
			@Override
			public void metodoAEjecutar() 
			{
				guardar();
			}
			@Override
			public void finalizar() 
			{
				guardarPost();
			}
		}, this);
	}
	
	private void eventoEliminar() 
	{
		EjecutaProceso.ejecutaAccion(new EjecutaAccion() 
		{
			@Override
			public void metodoAEjecutar() 
			{
				eliminar();
			}
			
			@Override
			public void finalizar() 
			{
				eliminarPost();
			}
		}, this);
	
	}

	private void eventoImprimir() 
	{

		EjecutaProceso.ejecutaAccion(new EjecutaAccion() 
		{
			@Override
			public void metodoAEjecutar() 
			{
				imprimir();
			}
			
			@Override
			public void finalizar() 
			{
				imprimirPost();
			}
		}, this);
	}
	
	public void nuevo() {}
	public void nuevoPost() {}
	
	public void buscar() {}
	public void buscarPost() {}

	public void guardar() {}
	public void guardarPost() {}

	public void imprimir() {}
	public void imprimirPost() {}
	
	public void eliminar() {}
	public void eliminarPost() {}
	
	public JPanel getPnlCommonContent() 
	{
		if (this.pnlCommonContent == null) 
		{
			this.pnlCommonContent = new JPanel();
			this.pnlCommonContent.setLayout(new GridBagLayout());
	         
			GridBagConstraints consGridBagConstraints28 = new GridBagConstraints();
			consGridBagConstraints28.fill = GridBagConstraints.HORIZONTAL;
			consGridBagConstraints28.gridx = 0;
			consGridBagConstraints28.gridy = 0;
			consGridBagConstraints28.weightx = 1;
			this.pnlCommonContent.add(this.getMenu(), consGridBagConstraints28);
		}

		return this.pnlCommonContent;
	}

	public MenuEncabezado getMenu() 
	{
		if (menu == null) 
		{
			menu = new MenuEncabezado();
		}
		return menu;
	}
	
	public void centrarPantalla(JDialog unFrame) 
	{
		int offset = 11;
		Toolkit myToolkit = unFrame.getToolkit();
		Dimension myDim = myToolkit.getScreenSize();
		Dimension myDimPantalla = unFrame.getSize();
		unFrame.setLocation((myDim.width - myDimPantalla.width) / 2, (myDim.height - myDimPantalla.height) / 2 - offset);
	}
	
	public void borraTabla(JTable unaTabla) 
	{
		utilerias.borraTabla(unaTabla);
	}
}
