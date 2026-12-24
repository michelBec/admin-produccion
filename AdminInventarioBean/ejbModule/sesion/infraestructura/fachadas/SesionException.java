package sesion.infraestructura.fachadas;

public final class SesionException extends Exception
{
	private static final long serialVersionUID = 1L;
	protected int codigo;
	protected String mensajeDetallado;
	protected int severidad=0;
	
	protected Exception causa;
	
	public static int ABORTAR=0;  //Se saldra del programa, el error mas grave.
	public static int DETENER=1; //Detendra el proceso pero no se sale del sistema
	public static int INTERROGAR=2; //Usado cuando el error es aplicativo (ejemp. En validaciones)
	public static int INFORMAR=3; //Aplicativo tambien
	
	
	public static int CAPA_BD  =  0;   //capa base de datos
	public static int CAPA_ON  =  1;   //capa Objeto de negocios
	public static int CAPA_TX  =  2;   //capa Transaccion
	public static int CAPA_BEAN=  3;   //capa
	public static int CAPA_FRM =  4;   //capa Frame
	
	
	public SesionException()
	{
		super();
	}
	
	public SesionException(int codigo,String mensaje,int severidad)
	{
		super(mensaje);
		this.codigo=codigo;
		this.mensajeDetallado=mensaje;
		this.setSeveridad(severidad);
	}
	
	public SesionException(int codigo,String mensaje,int severidad,Exception e)
	{
		super(mensaje);
		this.codigo=codigo;
		this.mensajeDetallado=mensaje;
		this.setSeveridad(severidad);
		this.causa = e;
	}
	
	public int getCodigo()
	{   return this.codigo;    }
	
	public void setCodigo(int codigo)
	{   this.codigo=codigo;    }
	
	public String getMensajeDetallado()
	{   return this.mensajeDetallado;    }
	
	public void setMensajeDetallado(String mensaje)
	{   this.mensajeDetallado=mensaje;    }
	
	public int getSeveridad()
	{   return this.severidad;    }
	
	public void setSeveridad(int severidad)
	{
		switch (severidad)
		{
		case 0:
		case 1:
		case 2:
		case 3: this.severidad=severidad;
		break;
		default:this.severidad=0;
		}
	}
	
	public Exception getCausa() {
		return causa;
	}
	
}

