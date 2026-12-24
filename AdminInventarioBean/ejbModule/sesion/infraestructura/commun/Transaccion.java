package sesion.infraestructura.commun;

import java.io.Serializable;
import java.sql.Connection;

/**
 * @author PACO
 *
 * Para cambiar la plantilla para este comentario de tipo generado vaya a
 * Ventana&gt;Preferencias&gt;Java&gt;Generación de código&gt;Código y comentarios
 */
public abstract class Transaccion extends ComunADO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private transient Connection conexion = null;

	public abstract Serializable ejecutaTransaccion()throws Exception;

	

}
