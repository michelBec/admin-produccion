package sesion.infraestructura.utilerias;

import java.util.Vector;

public interface BusquedaGenerica 
{
  public void setQueryGenerico(String query);
  public String getQueryGenerico();
  public Vector<Object> getParametros();
  public void setParametros(Vector<Object> parametros);
}

