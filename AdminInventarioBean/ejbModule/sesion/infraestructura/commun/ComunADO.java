package sesion.infraestructura.commun;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Date;

import org.hibernate.Session;
import org.hibernate.Transaction;

import sesion.infraestructura.utilerias.ImprimeConsola;

public class ComunADO implements Serializable
{
	private static final long serialVersionUID = 1L;
	protected transient Session db=null;
	private transient Connection conexion;
	protected transient Transaction tx=null;

	public Session getDb() 
	{
		return db;
	}

	public void setDb(Session session) 
	{
		db = session;
	}

	public Date getFecha() 
	{
		Date fecha = new Date();
		try 
		{
			ResultSet rs = getConexion().createStatement().executeQuery("select now() AS SYSDATE");
			if(rs.next())
			{
				Timestamp unTiempo = rs.getTimestamp("SYSDATE");
				fecha = unTiempo;
			}
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
		} 
		
		return fecha;
	}

	public Connection getConexion() 
	{
		return conexion;
	}

	public void setConexion(Connection conexion) {
		this.conexion = conexion;
	}

}
