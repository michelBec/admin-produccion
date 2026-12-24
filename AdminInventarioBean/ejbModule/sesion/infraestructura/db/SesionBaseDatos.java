package sesion.infraestructura.db;

import java.net.URL;
import java.sql.Connection;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import sesion.infraestructura.fachadas.SesionException;

public class SesionBaseDatos 
{
	private static transient SessionFactory sesionFactory;
	private transient Session db;

	public Connection getConexion() 
	{
		return null;
	}

	public static SessionFactory getSesionFactory() 
	{
		if(sesionFactory == null)
				iniciaSesion();
		return sesionFactory;
	}


	private synchronized static void iniciaSesion() 
	{
		//Doble validacion del patron singleton, el metodo getSesionFactory es multi hilo y puede aceptar un hilo adicional mientras inicia sesion y volver a cargar sesion.
		if(sesionFactory != null)
			return;
		
		String ruta = "sesion/infraestructura/parametros/hibernate.cfg.xml";
		URL unaURL = SesionBaseDatos.class.getClassLoader().getResource(ruta);
		sesionFactory = new Configuration().configure(unaURL).buildSessionFactory();
	}

	public void cierraConexion(Session unaDB,Connection conexion) throws Exception
	{
		try
		{
			if(conexion != null)
				conexion.close();
			if (unaDB != null)
				unaDB.close();
		}
		catch (Exception ex)
		{
			throw new SesionException(
					SesionException.CAPA_BEAN,
					"error al cerrar Base de Datos  " + ex.getMessage(),
					SesionException.INFORMAR);
		}
	}



	public Session getDb() {
		return db;
	}

	public void setDb(Session db) {
		this.db = db;
	}
}
