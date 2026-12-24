package entidades.hibernate.catalogos.ado;

import java.util.Collection;

import org.hibernate.query.Query;

import entidades.hibernate.catalogos.entidades.Taller;
import sesion.infraestructura.commun.ADO;
import sesion.infraestructura.commun.WrapperIDDesc;

public class TallerADO extends ADO<Object>
{
	private static final long serialVersionUID = 1L;

	@Override
	public WrapperIDDesc buscaPorLlave() throws Exception 
	{
		return null;
	}

	@SuppressWarnings("rawtypes")
	public class BuscaTodosTalleres implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection<?> busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			String query = "from Taller t order by t.nombreTaller asc";
			
			Query<Taller> hql = getDb().createQuery(query);
			return hql.list();
		}
    }
	
	@SuppressWarnings("rawtypes")
	public class BuscaTodosTalleresActivos implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection<?> busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			String query = "from Taller t where t.status = 1 order by t.nombreTaller asc";
			
			Query<Taller> hql = getDb().createQuery(query);
			return hql.list();
		}
    }
}
