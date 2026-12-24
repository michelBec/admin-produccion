package org.neo.admin.gui.infraestructura;

import java.text.SimpleDateFormat;
import java.util.Date;

import entidades.hibernate.catalogos.entidades.Empleado;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class DlgCalendario extends CommonDialog
{
	private static final long serialVersionUID = 1L;

	private javax.swing.JPanel jContentPane = null;
    
    private com.toedter.calendar.JCalendar jCalendar = null;
    private javax.swing.JButton cmdAceptar = null;
    private String fecha = null;
    
    private static DlgCalendario clndr = new DlgCalendario();
    
    private DlgCalendario()
    {
    	setTitle("Calendario");
        initialize();
    }
    
    public static DlgCalendario getInstance()
    {
        if( clndr == null)
        {
            clndr = new DlgCalendario();
        }
        return clndr;
    }
    
    private void initialize()
    {
        this.setSize(430, 320);
        this.setContentPane(getJContentPane());
        setModal(true);
        this.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent e)
            {
                fecha = null;
                salir();
            }
        });
        centrarPantalla(this);
    }

    private void salir()
    {
        dispose();
    }
    
    private javax.swing.JPanel getJContentPane()
    {
        if (jContentPane == null)
        {
            jContentPane = new javax.swing.JPanel();
            java.awt.GridBagConstraints consGridBagConstraints4 = new java.awt.GridBagConstraints();
            java.awt.GridBagConstraints consGridBagConstraints3 = new java.awt.GridBagConstraints();
            consGridBagConstraints3.fill = java.awt.GridBagConstraints.BOTH;
            consGridBagConstraints3.weighty = 1.0;
            consGridBagConstraints3.weightx = 1.0;
            consGridBagConstraints3.gridy = 0;
            consGridBagConstraints3.gridx = 0;
            consGridBagConstraints4.gridy = 1;
            consGridBagConstraints4.gridx = 0;
            consGridBagConstraints4.weighty = 1.0D;
            consGridBagConstraints4.anchor = java.awt.GridBagConstraints.NORTH;
            jContentPane.setLayout(new java.awt.GridBagLayout());
            jContentPane.add(getJCalendar(), consGridBagConstraints3);
            jContentPane.add(getCmdAceptar(), consGridBagConstraints4);
        }
        return jContentPane;
    }
    
    private com.toedter.calendar.JCalendar getJCalendar()
    {
        if (jCalendar == null)
        {
            jCalendar = new com.toedter.calendar.JCalendar();
        }
        return jCalendar;
    }

    private javax.swing.JButton getCmdAceptar()
    {
        if (cmdAceptar == null)
        {
            cmdAceptar = new javax.swing.JButton();
            cmdAceptar.setText("Aceptar");
            cmdAceptar.addActionListener(new java.awt.event.ActionListener()
                    {
                public void actionPerformed(java.awt.event.ActionEvent e)
                {
                    fecha = fechaToString(jCalendar.getDate());
                    salir();
                }
                    });
        }
        return cmdAceptar;
    }
    
    public void navegacion()
    {
    }

    public void ajustaMensajes()
    {
    }
    
    public String getFecha()
    {
        return fecha;
    }
    
    public void setFecha(String string)
    {
        fecha = string;
    }

	@Override
	public void inicioPrograma(String titulo, Empleado emp) 
	{
		
	}
	
	public String fechaToString(Date myDate) 
	{
		try 
		{
			SimpleDateFormat myFormat = new SimpleDateFormat("dd-MM-yyyy");
			String miString = myFormat.format(myDate);
			return miString;
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje("Exception de fecha" + e);
		}
		return null;
	}
    
} //  @jve:visual-info  decl-index=0 visual-constraint="10,10"
