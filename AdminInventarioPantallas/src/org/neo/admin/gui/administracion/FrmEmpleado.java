package org.neo.admin.gui.administracion;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.util.List;

import javax.swing.JTabbedPane;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import org.admin.ctrl.catalogos.CtrlEmpleado;
import org.neo.admin.gui.administracion.paneles.PnlEmpleado;
import org.neo.admin.gui.administracion.paneles.PnlEmpleadoConsulta;
import org.neo.admin.gui.infraestructura.CommonIFrame;
import org.neo.admin.gui.infraestructura.EjecutaAccion;
import org.neo.admin.gui.infraestructura.EjecutaProceso;

import entidades.hibernate.catalogos.entidades.Almacen;
import entidades.hibernate.catalogos.entidades.Area;
import entidades.hibernate.catalogos.entidades.Empleado;
import entidades.hibernate.catalogos.entidades.Taller;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class FrmEmpleado extends CommonIFrame
{
	private static final long serialVersionUID = 1L;
	
	private JTabbedPane tpPaneles;
	private PnlEmpleado pnlEmpleado;
	private PnlEmpleadoConsulta pnlEmpleadoConsulta;
	
	private CtrlEmpleado ctrl = new CtrlEmpleado();
	
	public FrmEmpleado() 
	{
		initialize();
		inicioPrograma("EMPLEADOS", null);
	}
	
	@Override
	public void inicioPrograma(String titulo, Empleado emp) 
	{
		setTitle("EMPLEADOS");
		setSize(new Dimension(900,600));
		iniciaPaneles();
		addListeners();
	}
	
	private void addListeners() 
	{
		tpPaneles.addChangeListener(new ChangeListener() 
		{
			@Override
			public void stateChanged(ChangeEvent e) 
			{
				if(tpPaneles.getSelectedIndex() == 0)
					menu.inhabilitaBotones(true, true, true, true, true);
				else
					menu.inhabilitaBotones(true, true, false, true, false);
			}
		});
	}

	private void iniciaPaneles() 
	{
		try 
		{
			List<Almacen> lstAlmacenes = ctrl.buscaAlmacenes();
			List<Area> lstAreas = ctrl.buscaAreas();
			List<Taller> lstTalleres = ctrl.buscaTalleres();
			
			pnlEmpleado.llenaComboAlmacenes(lstAlmacenes);
			pnlEmpleado.llenaComboAreas(lstAreas);
			pnlEmpleado.llenaComboTaller(lstTalleres);
			
			pnlEmpleadoConsulta.llenaComboAreas(lstAreas);
			pnlEmpleadoConsulta.llenaComboTaller(lstTalleres);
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
		pnlEmpleado.eventoGuardar();
	}
	
	@Override
	public void nuevo() 
	{
		if(tpPaneles.getSelectedIndex() == 0)
			pnlEmpleado.eventoNuevo();
		else
			pnlEmpleadoConsulta.eventoNuevo();
	}
	
	@Override
	public void buscar() 
	{
		if(tpPaneles.getSelectedIndex() == 0)
			pnlEmpleado.eventoBuscarXClaveEmpleado();
		else
			pnlEmpleadoConsulta.eventoBuscar();
	}
	
	@Override
	public void imprimir() 
	{
		if(tpPaneles.getSelectedIndex() > 0)
			pnlEmpleadoConsulta.eventoImprimir();
	}
	
	private void initialize() 
	{
		GridBagConstraints gbc_tpPaneles = new GridBagConstraints();
		gbc_tpPaneles.fill = GridBagConstraints.BOTH;
		gbc_tpPaneles.insets = new Insets(5,5,5,5);
		gbc_tpPaneles.gridx = 0;
		gbc_tpPaneles.gridy = 1;
		gbc_tpPaneles.weightx = 1;
		gbc_tpPaneles.weighty = 1;
		getContentPane().add(getTpPaneles(), gbc_tpPaneles);
	}
	
	private JTabbedPane getTpPaneles() 
	{
		if (tpPaneles == null) 
		{
			tpPaneles = new JTabbedPane(JTabbedPane.TOP);
			tpPaneles.add("Empleado", getPnlEmpleado());
			tpPaneles.add("Consulta de empleados", getPnlEmpleadoConsulta());
		}
		return tpPaneles;
	}
	
	public PnlEmpleado getPnlEmpleado()
	{
		if(pnlEmpleado == null)
		{
			pnlEmpleado = new PnlEmpleado(this);
		}
		return pnlEmpleado;
	}

	public PnlEmpleadoConsulta getPnlEmpleadoConsulta() 
	{
		if(pnlEmpleadoConsulta == null)
		{
			pnlEmpleadoConsulta = new PnlEmpleadoConsulta(this);
		}
		
		return pnlEmpleadoConsulta;
	}

	public CtrlEmpleado getCtrl() 
	{
		return ctrl;
	}

	public void muestraEmpleadoSelec() 
	{
		tpPaneles.setSelectedIndex(0);
		pnlEmpleado.muestraDetalleEmpleado();
	}

	public void eventoTxtCveEmpleado() 
	{
		EjecutaProceso.ejecutaAccion(new EjecutaAccion() {
			
			@Override
			public void metodoAEjecutar() 
			{
				pnlEmpleado.eventoBuscarXClaveEmpleado();
			}
			
			@Override
			public void finalizar() {
			}
		}, this);
	}
	
}
