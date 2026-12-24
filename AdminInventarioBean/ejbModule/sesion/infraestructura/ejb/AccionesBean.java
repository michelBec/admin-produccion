package sesion.infraestructura.ejb;

import java.io.Serializable;
import java.sql.Connection;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.internal.SessionImpl;

import sesion.infraestructura.commun.ADO;
import sesion.infraestructura.commun.ComunADO;
import sesion.infraestructura.commun.Transaccion;
import sesion.infraestructura.commun.TransaccionAvanzada;
import sesion.infraestructura.commun.WrapperIDDesc;
import sesion.infraestructura.db.SesionBaseDatos;
import sesion.infraestructura.fachadas.SesionAcceso;
import sesion.infraestructura.fachadas.SesionException;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class AccionesBean extends SesionBaseDatos implements SesionAcceso
{
	public WrapperIDDesc buscaPorLlave(ADO unO) throws Exception
	{
		Transaction tx = null;
		Session db = null;
		Connection conexion = null;
		try
		{
			ImprimeConsola.imprimeMensaje("Inicio buscaPorLlave : ", unO);

			db = getSesionFactory().openSession();
			tx = db.beginTransaction();

			conexion = ((SessionImpl)db).connection();
			
			unO.setConexion(conexion);
			unO.setDb(db);
			WrapperIDDesc miData = unO.buscaPorLlave();
			tx.rollback();

			ImprimeConsola.imprimeMensaje("Fin buscaPorLlave : ", unO);
			return miData;
		}
		catch (Exception ex)
		{
			ImprimeConsola.imprimeMensaje(ex);
			if (tx != null)
				tx.rollback();
			throw new Exception("En busac por llave :  " + ex.getMessage());
		}
		finally
		{
			cierraConexion(db,conexion);
		}
	}

	public void baja(ADO unADO) throws Exception
	{
		Transaction tx = null;
		Session db = null;
		Connection conexion = null;
		try {
			ImprimeConsola.imprimeMensaje("Inicio baja : ",unADO);

			db = getSesionFactory().openSession();
			tx = db.beginTransaction();

			conexion = ((SessionImpl)db).connection();
			
			unADO.setConexion(conexion);
			unADO.setDb(db);
			unADO.baja();
			tx.commit();

			ImprimeConsola.imprimeMensaje("Fin baja :",unADO);

		} catch (Exception e) {
			ImprimeConsola.imprimeMensaje(e);
			if (tx != null)
				tx.rollback();
			throw e;
		}
		finally{
			cierraConexion(db,conexion);
		}
	}

	public WrapperIDDesc alta(ADO unO) throws Exception
	{
		Transaction tx = null;
		Session db = null;
		Connection conexion = null;
		try
		{
			ImprimeConsola.imprimeMensaje("Inicio alta : ", unO);

			db = getSesionFactory().openSession();
			tx = db.beginTransaction();

			conexion = ((SessionImpl)db).connection();
			unO.setDb(db);
			unO.setConexion(conexion);
			
			WrapperIDDesc miData = unO.alta();
			tx.commit();

			ImprimeConsola.imprimeMensaje("Fin alta :", unO);
			return miData;
		}
		catch (Exception ex)
		{
			ImprimeConsola.imprimeMensaje(ex);
			if (tx != null)
				tx.rollback();
			throw ex;
		}
		finally
		{
			cierraConexion(db,conexion);
		}
	}

	public WrapperIDDesc cambio(ADO unO) throws Exception
	{
		Transaction tx = null;
		Session db = null;
		Connection conexion = null;
		try
		{
			ImprimeConsola.imprimeMensaje("Inicio cambio : ", unO);

			db = getSesionFactory().openSession();
			tx = db.beginTransaction();
			
			conexion = ((SessionImpl)db).connection();

			unO.setDb(db);
			unO.setConexion(conexion);
			
			WrapperIDDesc miData = unO.cambio();
			tx.commit();

			ImprimeConsola.imprimeMensaje("Fin cambio : ", unO);
			return miData;
		}
		catch (Exception ex)
		{
			ImprimeConsola.imprimeMensaje(ex);
			if (tx != null)
				tx.rollback();
			throw ex;
		}
		finally
		{
			cierraConexion(db,conexion);
		}
	}

	public Collection<?> busquedaGenerica(ADO unO) throws Exception
	{
		Transaction tx = null;
		Session db = null;
		Connection conexion = null;
		try
		{
			ImprimeConsola.imprimeMensaje("Inicio busquedaGenerica : ", unO.getBusqueda());
			db = getSesionFactory().openSession();
			tx = db.beginTransaction();
			
			conexion = ((SessionImpl)db).connection();

			unO.setDb(db);
			unO.setConexion(conexion);
			
			Collection<?> col = unO.busquedaGenerica();
			tx.rollback();

			ImprimeConsola.imprimeMensaje("Fin busquedaGenerica : ", unO.getBusqueda());
			return col;
		}
		catch (SesionException e)
		{
			ImprimeConsola.imprimeMensaje(e);
			if (tx != null)
				tx.rollback();
			throw e;
		}
		finally
		{
			cierraConexion(db,conexion);
		}

	}

	public Serializable ejecutaTransaccion(Transaccion unO) throws Exception
	{
		Transaction tx = null;
		Session db = null;
		Connection conexion = null;
		try
		{
			ImprimeConsola.imprimeMensaje("Inicio ejecutaTransaccion : ", unO);
			db = getSesionFactory().openSession();
			tx = db.beginTransaction();
			
			conexion = ((SessionImpl)db).connection();
			
			unO.setConexion(conexion);
			unO.setDb(db);
			((SessionImpl)db).connection();
			Serializable ser = unO.ejecutaTransaccion();
			
			if(tx.isActive())
			{
				if (unO instanceof TransaccionAvanzada && ((TransaccionAvanzada)unO).isCompletedOk() == false) 
					tx.rollback();
				else
					tx.commit();
			}
			
			ImprimeConsola.imprimeMensaje("Fin ejecutaTransaccion : ", unO);
			return ser;
		}
		catch (Exception ex)
		{
			ImprimeConsola.imprimeMensaje(ex);
			if (tx != null)
				tx.rollback();
			throw ex;
		}
		finally
		{
			cierraConexion(db,conexion);
		}
	}


	@Override
	public Date getFecha() throws Exception 
	{
		Session db = getSesionFactory().openSession();
		Connection conexion = ((SessionImpl)db).connection();
		
		try
		{
			ComunADO ado = new ComunADO();
			ado.setConexion(conexion);
			return ado.getFecha();
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje("***** Error en getFecha ***** ");
			ImprimeConsola.imprimeMensaje(e);
			throw e;
		}
		finally 
		{
			cierraConexion(db,conexion);
		}
	}

	
	@Override
	public List<Serializable> altaMultiple(ADO unO) throws Exception 
	{
		Transaction tx = null;
		Session db = null;
		Connection conexion = null;
		try
		{
			ImprimeConsola.imprimeMensaje("Inicio alta Multiple : ", unO);

			db = getSesionFactory().openSession();
			tx = db.beginTransaction();

			conexion = ((SessionImpl)db).connection();
			unO.setDb(db);
			unO.setConexion(conexion);
			
			List<Serializable> resultado = unO.altaMultiple();
			tx.commit();

			ImprimeConsola.imprimeMensaje("Fin alta Multiple:", unO);
			return resultado;
		}
		catch (Exception ex)
		{
			ImprimeConsola.imprimeMensaje(ex);
			if (tx != null)
				tx.rollback();
			throw ex;
		}
		finally
		{
			cierraConexion(db,conexion);
		}
	}

	@Override
	public void bajaMultiple(ADO unADO) throws Exception 
	{
		Transaction tx = null;
		Session db = null;
		Connection conexion = null;
		
		try 
		{
			ImprimeConsola.imprimeMensaje("Inicio baja : ",unADO);

			db = getSesionFactory().openSession();
			tx = db.beginTransaction();

			conexion = ((SessionImpl)db).connection();
			unADO.setConexion(conexion);
			unADO.setDb(db);
			unADO.bajaMultiple();
			tx.commit();

			ImprimeConsola.imprimeMensaje("Fin baja :",unADO);

		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
			if (tx != null)
				tx.rollback();
			throw e;
		}
		finally
		{
			cierraConexion(db,conexion);
		}
	}
}

