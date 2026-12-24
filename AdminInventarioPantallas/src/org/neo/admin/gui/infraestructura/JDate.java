package org.neo.admin.gui.infraestructura;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.swing.JFormattedTextField;
import javax.swing.JTextField;
import javax.swing.text.BadLocationException;
import javax.swing.text.MaskFormatter;

public class JDate extends JFormattedTextField
{
	private static final long serialVersionUID = 1L;
	public static final int DMY = 1;
	public static final int YMD = 2;
	private String DMY_MASK = "##-##-####";
	private String YMD_MASK = "####-##-##";
	private String YMD_PATERN = "yyyy-MM-dd";
	private String DMY_PATERN = "dd-MM-yyyy";
	private int tipoFormato = DMY;
	private MaskFormatter ff = null;
	private boolean teclaTyped = false;
	private int actualYear = -1;
	private String dia = "";
	private String mes = "";
	private String year = "";
	private int diaPos = 0;
	private int mesPos = 3;
	private int yearPos = 6;

	private DlgCalendario dlgCal = null;

	public JDate()
	{
		super(new MaskFormatter());
		addListeners();
		setHorizontalAlignment(JTextField.RIGHT);
		ff = ((MaskFormatter) getFormatter());
		setMask();
		setDate(null);
		this.setSize(430, 320);
	}

	protected void addListeners()
	{
		addKeyListener(new KeyAdapter()
		{
			public void keyTyped(KeyEvent e)
			{
				teclaTyped = true;
			}
			public void keyReleased(KeyEvent e)
			{
				if (e.getKeyCode() == KeyEvent.VK_DELETE)
				{
					teclaTyped = true;
				}
				validaFecha();
				teclaTyped = false;
			}
		});

		addMouseListener(new MouseAdapter()
		{
			public void mouseClicked(MouseEvent e)
			{
				if (isEnabled() && isEditable() )
				{
					if (e.getClickCount() == 2)
					{
						if (e.getButton() == MouseEvent.BUTTON1)
						{
							dlgCal = DlgCalendario.getInstance();
							dlgCal.setVisible(true);
							if (dlgCal.getFecha() != null)
							{
								setDateText(dlgCal.getFecha());
							}
						}
						eventoFocus();
					}
				}
			}
		});
	}

	protected void eventoFocus() 
	{
		this.requestFocus();
	}

	protected void setDateText(String string) 
	{
		setText(dlgCal.getFecha());
	}

	private String fillWithCharLeft(String cad, int size, char letra)
	{
		int sixe = size - cad.trim().length();
		int i = 0;
		String tmp = "";
		String let = "" + letra;
		while (i < sixe)
		{
			tmp = tmp + let;
			i++;
		}
		return tmp + cad.trim();
	}

	private String fillWithCharRight(String cad, int size, char letra)
	{
		int sixe = size - cad.trim().length();
		int i = 0;
		String tmp = "";
		String let = "" + letra;
		while (i < sixe)
		{
			tmp = tmp + let;
			i++;
		}
		return cad.trim() + tmp;
	}

	private void validaFecha()
	{
		if (!teclaTyped)
		{
			return;
		}

		int caretpos = getCaretPosition();
		int mesint = 0;

		String txt = getText();
		dia = txt.substring(diaPos, diaPos + 2);
		mes = txt.substring(mesPos, mesPos + 2);
		year = txt.substring(yearPos, yearPos + 4);

		if (getSize(mes) > 0)
		{
			mesint = new Integer(mes.trim()).intValue();

			if (mesint > 12)
			{
				mes = "12";
				mesint = 12;
			}

			if (getSize(mes) < 2)
			{
				if (mes.startsWith(" "))
				{
					mes = "0" + mes.trim();
				}
				else
					mes = mes.trim() + " ";
			}

			if (mes.equals("00"))
			{
				mes = "01";
			}

			try
			{
				getDocument().insertString(mesPos, mes, null);
			}
			catch (BadLocationException e)
			{
			}
		}

		if (getSize(year) > 0)
		{

			if (getSize(year) < 4)
			{
				if (year.startsWith(" "))
				{
					year = fillWithCharLeft(year.trim(), 4, '0');
				}
				else
				{
					year = fillWithCharRight(year.trim(), 4, ' ');
				}
			}
			if (year.equals("0000"))
			{
				year = "" + getYearActual();
			}

			try
			{
				getDocument().insertString(yearPos, year.trim(), null);
			}
			catch (BadLocationException e)
			{
			}

		}

		if (getSize(dia) > 0)
		{
			int diaInt = new Integer(dia.trim()).intValue();
			int maxdias = getMaxDays(mesint);

			if (diaInt > maxdias)
			{
				dia = "" + maxdias;
			}
			if (getSize(dia) < 2)
			{
				if (dia.startsWith(" "))
				{
					dia = "0" + dia.trim();
				}
				else
					dia = dia.trim() + " ";
			}

			if (dia.equals("00"))
			{
				dia = "01";
			}
			try
			{
				getDocument().insertString(diaPos, dia, null);
			}
			catch (BadLocationException e)
			{
			}

		}
		setCaretPosition(caretpos);
	}

	/**
	 * Obtiene el tamaño de un String
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @param str String
	 * @return int
	 * @since 26/07/2004
	 */
	private int getSize(String str)
	{
		return str.trim().length();
	}

	/**
	 * Obtiene el máximo n&uacute;mero de d&iacute;as que tiene el mes indicado
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @param mes int
	 * @return int
	 * @since 26/07/2004
	 */
	private int getMaxDays(int mes)
	{
		switch (mes)
		{
			case 1 :
			case 3 :
			case 5 :
			case 7 :
			case 8 :
			case 10 :
			case 12 :
			default :
				return 31;

			case 4 :
			case 6 :
			case 9 :
			case 11 :
				return 30;

			case 2 :
				{
					return getDiasFebrero();
				}
		}
	}

	/**
	 * Sobreescribe el m&eacute;todo commitEdit de JFormattedTextField para validar 
	 * la fecha
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @throws java.text.ParseException
	 * @since 26/07/2004
	 **/
	public void commitEdit() throws ParseException
	{
		try
		{
			super.commitEdit();
		}
		catch (ParseException e)
		{
			if ((getSize(dia) > 0) || (getSize(mes) > 0) || (getSize(year) > 0))
			{

				dia = fillWithCharLeft(dia, 2, '0');
				mes = fillWithCharLeft(mes, 2, '0');
				year = fillWithCharLeft(year, 4, '0');
				if (year.equals("0000"))
				{
					year = "" + getYearActual();
				}

				if (tipoFormato == YMD)
				{
					setText(year + "-" + mes + "-" + dia);
				}
				else
				{
					setText(dia + "-" + mes + "-" + year);
				}

				teclaTyped = true;
				validaFecha();
				teclaTyped = false;

			}
			else
			{
				setValue(null);
			}
			super.commitEdit();
		}

	}

	/**
	 * Obtiene los d&iacute;as que tiene febrero.
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @return int
	 * @since 26/07/2004
	 */
	private int getDiasFebrero()
	{
		Date fecha = getFecha();

		Date myFecha = (Date) fecha.clone();
		int myDia, mySiguienteDia;

		myDia = this.getDay(myFecha);

		myFecha = new Date((myFecha.getTime() + ((long) 1) * (86400000L)));

		mySiguienteDia = this.getDay(myFecha);
		if (mySiguienteDia < myDia)
			return 29;

		return 28;
	}

	/**
	 * Obtiene una fecha con el 29 de febrero del año que est&aacute; en pantalla,
	 * si en pantalla no se ha indicado un año completo, se obtiene el de la fecha del
	 * sistema
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @return Date
	 * @since 26/07/2004
	 **/
	private Date getFecha()
	{
		Calendar cl = Calendar.getInstance();
		cl.set(Calendar.DAY_OF_MONTH, 29);
		cl.set(Calendar.MONTH, Calendar.FEBRUARY);

		//Si no ha indicado el año, indicamos el de la fecha actual de la "PC".
		if (getSize(year) < 4)
		{

			cl.set(Calendar.YEAR, getYearActual());
		}
		else
		{
			cl.set(Calendar.YEAR, new Integer(year.trim()).intValue());
		}
		return cl.getTime();
	}

	/**
	 * Obtiene el año en curso
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @return int
	 * @since 26/07/2004
	 */
	private int getYearActual()
	{
		Calendar sysD = null;
		if (actualYear == -1)
		{
			sysD = Calendar.getInstance();
			sysD.setTimeInMillis(System.currentTimeMillis());
		}
		return sysD.get(Calendar.YEAR);
	}

	/**
	 * Obtiene el d&iacute;a de la fecha indicada
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @param fecha Date
	 * @return int
	 * @since 26/07/2004
	 */
	private int getDay(Date fecha)
	{
		Calendar cl = Calendar.getInstance();
		cl.setTime(fecha);
		return cl.get(Calendar.DAY_OF_MONTH);
	}

	/**
	 * Obtiene la fecha del componente.
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @return Date
	 * @since 27/07/2004
	 */
	public Date getDate()
	{
		Date fec = null;
		try
		{
			SimpleDateFormat myFormat = new SimpleDateFormat(getPatern());
			fec = myFormat.parse(getText());
			fec = getDateSinHMS(fec);
		}
		catch (Exception e)
		{
			//No hacemos nada, simplemente regresamos el valor de fec,
			//que en este caso es null	
		}
		return fec;
	}

	/**
	 * Obtiene la fecha indicada con horas = minutos = segundos = milisegundos = 0;
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @param fec Date
	 * @return date
	 * @since 2/09/2004
	 */
	private Date getDateSinHMS(Date fec)
	{
		Calendar cl = Calendar.getInstance();
		cl.setTime(fec);
		cl.set(Calendar.HOUR_OF_DAY, 0);
		cl.set(Calendar.MINUTE, 0);
		cl.set(Calendar.SECOND, 0);
		cl.set(Calendar.MILLISECOND, 0);
		return cl.getTime();
	}

	/**
	 * Obtiene el patr&oacute;n de fecha que se est&aacute; utilizando.
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @return String
	 * @since 27/07/2004
	 * @see JDate#DMY_PATERN
	 * @see JDate#YMD_PATERN
	 */
	private String getPatern()
	{
		return tipoFormato == YMD ? YMD_PATERN : DMY_PATERN;
	}

	/**
	 * Inicializa el componente con la fecha especificada.
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @param fec Date
	 * @since 27/07/2004
	 */
	public void setDate(Date fec)
	{
		try
		{
			SimpleDateFormat myFormat = new SimpleDateFormat(getPatern());
			String str = myFormat.format(fec);
			setValue(str);
			//			setText(str);
		}
		catch (Exception e)
		{
			setValue(null);
			dia = "";
			mes = "";
			year = "";
		}
		try
		{
			commitEdit();
		}
		catch (ParseException e1)
		{
			setValue(null);
		}

	}
	
	/**
	 * Inicializa la fecha en el componente con un Timestamp
	 * @param fec Timestamp
	 * @since 28/12/2005
	 * @author Carlos Eduardo Andrade Raya
	 */
	public void setTimestamp(Timestamp fec)
	{
		
		setDate( (fec == null)?null: new Date(fec.getTime()));
	}
	
	
	
	

	/**
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @return int
	 * @since 27/07/2004
	 * @see JDate#DMY
	 * @see JDate#YMD
	 **/
	public int getTipoFormato()
	{
		return tipoFormato;
	}

	/**
	 * Inicializa el tipo de formato de fecha
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @param tipo
	 * @since 27/07/2004
	 * @see JDate#DMY
	 * @see JDate#YMD
	 **/
	public void setTipoFormato(int tipo)
	{
		tipoFormato = tipo;
		setMask();
	}

	/**
	 * Inicializa la mascara que utilizará el componente.
	 * @author Ing. Gabriel Dolores Garc&iacute;a.
	 * @since 27/07/2004
	 * @see JDate#DMY_MASK
	 * @see JDate#YMD_MASK
	 */
	private void setMask()
	{
		try
		{
			ff.setMask(tipoFormato == YMD ? YMD_MASK : DMY_MASK);
		}
		catch (ParseException e)
		{
			e.printStackTrace();
		}

		if (tipoFormato == YMD)
		{
			yearPos = 0;
			mesPos = 5;
			diaPos = 8;

		}

	}

}
