package entidades.hibernate.catalogos.ado;

import java.util.Collection;

import org.hibernate.query.Query;

import entidades.hibernate.catalogos.entidades.Almacen;
import sesion.infraestructura.commun.ADO;
import sesion.infraestructura.commun.WrapperIDDesc;

public class AlmacenADO extends ADO<Object>
{
	private static final long serialVersionUID = 1L;

	@Override
	public WrapperIDDesc buscaPorLlave() throws Exception 
	{
		return null;
	}

	@SuppressWarnings("rawtypes")
	public class BuscaTodosAlmacenes implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection<?> busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			String query = "from Almacen t order by t.nombreAlmacen asc";
			
			Query<Almacen> hql = getDb().createQuery(query);
			return hql.list();
		}
		
    }
	
	@SuppressWarnings("rawtypes")
	public class BuscaTodosAlmacenesActivos implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection<?> busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			String query = "from Almacen t where t.status = 1 order by t.nombreAlmacen asc";
			
			Query<Almacen> hql = getDb().createQuery(query);
			return hql.list();
		}
		
    }
}
