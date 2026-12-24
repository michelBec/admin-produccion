package sesion.infraestructura.utilerias;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.ConfigurationFactory;

import sesion.infraestructura.commun.ADO;
import sesion.infraestructura.commun.ADO.BusquedaGenerica;
import sesion.infraestructura.commun.Transaccion;

public class ImprimeConsola 
{
	static Logger logger = null;

	protected static Logger getLogger()
	{
		if(logger == null)
		{
			String logPath = "log4j2.xml";
			System.setProperty(ConfigurationFactory.CONFIGURATION_FILE_PROPERTY, logPath);
			logger =  LogManager.getLogger("erpco");

		}
		return logger;
	}

	public static void imprimeMensaje(String string) 
	{
		getLogger().debug(string);
	}
	
	public static void imprimeMensaje(String string, String mensaje) 
	{
		getLogger().debug(string + "-:-" + mensaje);
	}
	
	public static void imprimeMensaje(Exception e) 
	{
		getLogger().error(e);
		e.printStackTrace();
	}

	public static void imprimeMensaje(String string, ADO unO) 
	{
		getLogger().info("En "+unO.getClass().getName()+" : "+string);
	}

	public static void imprimeMensaje(String string, BusquedaGenerica busqueda) 
	{
		getLogger().info("En "+busqueda.getClass().getName()+" : "+string);
	}

	public static void imprimeMensaje(String string, Transaccion unO) 
	{
		getLogger().info("En "+unO.getClass().getName()+" : "+string);
	}

}
