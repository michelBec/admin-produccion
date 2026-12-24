package org.admin.ctrl.catalogos;

import java.util.Collection;
import java.util.Iterator;
import java.util.Vector;

import org.admin.ctrl.comun.ControlComun;

import entidades.hibernate.catalogos.ado.TallerADO;
import entidades.hibernate.catalogos.entidades.Taller;

public class CtrlTaller extends ControlComun
{

	@SuppressWarnings("unchecked")
	public Vector<Vector<Object>> buscaTodosTalleres() throws Exception 
	{
		TallerADO miADO = new TallerADO();
		miADO.setBusqueda( miADO.new BuscaTodosTalleres());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
			
		if(col == null || col.isEmpty())
			return new Vector<Vector<Object>>();
		
		Vector<Vector<Object>> list = new Vector<Vector<Object>>();
		
		Iterator<Taller> it = (Iterator<Taller>) col.iterator();
		while (it.hasNext())
		{
			Taller t = it.next();
			list.add(t.toVector());
		}
		
		return list;
	}

}
