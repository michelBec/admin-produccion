package sesion.infraestructura.ejb;

import java.util.Date;

import javax.ejb.Remote;

@Remote
public interface AccesoBeanRemote {
	
	public byte[] buscaPorLlave(byte[] unO)throws Exception;
	
	public byte[] alta(byte[] unO)throws Exception;
	
	public byte[] cambio(byte[] unO)throws Exception;
	
	public void baja(byte[] unO)throws Exception;
	
	public byte[] busquedaGenerica(byte[] unO)throws Exception;
	
	public byte[] ejecutaTransaccion(byte[] unO)throws Exception;
	
	public Date getFecha()throws Exception;
	
	public byte[] altaMultiple(byte[] unO)throws Exception;
	
	public void bajaMultiple(byte[] unO)throws Exception;
}
