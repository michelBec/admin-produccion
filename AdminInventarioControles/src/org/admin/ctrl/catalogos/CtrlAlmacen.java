package org.admin.ctrl.catalogos;

import java.util.Collection;
import java.util.Iterator;
import java.util.Vector;

import org.admin.ctrl.comun.ControlComun;

import entidades.hibernate.catalogos.ado.AlmacenADO;
import entidades.hibernate.catalogos.entidades.Almacen;

public class CtrlAlmacen extends ControlComun
{

	@SuppressWarnings("unchecked")
	public Vector<Vector<Object>> buscaTodosAlmacenes() throws Exception 
	{
		AlmacenADO miADO = new AlmacenADO();
		miADO.setBusqueda( miADO.new BuscaTodosAlmacenes());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
			
		if(col == null || col.isEmpty())
			return new Vector<Vector<Object>>();
		
		Vector<Vector<Object>> list = new Vector<Vector<Object>>();
		
		Iterator<Almacen> it = (Iterator<Almacen>) col.iterator();
		while (it.hasNext())
		{
			Almacen t = it.next();
			list.add(t.toVector());
		}
		
		return list;
	}

}
