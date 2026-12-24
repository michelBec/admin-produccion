package org.admin.ctrl.catalogos;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import java.util.stream.Collectors;

import org.admin.ctrl.comun.ControlComun;

import entidades.hibernate.catalogos.ado.MarcaADO;
import entidades.hibernate.catalogos.ado.ModeloADO;
import entidades.hibernate.catalogos.entidades.Marca;
import entidades.hibernate.catalogos.entidades.Modelo;

public class CtrlModelo extends ControlComun
{

	@SuppressWarnings("unchecked")
	public Vector<Vector<Object>> buscaTodosModelos() throws Exception 
	{
		ModeloADO miADO = new ModeloADO();
		miADO.setBusqueda( miADO.new BuscaTodosModelos());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
			
		if(col == null || col.isEmpty())
			return new Vector<Vector<Object>>();
		
		Vector<Vector<Object>> list = new Vector<Vector<Object>>();
		
		Iterator<Modelo> it = (Iterator<Modelo>) col.iterator();
		while (it.hasNext())
		{
			Modelo t = it.next();
			list.add(t.toVector());
		}
		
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

}
