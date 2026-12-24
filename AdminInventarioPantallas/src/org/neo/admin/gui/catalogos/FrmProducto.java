package org.neo.admin.gui.catalogos;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

import javax.swing.JTabbedPane;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import org.admin.ctrl.catalogos.CtrlProducto;
import org.neo.admin.gui.catalogos.paneles.PnlProducto;
import org.neo.admin.gui.catalogos.paneles.PnlProductoConsulta;
import org.neo.admin.gui.infraestructura.CommonIFrame;

import entidades.hibernate.catalogos.entidades.CaracteristicaProducto;
import entidades.hibernate.catalogos.entidades.Empleado;
import entidades.hibernate.catalogos.entidades.Marca;
import entidades.hibernate.catalogos.entidades.OrientacionProducto;
import entidades.hibernate.catalogos.entidades.Taller;
import entidades.hibernate.catalogos.entidades.TipoProducto;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class FrmProducto extends CommonIFrame
{
	private static final long serialVersionUID = 1L;
	
	private JTabbedPane tpProd;
	private PnlProducto pnlProducto;
	private PnlProductoConsulta pnlProductoConsulta;
	
	private CtrlProducto ctrl = new CtrlProducto();
	
	public FrmProducto() 
	{
		initialize();
		inicioPrograma("PRODUCTOS", null);
	}
	
	@Override
	public void inicioPrograma(String titulo, Empleado emp) 
	{
		setTitle(titulo);
		setSize(new Dimension(900,600));
		iniciaPaneles();
		addListeners();
	}
	
	private void addListeners() 
	{
		tpProd.addChangeListener(new ChangeListener() 
		{
			@Override
			public void stateChanged(ChangeEvent e) 
			{
				if(tpProd.getSelectedIndex() == 0)
				{
					menu.getCmdGuardar().setVisible(true);
					menu.getCmdEliminar().setVisible(true);
				}
				else
				{
					menu.getCmdGuardar().setVisible(false);
					menu.getCmdEliminar().setVisible(false);
				}
			}
		});
	}

	private void iniciaPaneles() 
	{
		try 
		{
			List<TipoProducto> lstTiposProductos = ctrl.buscaTipoProductos();
			List<OrientacionProducto> lstHorientaciones = ctrl.buscaHorientacionesProductos();
			List<Marca> lstMarcas = ctrl.buscaMarcas();
			List<CaracteristicaProducto> lstCaracteristicas = ctrl.buscaCarateristicasProductos();
			List<Taller> lstTalleres = ctrl.buscaTalleres();
			
			pnlProducto.llenaTiposProducto(lstTiposProductos);
			pnlProducto.llenaComboHorientacion(lstHorientaciones);
			pnlProducto.llenaComboMarca(lstMarcas);
			pnlProducto.llenaCaracteristicaProducto(lstCaracteristicas);
			pnlProducto.llenaComboTaller(lstTalleres);
			
			pnlProductoConsulta.llenaTiposProducto(lstTiposProductos);
			pnlProductoConsulta.llenaComboOrientacion(lstHorientaciones);
			pnlProductoConsulta.llenaComboMarca(lstMarcas);
			
			menu.getCmdEliminar().setVisible(true);
		} 
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			dialogo.dialogoMensajeError("Oxurrio un error al iniciar la pantalla");
		}
	}
	
	@Override
	public void guardar() 
	{
		pnlProducto.eventoGuardar();
	}
	
	@Override
	public void nuevo() 
	{
		if(tpProd.getSelectedIndex() == 0)
			pnlProducto.eventoNuevo();
		else
			pnlProductoConsulta.eventoNuevo();
	}
	
	@Override
	public void buscar() 
	{
		if(tpProd.getSelectedIndex() == 0)
			pnlProducto.eventoBuscar();
		else
			pnlProductoConsulta.eventoBuscar();
	}
	
	@Override
	public void eliminar() 
	{
		if(tpProd.getSelectedIndex() == 0)
			pnlProducto.eventoQuitar();
	}
	
	@Override
	public void imprimir() 
	{
		if(tpProd.getSelectedIndex() == 0)
			pnlProducto.eventoImprimir();
		else
			pnlProductoConsulta.eventoImprimir();
	}
	
	public void muestraProductoSelec() 
	{
		tpProd.setSelectedIndex(0);
		pnlProducto.muestraDetalleProducto();
	}

	private void initialize() 
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		getContentPane().setLayout(gridBagLayout);
		
		GridBagConstraints gbc_tpTiposProd = new GridBagConstraints();
		gbc_tpTiposProd.insets = new Insets(5,5,5,5);
		gbc_tpTiposProd.fill = GridBagConstraints.BOTH;
		gbc_tpTiposProd.gridx = 0;
		gbc_tpTiposProd.gridy = 1;
		gbc_tpTiposProd.weightx = 1;
		gbc_tpTiposProd.weighty = 1;
		getContentPane().add(getTpProd(), gbc_tpTiposProd);
	}
	
	private JTabbedPane getTpProd() 
	{
		if (tpProd == null) 
		{
			tpProd = new JTabbedPane(JTabbedPane.TOP);
			tpProd.add("Producto", getPnlProducto());
			tpProd.add("Consulta de Productos", getPnlProductoConsulta());
		}
		return tpProd;
	}
	
	public PnlProducto getPnlProducto() 
	{
		if(pnlProducto == null)
		{
			pnlProducto = new PnlProducto(this);
		}
		return pnlProducto;
	}
	
	public PnlProductoConsulta getPnlProductoConsulta() 
	{
		if(pnlProductoConsulta == null)
		{
			pnlProductoConsulta = new PnlProductoConsulta(this);
		}
		return pnlProductoConsulta;
	}

	public CtrlProducto getCtrl() 
	{
		return ctrl;
	}
}
