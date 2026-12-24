package org.admin.ctrl.catalogos;

import java.util.Collection;
import java.util.Iterator;
import java.util.Vector;

import org.admin.ctrl.comun.ControlComun;

import entidades.hibernate.catalogos.ado.MarcaADO;
import entidades.hibernate.catalogos.entidades.Marca;

public class CtrlMarca extends ControlComun
{

	@SuppressWarnings("unchecked")
	public Vector<Vector<Object>> buscaTodasMarcas() throws Exception 
	{
		MarcaADO miADO = new MarcaADO();
		miADO.setBusqueda( miADO.new BuscaTodasMarcas());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
			
		if(col == null || col.isEmpty())
			return new Vector<Vector<Object>>();
		
		Vector<Vector<Object>> list = new Vector<Vector<Object>>();
		
		Iterator<Marca> it = (Iterator<Marca>) col.iterator();
		while (it.hasNext())
		{
			Marca t = it.next();
			list.add(t.toVector());
		}
		
		return list;
	}
}
