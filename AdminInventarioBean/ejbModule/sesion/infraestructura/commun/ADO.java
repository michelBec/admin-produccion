package sesion.infraestructura.commun;

import java.io.Serializable;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.hibernate.query.Query;

import sesion.infraestructura.utilerias.ImprimeConsola;

public abstract class  ADO<T>  extends ComunADO {

	private static final long serialVersionUID = 1L;
	protected Object objeto = null;
	protected Serializable llave = null;
	protected BusquedaGenerica busqueda = null;
	protected List<?> objetos = null;

	public abstract WrapperIDDesc buscaPorLlave() throws Exception;

	public Collection busquedaGenerica()throws Exception
	{
		if (busqueda==null) return null;
		try 
		{
			WrapperIDDesc miO = (WrapperIDDesc)objeto;
			return busqueda.busquedaGenerica(miO);
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			throw e;
		}
	}
	
	public interface BusquedaGenerica<T> extends Serializable
	{
		public Collection<T> busquedaGenerica(WrapperIDDesc unObjeto)throws Exception;
	}

	public WrapperIDDesc alta() throws Exception
	{
		try 
		{
			db.save(this.objeto);
			return (WrapperIDDesc)this.objeto;
		} 
		catch(Exception ex) 
		{
			ImprimeConsola.imprimeMensaje("En alta - al guardar "+getObjeto().getClass());
			ImprimeConsola.imprimeMensaje(ex);
			
			throw new Exception("En alta - al guardar "+getObjeto().getClass()+" : "+ex.getMessage());
		} 
	}
	
	public void baja()throws Exception
	{
		try
		{
			getDb().delete(getObjeto());
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje("En baja - al borrar "+getObjeto().getClass());
			ImprimeConsola.imprimeMensaje(e);
			throw e;
		}
	}
	
	public List<Serializable> altaMultiple() 
	{
		if(objetos == null)
			throw new NullPointerException("Objetos nulos en alta multiple.");
		
		List<Serializable> guardados = new ArrayList<Serializable>();
		
		for(Object obj : objetos)
		{
			Serializable guardado = db.save(obj);
			guardados.add(guardado);
		}
		return guardados;
	}
	
	public void bajaMultiple() 
	{
		if(objetos == null)
			throw new NullPointerException("Objetos nulos en baja multiple.");
		
		for(Object obj: objetos) 
		{
			db.delete(obj);
		}
	}
	
	public WrapperIDDesc cambio() throws Exception 
	{
		try 
		{
			db.update(this.objeto);
			return (WrapperIDDesc)this.objeto;
		}
		catch(Exception ex) 
		{
			ImprimeConsola.imprimeMensaje("En cambio - al actualziar "+getObjeto().getClass());
			ImprimeConsola.imprimeMensaje(ex);
			throw new Exception("En cambio : "+ex.getMessage());
		}  
	}

	public class BusquedaGenricaMultiple implements ADO.BusquedaGenerica
	{
		private static final long serialVersionUID = 1L;

		public Collection<?> busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			Query<?>      catalogoOql;
			List<?>  results;
			if (!(unObjeto instanceof BusquedaGenerica)) return null;
			try 
			{
				sesion.infraestructura.utilerias.BusquedaGenerica busqueda = (sesion.infraestructura.utilerias.BusquedaGenerica)unObjeto;

				catalogoOql = db.createQuery(busqueda.getQueryGenerico());
				catalogoOql.setMaxResults(50);
				
				List<Object> parametros = busqueda.getParametros();
				int j=0;
				
				for (Object object : parametros) 
				{
					catalogoOql.setParameter(j,object);
					j++;
				}

				results = catalogoOql.list();
				return results;
			}
			catch(Exception ex) 
			{
				ImprimeConsola.imprimeMensaje(ex);
				throw new Exception("En busqueda Generica Multiple : "+ex.getMessage());
			} 
		}
	}

	protected void closeResources(PreparedStatement ps, ResultSet rs)
	{
		try
		{
			if (ps != null)
			{
				ps.close();
			}
		}
		catch (Exception e)
		{
			ImprimeConsola.imprimeMensaje(e);
		}

		try
		{
			if (rs != null)
			{
				rs.close();
			}
		}
		catch (Exception e)
		{
			ImprimeConsola.imprimeMensaje(e);
		}        
	}

	public BusquedaGenerica getBusqueda() 
	{
		return busqueda;
	}

	public void setBusqueda(BusquedaGenerica busqueda) {
		this.busqueda = busqueda;
	}

	public Serializable getLlave() {
		return llave;
	}

	public void setLlave(Serializable llave) {
		this.llave = llave;
	}

	public Object getObjeto() 
	{
		return objeto;
	}

	public void setObjeto(Object objeto) 
	{
		this.objeto = objeto;
	}

	public void setObjetos(List<?> objetos) 
	{
		this.objetos = objetos;
	}
	
	
}