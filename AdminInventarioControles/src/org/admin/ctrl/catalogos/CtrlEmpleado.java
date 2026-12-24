package org.admin.ctrl.catalogos;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.admin.ctrl.comun.ControlComun;

import entidades.hibernate.catalogos.ado.AlmacenADO;
import entidades.hibernate.catalogos.ado.AreaADO;
import entidades.hibernate.catalogos.ado.TallerADO;
import entidades.hibernate.catalogos.entidades.Almacen;
import entidades.hibernate.catalogos.entidades.Area;
import entidades.hibernate.catalogos.entidades.Empleado;
import entidades.hibernate.catalogos.entidades.Taller;

public class CtrlEmpleado extends ControlComun
{
	private Empleado unEmpleado;
	
	public CtrlEmpleado() 
	{
	}

	@SuppressWarnings("unchecked")
	public List<Area> buscaAreas() throws Exception 
	{
		AreaADO miADO = new AreaADO();
		miADO.setBusqueda(miADO.new BuscaTodasActivas());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
		
		if(col == null || col.isEmpty())
			return new ArrayList<Area>();
		
		List<Area> lst = (List<Area>) col.stream().collect(Collectors.toList());
		return lst;
	}

	@SuppressWarnings("unchecked")
	public List<Taller> buscaTalleres() throws Exception 
	{
		TallerADO miADO = new TallerADO();
		miADO.setBusqueda( miADO.new BuscaTodosTalleresActivos());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
			
		if(col == null || col.isEmpty())
			return new ArrayList<Taller>();
		
		List<Taller> list = (List<Taller>) col.stream().collect(Collectors.toList());
		return list;
	}
	
	@SuppressWarnings("unchecked")
	public List<Almacen> buscaAlmacenes() throws Exception 
	{
		AlmacenADO miADO = new AlmacenADO();
		miADO.setBusqueda( miADO.new BuscaTodosAlmacenesActivos());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
			
		if(col == null || col.isEmpty())
			return new ArrayList<Almacen>();
		
		List<Almacen> list = (List<Almacen>) col.stream().collect(Collectors.toList());
		return list;
	}

	public void setUnEmpleado(Empleado vo) 
	{
		this.unEmpleado = vo;
	}

	public Empleado getUnEmpleado() 
	{
		return unEmpleado;
	}

	public Empleado buscaEmpleadoXclave(Empleado vo) 
	{
		return unEmpleado;
	}


	public List<Empleado> buscaEmpleadosFiltrados(Empleado vo) {
		// TODO Auto-generated method stub
		return null;
	}

}
