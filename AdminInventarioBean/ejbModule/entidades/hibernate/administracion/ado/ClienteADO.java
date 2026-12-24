package entidades.hibernate.administracion.ado;

import java.util.Collection;

import org.hibernate.query.Query;

import entidades.hibernate.administracion.entidades.Cliente;
import sesion.infraestructura.commun.ADO;
import sesion.infraestructura.commun.WrapperIDDesc;

public class ClienteADO extends ADO<Object>
{
	private static final long serialVersionUID = 1L;

	@Override
	public WrapperIDDesc buscaPorLlave() throws Exception 
	{
		return null;
	}

	@SuppressWarnings("rawtypes")
	public class BuscaTodosClientes implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			String query = "from Cliente t order by t.nombre asc";
			Query<Cliente> hql = getDb().createQuery(query);
			return hql.list();
		}
    }
	
	@SuppressWarnings("rawtypes")
	public class BuscaClienteXCodigo implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			Cliente c = (Cliente) objeto;
			if(c == null)
				return null;
			
			String query = "from Cliente t where t.codigoCliente = :codigo";
			Query<Cliente> hql = getDb().createQuery(query);
			hql.setParameter("codigo", c.getCodigoCliente());
			return hql.list();
		}
    }
	
	@SuppressWarnings("rawtypes")
	public class BuscaClienteXRFC implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			Cliente c = (Cliente) objeto;
			if(c == null)
				return null;
			
			String query = "from Cliente t where t.rfc = :rfc";
			Query<Cliente> hql = getDb().createQuery(query);
			hql.setParameter("rfc", c.getRfc());
			return hql.list();
		}
    }

}
