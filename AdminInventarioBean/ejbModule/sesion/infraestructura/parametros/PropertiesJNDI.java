package sesion.infraestructura.parametros;

import java.util.Properties;

public interface PropertiesJNDI
{

    public abstract String getProvider();

    public abstract String getFactory();

    public abstract String getCredencial();

    public abstract String getPrincipal();

    public abstract Properties getPropiedades();

    public abstract String getBean();

    public abstract String getURLPkgs();
}
