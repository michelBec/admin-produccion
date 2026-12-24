package sesion.infraestructura.commun;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import sesion.infraestructura.fachadas.SesionException;
import sesion.infraestructura.utilerias.ImprimeConsola;


public abstract class TransaccionAvanzada extends Transaccion {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected String mensaje = null;
	protected Exception exception = null;
	protected boolean completedOk = true;
	
	protected Serializable resultado = null;
	
    protected TransaccionAvanzada inicializarError(){
        if (mensaje == null) {
            mensaje = "Existió un error al ejecutar la transaccion: " + getClass();
        }
        completedOk = false;
        rollback();
        return this;
    }
    
	protected TransaccionAvanzada inicializarError(String m){
		mensaje = m;
		completedOk = false;
        rollback();
		return this;
	}
	
	protected TransaccionAvanzada inicializarError(String m, Exception e){
		mensaje = m;
		completedOk = false;
		exception = e;
        rollback();
		return this;
	}
	
    protected void rollback(){
        try {
        	
        	if(!db.getTransaction().isActive()) 
        	{
        		db.beginTransaction().rollback();
        		db.beginTransaction();
        	}
            
        } catch (Exception e) {
            ImprimeConsola.imprimeMensaje(e);
        }
    }

    protected void commit(){
        try {
            db.getTransaction().commit();
            db.beginTransaction();
        } catch (Exception e) {
            ImprimeConsola.imprimeMensaje(e);
        }
    }

    protected void closeResources(PreparedStatement ps, ResultSet rs){
        try {
            if (ps != null){
                ps.close();
            }
        } catch (SQLException e) {
            ImprimeConsola.imprimeMensaje(e);
        }
        
        try {
            if (rs != null){
                rs.close();
            }
        } catch (SQLException e) {
            ImprimeConsola.imprimeMensaje(e);
        }
    }
    
    protected Integer getInteger(Object obj) {
        if (obj == null) {
            return null;
        }

        return new Integer(((BigDecimal) obj).intValue());
    }

    protected Float getFloat(Object obj) {
        if (obj == null) {
            return null;
        }

        return new Float(((BigDecimal) obj).floatValue());
    }

    protected Double getDouble(Object obj) {
        if (obj == null) {
            return null;
        }

        return new Double(((BigDecimal) obj).doubleValue());
    }

    protected Long getLong(Object obj) {
        if (obj == null) {
            return null;
        }

        return new Long(((BigDecimal) obj).longValue());
    }

	protected SesionException inicializarExcepcion(String m){
		mensaje = m;
		return new SesionException(SesionException.CAPA_TX,m,SesionException.ABORTAR);
	}

	protected SesionException inicializarExcepcion(String m, Exception e){
		mensaje = m;
		exception = e;
		return new SesionException(SesionException.CAPA_TX,m,SesionException.ABORTAR,e);
	}

	public String getMensaje() {
		return mensaje;
	}

	public boolean isCompletedOk() {
		return completedOk;
	}

	public Serializable getResultado() {
		return resultado;
	}

	public Exception getException() {
		return exception;
	}
}