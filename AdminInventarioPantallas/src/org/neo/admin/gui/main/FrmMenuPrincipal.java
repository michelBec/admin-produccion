package org.neo.admin.gui.main;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import org.neo.admin.gui.administracion.FrmClientes;
import org.neo.admin.gui.administracion.FrmConsultaProducto;
import org.neo.admin.gui.administracion.FrmEmpleado;
import org.neo.admin.gui.administracion.FrmPedidos;
import org.neo.admin.gui.administracion.FrmProductoManual;
import org.neo.admin.gui.catalogos.FrmAlmacen;
import org.neo.admin.gui.catalogos.FrmAreas;
import org.neo.admin.gui.catalogos.FrmMarcas;
import org.neo.admin.gui.catalogos.FrmModelos;
import org.neo.admin.gui.catalogos.FrmTaller;
import org.neo.admin.gui.catalogos.FrmProducto;
import org.neo.admin.gui.produccion.FrmSemaforoProduccion;

public class FrmMenuPrincipal extends JFrame
{
	private static final long serialVersionUID = 1L;
	
	private EscritorioPersonalizado desktopPane = new EscritorioPersonalizado();
	
	private JMenuBar menuBar = new JMenuBar();
	
	private JMenu mnArchivo;
	private JMenu mnCatalogos;
	private JMenu mnAdmin;
	private JMenu mnProduccion;
	
	private JMenuItem itemSalir;
	private JMenuItem itemAreas;
	private JMenuItem itemTalleres;
	private JMenuItem itemEmpleados;
	private JMenuItem itemModelos;
	private JMenuItem itemMarcas;
	private JMenuItem itemProducto;
	private JMenuItem itemClientes;
	private JMenuItem itemAlmacen;
	private JMenuItem itemProductoManual;
	private JMenuItem itemConsulta;
	private JMenuItem itemPedidos;
	private JMenuItem itemSolicitidStock;
	private JMenuItem itemSemaforoProduccion;
	
	private ImageIcon icono = new ImageIcon(getClass().getResource("../recursos/icons8-caja-llena-30.png"));
	private ImageIcon icono2 = new ImageIcon(getClass().getResource("../recursos/icons8-recibo-30.png"));
	private ImageIcon icono3 = new ImageIcon(getClass().getResource("../recursos/icons8-pos-terminal-30.png"));
	private ImageIcon icono4 = new ImageIcon(getClass().getResource("../recursos/icons8-close-30.png"));
	
	public FrmMenuPrincipal() throws Exception
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		getContentPane().setLayout(gridBagLayout);
		
		menuBar.add(getMnArchivo());
		menuBar.add(getMnCatalogos());
		menuBar.add(getMnAdmin());
		menuBar.add(getMnProduccion());
		
		getMnArchivo().add(getItemSalir());
		
		getMnCatalogos().add(getItemAreas());
		getMnCatalogos().add(getItemTalleres());
		getMnCatalogos().add(getItemAlmacen());
		getMnCatalogos().add(getItemMarcas());
		getMnCatalogos().add(getItemModelos());
		getMnCatalogos().add(getItemProducto());
		
		getMnAdmin().add(getItemEmpleados());
		getMnAdmin().add(getItemClientes());
		getMnAdmin().add(getItemProductoManual());
		getMnAdmin().add(getItemConsulta());
		getMnAdmin().add(getItemPedidos());
		getMnAdmin().add(getItemSolicitidStock());
		
		getMnProduccion().add(getItemSemaforoProduccion());
		
		setJMenuBar(menuBar);
		
		GridBagConstraints gbc_desktopPane = new GridBagConstraints();
		gbc_desktopPane.fill = GridBagConstraints.BOTH;
		gbc_desktopPane.gridx = 0;
		gbc_desktopPane.gridy = 0;
		gbc_desktopPane.weightx = 1;
		gbc_desktopPane.weighty = 1;
		getContentPane().add(desktopPane, gbc_desktopPane);
		
		ImageIcon icono = new ImageIcon(getClass().getResource("../recursos/iCONO16.png"));
	    Image imagen = icono.getImage();
	    this.setIconImage(imagen);
		
		inicioprograma();
	}

	private void inicioprograma() 
	{
		setTitle("Menu Principal - MEC");
		setSize(new Dimension(800,600));
		centrarPantalla();
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		addListener();
	}

	private void centrarPantalla() 
	{
		Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();
		int x = (pantalla.width - this.getWidth()) / 2;
		int y = (pantalla.height - this.getHeight()) / 2;
		this.setLocation(x, y);
	}


	private void addListener() 
	{
		this.addWindowListener(new WindowAdapter() 
		{
			@Override
			public void windowClosing(WindowEvent e) 
			{
				dispose();
			}
		});
		
		itemSalir.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e) 
			{
				dispose();
			}
		});
		
		itemProducto.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				FrmProducto frm= new FrmProducto();
				
				desktopPane.add(frm);
				
				frm.setVisible(true);
				
				try {
					frm.setSelected(true);
				} catch (java.beans.PropertyVetoException e1) {
				    e1.printStackTrace();
				}
			}
		});
		
		
		itemProductoManual.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				FrmProductoManual frm= new FrmProductoManual();
				
				desktopPane.add(frm);
				
				frm.setVisible(true);
				
				try {
					frm.setSelected(true);
				} catch (java.beans.PropertyVetoException e1) {
				    e1.printStackTrace();
				}
			}
		});
		
		itemConsulta.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				FrmConsultaProducto frm = new FrmConsultaProducto();
				
				desktopPane.add(frm);
				
				frm.setVisible(true);
				
				try {
					frm.setSelected(true);
				} catch (java.beans.PropertyVetoException e1) {
				    e1.printStackTrace();
				}
			}
		});
		
		itemClientes.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				FrmClientes frm = new FrmClientes();
				
				desktopPane.add(frm);
				
				frm.setVisible(true);
				
				try {
					frm.setSelected(true);
				} catch (java.beans.PropertyVetoException e1) {
				    e1.printStackTrace();
				}
			}
		});
		
		itemSemaforoProduccion.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				try 
				{
					FrmSemaforoProduccion frm = new FrmSemaforoProduccion();
					desktopPane.add(frm);
					frm.setVisible(true);
					frm.setSelected(true);
				} 
				catch (java.beans.PropertyVetoException e1) 
				{
				    e1.printStackTrace();
				}
			}
		});
		
		itemPedidos.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				FrmPedidos frm = new FrmPedidos();
				desktopPane.add(frm);
				frm.setVisible(true);
				try 
				{
					frm.setSelected(true);
				}
				catch (java.beans.PropertyVetoException e1)
				{
				    e1.printStackTrace();
				}
			}
		});
		
		itemAreas.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				FrmAreas frm = new FrmAreas();
				desktopPane.add(frm);
				frm.setVisible(true);
				try 
				{
					frm.setSelected(true);
				}
				catch (java.beans.PropertyVetoException e1)
				{
				    e1.printStackTrace();
				}
			}
		});
		
		itemTalleres.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				FrmTaller frm = new FrmTaller();
				desktopPane.add(frm);
				frm.setVisible(true);
				try 
				{
					frm.setSelected(true);
				}
				catch (java.beans.PropertyVetoException e1)
				{
				    e1.printStackTrace();
				}
			}
		});
		
		
		itemEmpleados.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				FrmEmpleado frm = new FrmEmpleado();
				desktopPane.add(frm);
				frm.setVisible(true);
				try 
				{
					frm.setSelected(true);
				}
				catch (java.beans.PropertyVetoException e1)
				{
				    e1.printStackTrace();
				}
			}
		});
		
		itemMarcas.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e) 
			{
				FrmMarcas frm = new FrmMarcas();
				desktopPane.add(frm);
				frm.setVisible(true);
				try 
				{
					frm.setSelected(true);
				}
				catch (java.beans.PropertyVetoException e1)
				{
				    e1.printStackTrace();
				}
			}
		});
		
		itemModelos.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e) 
			{
				FrmModelos frm = new FrmModelos();
				desktopPane.add(frm);
				frm.setVisible(true);
				try 
				{
					frm.setSelected(true);
				}
				catch (java.beans.PropertyVetoException e1)
				{
				    e1.printStackTrace();
				}
			}
		});
		
		itemAlmacen.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e) 
			{
				FrmAlmacen frm = new FrmAlmacen();
				desktopPane.add(frm);
				frm.setVisible(true);
				try 
				{
					frm.setSelected(true);
				}
				catch (java.beans.PropertyVetoException e1)
				{
				    e1.printStackTrace();
				}
			}
		});
	}
	
	private JMenu getMnProduccion() 
	{
		if (mnProduccion == null) 
		{
			mnProduccion = new JMenu("Produccion");
		}
		return mnProduccion;
	}
	
	private JMenuItem getItemSemaforoProduccion() 
	{
		if (itemSemaforoProduccion == null) 
		{
			itemSemaforoProduccion = new JMenuItem("Semaforo de Produccion");
			itemSemaforoProduccion.setIcon(icono3);
		}
		return itemSemaforoProduccion;
	}

	public EscritorioPersonalizado getDesktopPane() 
	{
		if(desktopPane == null)
		{
			desktopPane = new EscritorioPersonalizado();
		}
		
		return desktopPane;
	}

	
	public JMenu getMnArchivo() 
	{
		if(mnArchivo == null)
		{
			mnArchivo = new JMenu("Archivo");
		}
		
		return mnArchivo;
	}

	public JMenu getMnCatalogos() 
	{
		if(mnCatalogos == null)
		{
			mnCatalogos = new JMenu("Catalgos");
		}
		return mnCatalogos;
	}

	public JMenu getMnAdmin()
	{
		if(mnAdmin == null)
		{
			mnAdmin = new JMenu("Administracion");
		}
		
		return mnAdmin;
	}

	public JMenuItem getItemModelos() 
	{
		if(itemModelos == null)
		{
			itemModelos = new JMenuItem("Modelos");
			itemModelos.setIcon(icono);
		}
		
		return itemModelos;
	}

	public JMenuItem getItemMarcas() 
	{
		if(itemMarcas == null)
		{
			itemMarcas = new JMenuItem("Marcas");
			itemMarcas.setIcon(icono);
		}
		
		return itemMarcas;
	}
	
	public JMenuItem getItemSalir() 
	{
		if(itemSalir == null)
		{
			itemSalir = new JMenuItem("Salir");
			itemSalir.setIcon(icono4);
		}
		return itemSalir;
	}

	public JMenuItem getItemProducto() 
	{
		if(itemProducto == null)
		{
			itemProducto = new JMenuItem("Productos");
			itemProducto.setIcon(icono);
		}
		
		return itemProducto;
	}

	public JMenuItem getItemProductoManual() 
	{
		if(itemProductoManual == null)
		{
			itemProductoManual = new JMenuItem("Producto - Garantias, Reparacion");
			itemProductoManual.setIcon(icono2);
		}
		
		return itemProductoManual;
	}

	public JMenuItem getItemConsulta() 
	{
		if(itemConsulta == null)
		{
			itemConsulta = new JMenuItem("Consultar Producto");
			itemConsulta.setIcon(icono2);
		}
		
		return itemConsulta;
	}

	public JMenuItem getItemClientes() 
	{
		if(itemClientes == null)
		{
			itemClientes = new JMenuItem("Clientes");
			itemClientes.setIcon(icono2);
		}
		return itemClientes;
	}

	public JMenuItem getItemAlmacen() 
	{
		if(itemAlmacen == null)
		{
			itemAlmacen = new JMenuItem("Almacenes Mec");
			itemAlmacen.setIcon(icono);
		}
		
		return itemAlmacen;
	}

	public JMenuItem getItemPedidos() 
	{
		if(itemPedidos == null)
		{
			itemPedidos = new JMenuItem("Pedidos");
			itemPedidos.setIcon(icono2);
		}
		return itemPedidos;
	}

	public JMenuItem getItemSolicitidStock() 
	{
		if(itemSolicitidStock == null)
		{
			itemSolicitidStock = new JMenuItem("Solicitud de produccion de Stock");
			itemSolicitidStock.setIcon(icono2);
		}
		
		return itemSolicitidStock;
	}
	
	private JMenuItem getItemAreas() {
		if (itemAreas == null) 
		{
			itemAreas = new JMenuItem("Areas Mec");
			itemAreas.setIcon(icono);
		}
		return itemAreas;
	}
	
	private JMenuItem getItemTalleres() 
	{
		if (itemTalleres == null) 
		{
			itemTalleres = new JMenuItem("Talleres Mec");
			itemTalleres.setIcon(icono);
		}
		return itemTalleres;
	}
	
	private JMenuItem getItemEmpleados() {
		if (itemEmpleados == null) 
		{
			itemEmpleados = new JMenuItem("Empleados");
			itemEmpleados.setIcon(icono2);
		}
		return itemEmpleados;
	}
}
