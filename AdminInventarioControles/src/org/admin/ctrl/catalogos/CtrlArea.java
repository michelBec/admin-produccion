package org.admin.ctrl.catalogos;

import java.util.Collection;
import java.util.Iterator;
import java.util.Vector;

import org.admin.ctrl.comun.ControlComun;

import entidades.hibernate.catalogos.ado.AreaADO;
import entidades.hibernate.catalogos.entidades.Area;

public class CtrlArea extends ControlComun
{
	@SuppressWarnings("unchecked")
	public Vector<Vector<Object>> buscaTodasAreas() throws Exception 
	{
		AreaADO miADO = new AreaADO();
		miADO.setBusqueda( miADO.new BuscaTodasAreas());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
			
		if(col == null || col.isEmpty())
			return new Vector<Vector<Object>>();
		
		Vector<Vector<Object>> list = new Vector<Vector<Object>>();
		
		Iterator<Area> it = (Iterator<Area>) col.iterator();
		while (it.hasNext())
		{
			Area t = it.next();
			list.add(t.toVector());
		}
		
		return list;
	}
}
