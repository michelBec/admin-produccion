package entidades.hibernate.catalogos.ado;

import java.util.Collection;

import org.hibernate.query.Query;

import entidades.hibernate.catalogos.entidades.Producto;
import sesion.infraestructura.commun.ADO;
import sesion.infraestructura.commun.WrapperIDDesc;

public class ProductoADO extends ADO<Object>
{
	private static final long serialVersionUID = 1L;

	@Override
	public WrapperIDDesc buscaPorLlave() throws Exception 
	{
		return null;
	}

	@SuppressWarnings("rawtypes")
	public class BuscaXClaveProducto implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			Producto p = (Producto) objeto;
			
			if(p == null)
				return null;
			
			String query = "from Producto t where t.codigoProducto = :cvePro";
			
			Query<Producto> hql = getDb().createQuery(query);
			hql.setParameter("cvePro", p.getCodigoProducto());
			return hql.list();
		}
    }
	
	@SuppressWarnings("rawtypes")
	public class BuscaProductoXPropiedad implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			Producto p = (Producto) objeto;
			
			if(p == null)
				return null;
			
			String query = "from Producto t ";
			
			String condicion = " where ";
			if(p.getCodigoProducto() != null)
			{
				query = query + condicion + " t.codigoProducto = :cvePro";
				condicion = " and ";
			}

			if(p.getTipoProducto() != null)
			{
				query = query + condicion + " t.tipoProducto.id = :tipoProductoId";
				condicion = " and ";
			}

			if(p.getOrientacionProducto() != null)
			{
				query = query + condicion + " t.orientacionProducto.id = :orientacionProductoId";
				condicion = " and ";
			}
			
			if(p.getModelo() != null)
			{
				if(p.getModelo().getStatus().intValue() == 1) 
					query = query + condicion + " t.modelo.id = :modeloId";
				else
					query = query + condicion + " t.modelo.marca.id = :marcaId";
			}
			
			query = query + " order by t.nombre asc";
			
			Query<Producto> hql = getDb().createQuery(query);
			
			if(p.getCodigoProducto() != null)
				hql.setParameter("cvePro", p.getCodigoProducto());

			if(p.getTipoProducto() != null)
				hql.setParameter("tipoProductoId", p.getTipoProducto().getId());

			if(p.getOrientacionProducto() != null)
				hql.setParameter("orientacionProductoId", p.getOrientacionProducto().getId());
			
			if(p.getModelo() != null)
			{
				if(p.getModelo().getStatus().intValue() == 1) 
					hql.setParameter("modeloId", p.getModelo().getId());
				else
					hql.setParameter("marcaId", p.getModelo().getMarca().getId());
			}
			
			return hql.list();
		}
		
    }
}
