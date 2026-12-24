package entidades.hibernate.catalogos.ado;

import java.util.ArrayList;
import java.util.Collection;

import org.hibernate.query.Query;

import entidades.hibernate.catalogos.entidades.Marca;
import entidades.hibernate.catalogos.entidades.Modelo;
import sesion.infraestructura.commun.ADO;
import sesion.infraestructura.commun.WrapperIDDesc;

public class ModeloADO extends ADO<Object>
{
	private static final long serialVersionUID = 1L;

	@Override
	public WrapperIDDesc buscaPorLlave() throws Exception 
	{
		return null;
	}

	@SuppressWarnings("rawtypes")
	public class BuscaTodosModelos implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection<?> busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			String query = "from Modelo t order by t.nombreModelo asc";
			
			Query<Modelo> hql = getDb().createQuery(query);
			return hql.list();
		}
    }
	
	@SuppressWarnings("rawtypes")
	public class BuscaTodosModelosActivos implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection<?> busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			String query = "from Modelo t where t.status = 1 order by t.nombreModelo asc";
			
			Query<Modelo> hql = getDb().createQuery(query);
			return hql.list();
		}
    }
	
	@SuppressWarnings("rawtypes")
	public class BuscaModelosActivosXMarca implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection<?> busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			Marca m = (Marca) objeto;
			if(m == null)
				return new ArrayList<Marca>();
			
			String query = "from Modelo t where marca.id = "+ m.getId() +" and t.status = 1 order by t.nombreModelo asc";
			
			Query<Modelo> hql = getDb().createQuery(query);
			return hql.list();
		}
    }
}
