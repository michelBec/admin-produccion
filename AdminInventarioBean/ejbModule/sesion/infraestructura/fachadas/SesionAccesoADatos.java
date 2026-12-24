package sesion.infraestructura.fachadas;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import sesion.infraestructura.commun.ADO;
import sesion.infraestructura.commun.Transaccion;
import sesion.infraestructura.commun.WrapperIDDesc;
import sesion.infraestructura.ejb.AccesoBeanRemote;
import sesion.infraestructura.utilerias.ImprimeConsola;
import sesion.infraestructura.utilerias.Serializador;

public class SesionAccesoADatos 
{
	private AccesoBeanRemote sesionBean;

	public SesionAccesoADatos(AccesoBeanRemote unaSesion) 
	{
		super();
		this.sesionBean = unaSesion;
	}

	public Date getFecha() 
	{
		Date fecha = new Date();
		try 
		{
			fecha = this.sesionBean.getFecha();
		} 
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
		}
		return fecha;
	}

	public WrapperIDDesc buscaPorLlave(ADO unADO) throws Exception
	{
		byte[] obj;
		obj = Serializador.ObjToByteArr(unADO);
		return (WrapperIDDesc)Serializador.byteArrToObj(sesionBean.buscaPorLlave(obj));
	}

	public WrapperIDDesc alta(ADO unADO) throws Exception 
	{
		byte[] obj;
		obj = Serializador.ObjToByteArr(unADO);
		byte[] resultado = sesionBean.alta(obj);
		return (WrapperIDDesc)Serializador.byteArrToObj(resultado);
	}

	public WrapperIDDesc cambio(ADO unADO) throws Exception 
	{
		byte[] obj;
		obj = Serializador.ObjToByteArr(unADO);
		return (WrapperIDDesc)Serializador.byteArrToObj(sesionBean.cambio(obj));
	}

	public void baja(ADO unADO) throws Exception 
	{
		byte[] obj;
		obj = Serializador.ObjToByteArr(unADO);
		sesionBean.baja(obj);
	}

	@SuppressWarnings("unchecked")
	public <T> Collection<T> busquedaGenerica(ADO<T> unADO) throws Exception 
	{
		byte[] obj;
		obj = Serializador.ObjToByteArr(unADO);
		return (Collection<T>) Serializador.byteArrToObj(sesionBean.busquedaGenerica(obj));
	}

	public Serializable ejecutaTransaccion(Transaccion unaTransaccion)  throws  Exception 
	{
		byte[] obj;
		obj = Serializador.ObjToByteArr(unaTransaccion);
		return (Serializable)Serializador.byteArrToObj(sesionBean.ejecutaTransaccion(obj));
	}


	public List<Serializable> altaMultiple(ADO unADO) throws Exception 
	{
		byte[] obj;
		obj = Serializador.ObjToByteArr(unADO);
		byte[] resultadosBytes = sesionBean.altaMultiple(obj);
		return (List<Serializable>)Serializador.byteArrToObj(resultadosBytes);
	}

	public void bajaMultiple(ADO unADO) throws Exception 
	{
		byte[] obj;
		obj = Serializador.ObjToByteArr(unADO);
		sesionBean.bajaMultiple(obj);
	}
}
