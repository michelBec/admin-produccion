package sesion.infraestructura.parametros;

import java.util.Properties;

import javax.naming.InitialContext;

public abstract class PropiedadesConexion implements PropertiesJNDI
{

    public PropiedadesConexion()
    {
    }

    public Properties getPropiedades()
    {
        Properties prop = new Properties();
        if(propiedades.getProperty("factory") != null)
            prop.setProperty(InitialContext.INITIAL_CONTEXT_FACTORY, propiedades.getProperty("factory"));

        if(propiedades.getProperty("provider") != null)
            prop.setProperty(InitialContext.PROVIDER_URL, propiedades.getProperty("provider"));

        if(prop.isEmpty())
            return null;
        else
            return prop;
    }
     
    public void setPropiedadesEnSistema()
    {
        if(propiedades != null && !propiedades.isEmpty())
            System.setProperties(propiedades);
    }

    public abstract String getProvider();

    public abstract String getFactory();

    public abstract String getCredencial();

    public abstract String getPrincipal();

    public abstract String getBean();

    public abstract String getURLPkgs();

    protected Properties propiedades;
}
