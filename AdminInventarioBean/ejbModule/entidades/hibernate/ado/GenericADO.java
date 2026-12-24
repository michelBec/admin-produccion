package entidades.hibernate.ado;

import java.util.Collection;

import org.hibernate.query.Query;

import entidades.hibernate.catalogos.entidades.CaracteristicaProducto;
import entidades.hibernate.catalogos.entidades.OrientacionProducto;
import entidades.hibernate.catalogos.entidades.TipoProducto;
import sesion.infraestructura.commun.ADO;
import sesion.infraestructura.commun.WrapperIDDesc;

@SuppressWarnings("rawtypes")
public class GenericADO extends ADO
{
	private static final long serialVersionUID = 1L;

	@Override
	public WrapperIDDesc buscaPorLlave() throws Exception 
	{
		return null;
	}
	
	public class BuscaTodasCaractersticasProductos implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection<?> busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			String query = "from CaracteristicaProducto t where t.status = 1 order by t.nombre asc";
			
			Query<CaracteristicaProducto> hql = getDb().createQuery(query);
			return hql.list();
		}
    }

	public class BuscaTodasHorientacionProducto implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection<?> busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			String query = "from OrientacionProducto t where t.status = 1 order by t.id asc";
			
			Query<OrientacionProducto> hql = getDb().createQuery(query);
			return hql.list();
		}
    }
	
	public class BuscaTodosTipoProductos implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection<?> busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			String query = "from TipoProducto t where t.status = 1 order by t.nombre asc";
			
			Query<TipoProducto> hql = getDb().createQuery(query);
			return hql.list();
		}
    }
}
