package sesion.infraestructura.fachadas;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import sesion.infraestructura.commun.ADO;
import sesion.infraestructura.commun.Transaccion;
import sesion.infraestructura.commun.WrapperIDDesc;

public interface SesionAcceso 
{
	public WrapperIDDesc buscaPorLlave(ADO unO)throws Exception;

	public WrapperIDDesc alta(ADO unO)throws Exception;

	public WrapperIDDesc cambio(ADO unO)throws Exception;

	public Collection busquedaGenerica(ADO unO)throws Exception;

	public Serializable ejecutaTransaccion(Transaccion unO)throws Exception;
	
	public Date getFecha()throws Exception;
	
	public List<Serializable> altaMultiple(ADO ado) throws Exception;
	
	public void bajaMultiple(ADO ado) throws Exception;
}
