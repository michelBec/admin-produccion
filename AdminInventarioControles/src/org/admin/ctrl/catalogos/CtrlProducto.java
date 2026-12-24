package org.admin.ctrl.catalogos;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.admin.ctrl.comun.ControlComun;

import entidades.hibernate.ado.GenericADO;
import entidades.hibernate.catalogos.ado.MarcaADO;
import entidades.hibernate.catalogos.ado.ModeloADO;
import entidades.hibernate.catalogos.ado.ProductoADO;
import entidades.hibernate.catalogos.ado.TallerADO;
import entidades.hibernate.catalogos.entidades.CaracteristicaProducto;
import entidades.hibernate.catalogos.entidades.Marca;
import entidades.hibernate.catalogos.entidades.OrientacionProducto;
import entidades.hibernate.catalogos.entidades.Producto;
import entidades.hibernate.catalogos.entidades.Modelo;
import entidades.hibernate.catalogos.entidades.Taller;
import entidades.hibernate.catalogos.entidades.TipoProducto;

public class CtrlProducto extends ControlComun
{
	private Producto unProducto;
	
	@SuppressWarnings("unchecked")
	public List<Producto> buscaProductosFiltrados(Producto vo) throws Exception 
	{
		ProductoADO miADO = new ProductoADO();
		miADO.setObjeto(vo);
		miADO.setBusqueda(miADO.new BuscaProductoXPropiedad());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
		
		if(col == null || col.isEmpty())
			return new ArrayList<Producto>();
		
		List<Producto> list = (List<Producto>) col.stream().collect(Collectors.toList());
		return list;
	}
	
	public Producto buscaProductoXclave(Producto p) throws Exception 
	{
		ProductoADO miADO = new ProductoADO();
		miADO.setObjeto(p);
		miADO.setBusqueda( miADO.new BuscaXClaveProducto());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
		
		Producto vo = null;
		
		if(!col.isEmpty())
			vo = (Producto) col.iterator().next();
		
		return vo;
	}

	
	@SuppressWarnings("unchecked")
	public List<Modelo> buscaModelosXMarca(Marca m) throws Exception 
	{
		ModeloADO miADO = new ModeloADO();
		miADO.setObjeto(m);
		miADO.setBusqueda( miADO.new BuscaModelosActivosXMarca());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
			
		if(col == null || col.isEmpty())
			return new ArrayList<Modelo>();
		
		List<Modelo> list = (List<Modelo>) col.stream().collect(Collectors.toList());
		return list;
	}
	
	@SuppressWarnings("unchecked")
	public List<TipoProducto> buscaTipoProductos() throws Exception 
	{
		GenericADO miADO = new GenericADO();
		miADO.setBusqueda( miADO.new BuscaTodosTipoProductos());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
			
		if(col == null || col.isEmpty())
			return new ArrayList<TipoProducto>();
		
		List<TipoProducto> list = (List<TipoProducto>) col.stream().collect(Collectors.toList());
		return list;
	}
	
	@SuppressWarnings("unchecked")
	public List<OrientacionProducto> buscaHorientacionesProductos() throws Exception 
	{
		GenericADO miADO = new GenericADO();
		miADO.setBusqueda( miADO.new BuscaTodasHorientacionProducto());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
			
		if(col == null || col.isEmpty())
			return new ArrayList<OrientacionProducto>();
		
		List<OrientacionProducto> list = (List<OrientacionProducto>) col.stream().collect(Collectors.toList());
		return list;
	}
	
	@SuppressWarnings("unchecked")
	public List<CaracteristicaProducto> buscaCarateristicasProductos() throws Exception 
	{
		GenericADO miADO = new GenericADO();
		miADO.setBusqueda( miADO.new BuscaTodasCaractersticasProductos());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
			
		if(col == null || col.isEmpty())
			return new ArrayList<CaracteristicaProducto>();
		
		List<CaracteristicaProducto> list = (List<CaracteristicaProducto>) col.stream().collect(Collectors.toList());
		return list;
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
	public List<Marca> buscaMarcas() throws Exception
	{
		MarcaADO miADO = new MarcaADO();
		miADO.setBusqueda( miADO.new BuscaTodasMarcasActivos());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
			
		if(col == null || col.isEmpty())
			return new ArrayList<Marca>();
		
		List<Marca> list = (List<Marca>) col.stream().collect(Collectors.toList());
		return list;
	}

	public Producto getUnProducto() {
		return unProducto;
	}

	public void setUnProducto(Producto unProducto) {
		this.unProducto = unProducto;
	}

	
}

