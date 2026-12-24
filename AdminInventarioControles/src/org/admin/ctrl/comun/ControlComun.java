package org.admin.ctrl.comun;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

import entidades.hibernate.BaseEntity;
import entidades.hibernate.ado.GenericADO;
import sesion.infraestructura.fachadas.IniciaSesion;
import sesion.infraestructura.fachadas.SesionAccesoADatos;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class ControlComun 
{
	private static SesionAccesoADatos sesion;
    protected Date fecha;
    protected static final SimpleDateFormat formatoHoras = new SimpleDateFormat("HH:mm");
	protected static final SimpleDateFormat formatoFechas = new SimpleDateFormat("dd/MM/yyyy");
    
	public ControlComun()
	{
		zonaHoraria();
		conectaAS();
	}
	
	public void zonaHoraria()
	{
		TimeZone.setDefault(TimeZone.getTimeZone("Etc/GMT+6"));
	}
	
	@Override
	protected void finalize() throws Throwable
	{
		String msn = "/************ Destuyendo Controlador**********///";
		ImprimeConsola.imprimeMensaje(msn);
		super.finalize();
	}
	
	public SesionAccesoADatos getSesion() 
	{
		iniciaSesion();
		return sesion;
	}
	
	public void setSesion(SesionAccesoADatos datos) 
	{
		sesion = datos;
	}
	
	public void conectaAS() 
	{
	    if (sesion == null) 
	    {
            iniciaSesion();
	    }
	    else 
	    {
	        try 
	        {
	            sesion.getFecha();
	        } 
	        catch (Exception e)
	        {
                iniciaSesion();
	        }
	    }
	}

    protected void iniciaSesion()
    {
        try
        {
            IniciaSesion miInicio = new IniciaSesion();
            sesion = miInicio.conecta();
        }
        catch(Throwable e)
        {
            ImprimeConsola.imprimeMensaje("ERROR : "+e.getMessage());
            e.printStackTrace();
        }
    }
	
    public BaseEntity guardaEntidad(BaseEntity vo) throws Exception
    {
    	GenericADO unADO = new GenericADO();
    	unADO.setObjeto(vo);
    	return (BaseEntity) getSesion().alta(unADO);
    }
    
    public BaseEntity modificaEntidad(BaseEntity vo) throws Exception
    {
    	GenericADO unADO = new GenericADO();
    	unADO.setObjeto(vo);
    	return (BaseEntity) getSesion().cambio(unADO);
    }
    
    public void eliminaEntidad(BaseEntity vo) throws Exception
    {
    	GenericADO unADO = new GenericADO();
    	unADO.setObjeto(vo);
    	getSesion().baja(unADO);
    }
    
    public Timestamp getFechaTimestamp() throws Exception 
	{
		Timestamp miF = new Timestamp(sesion.getFecha().getTime());
		return miF;
	}
    
    public static void main(String[] args) 
    {
		ControlComun control = new ControlComun();
		control.iniciaSesion();
	}

}