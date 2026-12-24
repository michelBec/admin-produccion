package entidades.hibernate.catalogos.ado;

import java.util.Collection;

import org.hibernate.query.Query;

import entidades.hibernate.catalogos.entidades.Marca;
import sesion.infraestructura.commun.ADO;
import sesion.infraestructura.commun.WrapperIDDesc;

public class MarcaADO extends ADO<Object>
{
	private static final long serialVersionUID = 1L;

	@Override
	public WrapperIDDesc buscaPorLlave() throws Exception 
	{
		return null;
	}

	@SuppressWarnings("rawtypes")
	public class BuscaTodasMarcas implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection<?> busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			String query = "from Marca t order by t.nombreMarca asc";
			
			Query<Marca> hql = getDb().createQuery(query);
			return hql.list();
		}
    }
	
	@SuppressWarnings("rawtypes")
	public class BuscaTodasMarcasActivos implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection<?> busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			String query = "from Marca t where t.status = 1 order by t.nombreMarca asc";
			
			Query<Marca> hql = getDb().createQuery(query);
			return hql.list();
		}
    }
}
