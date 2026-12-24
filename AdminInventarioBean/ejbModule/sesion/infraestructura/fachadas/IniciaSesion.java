package sesion.infraestructura.fachadas;

import java.util.Properties;

import javax.naming.InitialContext;
import javax.rmi.PortableRemoteObject;

import sesion.infraestructura.ejb.AccesoBeanRemote;
import sesion.infraestructura.parametros.ConexionJNDI;
import sesion.infraestructura.parametros.PropiedadesConexion;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class IniciaSesion 
{
	PropiedadesConexion propiedades;
	Properties prop;
	private final String nombreBean = "SesionAccesoDatos#sesion.infraestructura.ejb.AccesoBeanRemote";

	public IniciaSesion()
	{
		ConexionJNDI con = new ConexionJNDI();
		propiedades = con;
	}

	public IniciaSesion(PropiedadesConexion props)
	{
		try {
			propiedades = props;
		} catch (RuntimeException e) {
			ImprimeConsola.imprimeMensaje("Las propiedades no pudieron iniciarse, usando propiedades por default");
		}
		if(propiedades==null)
			prop = System.getProperties();
	}


	public SesionAccesoADatos conecta() throws Exception
	{
		try {

			AccesoBeanRemote bean = null;

			InitialContext contexto= null;
			
			if(propiedades!=null)
				prop = propiedades.getPropiedades();
			prop.list(System.out);

			contexto = new InitialContext(prop);
			Object objetoProxy = contexto.lookup(nombreBean);
			bean = (AccesoBeanRemote) PortableRemoteObject.narrow(objetoProxy, AccesoBeanRemote.class);

			SesionAccesoADatos accesoDatos = new SesionAccesoADatos(bean);

			return accesoDatos;
		} 
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			throw e;
		}
	}

	public SesionAccesoADatos conectaLocal() throws Exception
	{
		try 
		{
			InitialContext contexto= null;

			contexto = new InitialContext();
			Object objetoProxy = contexto.lookup(nombreBean);
			AccesoBeanRemote bean = (AccesoBeanRemote) PortableRemoteObject.narrow(objetoProxy, AccesoBeanRemote.class);

			SesionAccesoADatos accesoDatos = new SesionAccesoADatos(bean);

			return accesoDatos;
		} 
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			throw e;
		}
	}
}
