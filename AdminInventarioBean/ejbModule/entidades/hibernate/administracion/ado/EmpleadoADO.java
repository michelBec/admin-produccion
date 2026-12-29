package entidades.hibernate.administracion.ado;

import java.util.Collection;

import org.hibernate.query.Query;

import entidades.hibernate.catalogos.entidades.Empleado;
import entidades.hibernate.catalogos.entidades.Producto;
import sesion.infraestructura.commun.ADO;
import sesion.infraestructura.commun.WrapperIDDesc;

public class EmpleadoADO extends ADO<Object>
{
	private static final long serialVersionUID = 1L;

	@Override
	public WrapperIDDesc buscaPorLlave() throws Exception 
	{
		return null;
	}

	@SuppressWarnings("rawtypes")
	public class BuscaEmpleadoXPropiedad implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			Empleado p = (Empleado) objeto;
			
			if(p == null)
				return null;
			
			String query = "from Empleado t ";
			
			String condicion = " where ";
			if(p.getCveEmpleado() != null)
			{
				query = query + condicion + " t.cveEmpleado = :cveEmpleado";
				condicion = " and ";
			}

			if(p.getNombre() != null)
			{
				query = query + condicion + " t.nombre like :nombre";
				condicion = " and ";
			}

			if(p.getPaterno() != null)
			{
				query = query + condicion + " t.paterno like :paterno";
				condicion = " and ";
			}
			
			if(p.getAlmacen() != null)
			{
				query = query + condicion + " t.almacen.id = :almacenId";
				condicion = " and ";
			}
			
			if(p.getArea() != null)
			{
				query = query + condicion + " t.area.id = :areaId";
				condicion = " and ";
			}
			
			if(p.getTaller() != null)
			{
				query = query + condicion + " t.taller.id = :tallerId";
				condicion = " and ";
			}
			
			query = query + " order by t.nombre asc";
			
			Query<Producto> hql = getDb().createQuery(query);
			
			if(p.getCveEmpleado() != null)
				hql.setParameter("cveEmpleado", p.getCveEmpleado());
			
			if(p.getNombre() != null)
				hql.setParameter("nombre", p.getNombre());

			if(p.getPaterno() != null)
				hql.setParameter("paterno", p.getPaterno());
			
			if(p.getAlmacen() != null)
				hql.setParameter("almacenId", p.getAlmacen().getId());
			
			if(p.getAlmacen() != null)
				hql.setParameter("areaId", p.getArea().getId());
			
			if(p.getAlmacen() != null)
				hql.setParameter("tallerId", p.getTaller().getId());
			
			return hql.list();
		}
    }
	
	
	@SuppressWarnings("rawtypes")
	public class BuscaEmpleadoXClave implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			Empleado c = (Empleado) objeto;
			if(c == null || c.getCveEmpleado() == null)
				return null;
			
			String query = "from Empleado e where e.cveEmpleado = :cveEmpleado";
			Query<Empleado> hql = getDb().createQuery(query);
			hql.setParameter("cveEmpleado", c.getCveEmpleado());
			return hql.list();
		}
    }
	
	@SuppressWarnings("rawtypes")
	public class BuscaEmpleadosXNombre implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			Empleado c = (Empleado) objeto;
			if(c == null || c.getNombre() == null)
				return null;
			
			String query = "from Empleado e where e.nombre like :nombre";
			Query<Empleado> hql = getDb().createQuery(query);
			hql.setParameter("nombre", c.getNombre());
			return hql.list();
		}
    }	
	
	@SuppressWarnings("rawtypes")
	public class BuscaEmpleadosXPaterno implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			Empleado c = (Empleado) objeto;
			if(c == null || c.getPaterno() == null)
				return null;
			
			String query = "from Empleado e where e.paterno like :paterno";
			Query<Empleado> hql = getDb().createQuery(query);
			hql.setParameter("paterno", c.getPaterno());
			return hql.list();
		}
    }
	
	@SuppressWarnings("rawtypes")
	public class BuscaEmpleadosXAlmacen implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			Empleado c = (Empleado) objeto;
			if(c == null || c.getAlmacen() == null || c.getAlmacen().getId() == null)
				return null;
			
			String query = "from Empleado e where e.almacen.id = :almacenId";
			Query<Empleado> hql = getDb().createQuery(query);
			hql.setParameter("almacenId", c.getAlmacen().getId());
			return hql.list();
		}
    }
	
	@SuppressWarnings("rawtypes")
	public class BuscaEmpleadosXArea implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			Empleado c = (Empleado) objeto;
			if(c == null || c.getArea() == null || c.getArea().getId() == null)
				return null;
			
			String query = "from Empleado e where e.area.id = :areaId";
			Query<Empleado> hql = getDb().createQuery(query);
			hql.setParameter("areaId", c.getArea().getId());
			return hql.list();
		}
    }
	
	@SuppressWarnings("rawtypes")
	public class BuscaEmpleadosXTaller implements ADO.BusquedaGenerica
    {
		private static final long serialVersionUID = 1L;

		@SuppressWarnings("unchecked")
		@Override
		public Collection busquedaGenerica(WrapperIDDesc unObjeto) throws Exception 
		{
			Empleado c = (Empleado) objeto;
			if(c == null || c.getTaller() == null || c.getTaller().getId() == null)
				return null;
			
			String query = "from Empleado e where e.taller.id = :tallerId";
			Query<Empleado> hql = getDb().createQuery(query);
			hql.setParameter("tallerId", c.getTaller().getId());
			return hql.list();
		}
    }
}
