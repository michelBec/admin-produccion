package sesion.infraestructura.parametros;

import java.io.InputStream;
import java.util.Properties;

public class ConexionJNDI extends PropiedadesConexion
{
	protected String factory;
	protected String principal;
	protected String credencial;
	protected String provider;
	protected String bean;
	protected String pkgs;
		
    public ConexionJNDI(String unArchivoPropiedades)
    {
        factory = "com.evermind.server.rmi.RMIInitialContextFactory";
        principal = "jazn.com/erpco";
        credencial = "erpco123";
        provider = "ormi://localhost:3130/operaciones";
        bean = "fachada/SesionAccesoADatos";
        pkgs = "org.jboss.naming:org.jnp.interfaces";
        try
        {
            InputStream fis = ConexionJNDI.class.getResourceAsStream(unArchivoPropiedades);
            propiedades.load(fis);
            fis.close();
        }
        catch(Exception e)
        {
            System.out.println("Error al leer el archivo de propiedades: " + e);
        }
    }

    public ConexionJNDI()
    {
		propiedades = new Properties();
		
		try
		{
			InputStream is = ConexionJNDI.class.getResourceAsStream("app.properties");
			if (is == null) 
			{
				System.out.println("No se pudo encontrar el archivo");
				return;
			}
			propiedades.load(is);
			is.close();
		}
		catch(Exception e)
		{
			System.out.println("Error al leer el archivo de propiedades: " + e);
		}
    }

    public String getProvider()
    {
		String hm =System.getProperty("java.naming.provider.url");
		if(hm!=null)
			return hm;
		else
			return propiedades.getProperty("Provider", provider);


    }

    public String getFactory()
    {
		String nf = System.getProperties().getProperty("java.naming.factory.initial");
		if(nf!=null)
			return nf;
		else
        	return propiedades.getProperty("Factory", factory);
    }

    public String getCredencial()
    {
		String hm =System.getProperty("orion.seguridad.clave");  
		if(hm!=null)
			return hm;
		else
        	return propiedades.getProperty("Credencial", credencial);
    }

    public String getPrincipal()
    {
		String hm =System.getProperty("orion.seguridad.usuario");  
		if(hm!=null)
			return hm;
		else
        	return propiedades.getProperty("Principal", principal);
    }

    public String getBean()
    {
        return propiedades.getProperty("Bean", bean);
    }

    public String getURLPkgs()
    {
        return propiedades.getProperty("UrlPkgs", pkgs);
    }

    
}
