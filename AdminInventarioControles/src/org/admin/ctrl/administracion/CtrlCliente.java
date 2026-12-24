package org.admin.ctrl.administracion;

import java.util.Collection;

import org.admin.ctrl.comun.ControlComun;

import entidades.hibernate.administracion.ado.ClienteADO;
import entidades.hibernate.administracion.entidades.Cliente;

public class CtrlCliente extends ControlComun
{
	private Cliente unCliente;

	public Cliente getUnCliente() 
	{
		return unCliente;
	}

	public void setUnCliente(Cliente unCliente) 
	{
		this.unCliente = unCliente;
	}

	public Cliente buscaClienteXclave(Cliente vo) throws Exception 
	{
		ClienteADO miADO = new ClienteADO();
		miADO.setObjeto(vo);
		miADO.setBusqueda(miADO.new BuscaClienteXCodigo());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
		
		if(!col.isEmpty())
			vo = (Cliente) col.iterator().next();
		
		return vo;
		
	}

	public Cliente buscaClienteXRFC(Cliente vo) throws Exception 
	{
		ClienteADO miADO = new ClienteADO();
		miADO.setObjeto(vo);
		miADO.setBusqueda(miADO.new BuscaClienteXRFC());
		Collection<?> col = getSesion().busquedaGenerica(miADO);
		
		if(!col.isEmpty())
			vo = (Cliente) col.iterator().next();
		
		return vo;
	}
	
}
