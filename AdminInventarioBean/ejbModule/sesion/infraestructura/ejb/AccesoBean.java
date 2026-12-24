package sesion.infraestructura.ejb;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;

import sesion.infraestructura.commun.ADO;
import sesion.infraestructura.commun.Transaccion;
import sesion.infraestructura.commun.WrapperIDDesc;
import sesion.infraestructura.fachadas.SesionException;
import sesion.infraestructura.utilerias.ImprimeConsola;
import sesion.infraestructura.utilerias.Serializador;

@Stateless(mappedName="SesionAccesoDatos")
@TransactionManagement(TransactionManagementType.BEAN)
public class AccesoBean  implements AccesoBeanRemote
{
	private AccionesBean ejecucion = new AccionesBean();

	public byte[] buscaPorLlave(byte[] unO)throws Exception, SesionException
	{
		ADO unADO = (ADO) Serializador.byteArrToObj(unO);
		ImprimeConsola.imprimeMensaje("En buscar por llave",unADO);

		WrapperIDDesc resultado = ejecucion.buscaPorLlave(unADO);
		byte[] serializado = Serializador.ObjToByteArr(resultado);
		return serializado;
	}
	public byte[] alta(byte[] unO)throws Exception, SesionException
	{
		ADO unADO = (ADO)Serializador.byteArrToObj(unO);
		ImprimeConsola.imprimeMensaje("En Alta ",unADO);
		WrapperIDDesc resultado = ejecucion.alta(unADO);
		byte[] serializado = Serializador.ObjToByteArr(resultado); 
		return serializado;
	}
	public byte[] cambio(byte[] unO)throws Exception, SesionException
	{
		System.out.println("En cambio");
		ADO unADO = (ADO)Serializador.byteArrToObj(unO);
		ImprimeConsola.imprimeMensaje("En cambio ",unADO);
		WrapperIDDesc resultado = ejecucion.cambio(unADO);
		byte[] serializado = Serializador.ObjToByteArr(resultado);
		return serializado;
	}
	public byte[] busquedaGenerica(byte[] unO)throws Exception, SesionException
	{
		ADO unADO = (ADO)Serializador.byteArrToObj(unO);
		ImprimeConsola.imprimeMensaje("En busqueda generica " , unADO);
		Collection<?> resultado = ejecucion.busquedaGenerica(unADO);
		byte[] serializado = Serializador.ObjToByteArr(resultado);
		return serializado;
	}
	public byte[] ejecutaTransaccion(byte[] unO)throws Exception, SesionException
	{
		Transaccion unaTx = (Transaccion)Serializador.byteArrToObj(unO);
		ImprimeConsola.imprimeMensaje("En ejecucion ",unaTx);
		Serializable unaTxEjecutada = ejecucion.ejecutaTransaccion(unaTx);
		byte[] serializador = Serializador.ObjToByteArr(unaTxEjecutada);
		return serializador;
	}

	public void baja(byte[] unO)throws Exception
	{
		ADO unADO = (ADO)Serializador.byteArrToObj(unO);
		ImprimeConsola.imprimeMensaje("En Baja ",unADO);
		ejecucion.baja(unADO);
	}

	@Override
	public Date getFecha() throws Exception 
	{
//		System.out.println("En fecha");
		return ejecucion.getFecha();
	}
	@Override
	public byte[] altaMultiple(byte[] unO) throws Exception {
		ADO unADO = (ADO)Serializador.byteArrToObj(unO);
		ImprimeConsola.imprimeMensaje("En Alta Multiple ",unADO);
		List<Serializable> resultado = ejecucion.altaMultiple(unADO);
		byte[] serializado = Serializador.ObjToByteArr(resultado);
		ImprimeConsola.imprimeMensaje("Fin Alta Multiple ",unADO);
		return serializado; 
	}
	@Override
	public void bajaMultiple(byte[] unO) throws Exception {
		ADO unADO = (ADO)Serializador.byteArrToObj(unO);
		ImprimeConsola.imprimeMensaje("En Baja Multiple ",unADO);
		ejecucion.bajaMultiple(unADO);
		ImprimeConsola.imprimeMensaje("Fin Baja Multiple ",unADO);
	}

}