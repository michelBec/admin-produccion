package org.neo.admin.gui.infraestructura;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.text.DecimalFormat;
import java.text.NumberFormat;

import javax.swing.JTextField;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import javax.swing.text.PlainDocument;

import sesion.infraestructura.utilerias.ImprimeConsola;

public class JIntegerField extends JTextField
{
	private static final long serialVersionUID = 1L;

	private long defaultNull = 0;

	private boolean conComas;

	private int size = 10;
	
	private int maxVal = Integer.MAX_VALUE;

	public JIntegerField()
	{
		initialize();
	}

	public JIntegerField(int longitud)
	{
		setMaxInts(longitud);
		initialize();
	}
	
	public JIntegerField(int longitud,boolean flag)
	{
		setMaxInts(longitud);
		setHorizontalAlignment(JTextField.RIGHT);
	}
	
	public JIntegerField(boolean flag)
	{
		setHorizontalAlignment(JTextField.RIGHT);
	}

	private void initialize()
	{
		addListenersFocusLost();
		setHorizontalAlignment(JTextField.RIGHT);
	}

	private void addListenersFocusLost()
	{
		addFocusListener(new FocusAdapter()
		{
			public void focusLost(FocusEvent e)
			{
				if (getText().equals(""))
				{
					setLong(defaultNull);
				}
			}
		});
	}
	
	public void addSelectionListener()
	{
		removeSelectionListener();
		addFocusListener(selectionListener);
	}
	
	public void removeSelectionListener()
	{
		removeFocusListener(selectionListener);
	}
	
	private FocusListener selectionListener = new FocusAdapter()
	{
		public void focusGained(FocusEvent e)
		{
			setSelectionStart(0);
			setSelectionEnd(getTexto().length());
		}
	};
	
	protected Document createDefaultModel()
	{
		return new IntegerDocument();
	}

	class IntegerDocument extends PlainDocument
	{
		private static final long serialVersionUID = 1L;

		public void insertString(int offs, String str, AttributeSet a) throws BadLocationException
		{
			if (str == null || str.equals(""))
			{
				return;
			}

			int i = 0;
			int j = 0;
			int leng = str.length();
			char[] dest = new char[leng];
			while (i < leng)
			{
				if (Character.isDigit(str.charAt(i)))
				{
					dest[j] = str.charAt(i);
					j++;
				}
				i++;
			}

			String result = new String(dest).trim();
			JTextField txtAux = new JTextField();
			txtAux.setText(getTexto());
			txtAux.getDocument().insertString(offs, result, a);

			result = txtAux.getText();
			if (result.length() > size)
			{
				result = result.substring(0, size);
			}

			setText("");
			
			try 
			{
				int	valor = Integer.parseInt(result);
				if( valor > getMaxVal())
				{
					result = String.valueOf(getMaxVal());
				}
				
			} 
			catch (NumberFormatException e1) 
			{
			}
			
			if(conComas)
			{
				if( !result.equals(""))
				{
					result = result.replaceAll(",","");
					NumberFormat nf = DecimalFormat.getIntegerInstance();
					nf.setMaximumFractionDigits(0);
					nf.setParseIntegerOnly(true);
					result = nf.format(new Double(result));
				}
			}
			
			super.insertString(0, result, a);

			try
			{
				setCaretPosition(offs + str.length());
			}
			catch (IllegalArgumentException e)
			{
				setCaretPosition(result.length());
			}
		}
	}

	public void setLongObj(Long val)
	{
		if (val == null)
		{
			setLong(defaultNull);
		}
		setLong(val.longValue());
	}

	public void setLong(long val)
	{
		setText("" + Math.abs(val));
	}

	public Long getLongObj()
	{
		Long l;
		try
		{
			l = new Long(getText());
		}
		catch (NumberFormatException e)
		{
			return new Long(defaultNull);
		}
		return l;
	}

	public long getLong()
	{
		return getLongObj().longValue();
	}

	public long getDefaultNull()
	{
		return defaultNull;
	}

	public void setDefaultNull(long valor)
	{
		defaultNull = Math.abs(valor);
	}

	public void setMaxInts(int longitud)
	{
		size = Math.abs(longitud);
	}

	private String getTexto()
	{
		return getText() == null ? "" : getText();
	}

	public Integer getInteger()
	{
		return new Integer(getLongObj().intValue());
	}

	public int getInt()
	{
		return getInteger().intValue();
	}

	public void setInteger(Integer val)
	{
		try {
			if (val == null)
			{
				setLong(getDefaultNull());
				return;
			}
			setInt(val.intValue());
		} catch (Exception e) {
			ImprimeConsola.imprimeMensaje(e);
		}
		
		
	}

	public void setInt(int val)
	{
		setText("" + val);
	}
	
	@Override
	public void setText(String t) {
        try {
            Document doc = getDocument();
            if (doc instanceof AbstractDocument) {
            	((AbstractDocument)doc).remove(0, doc.getLength());
                ((AbstractDocument)doc).insertString(0, t, null);
            }
            else {
                doc.remove(0, doc.getLength());
                doc.insertString(0, t, null);
            }
        } catch (BadLocationException e) {

        }
    }

	public boolean esConComas() 
	{
		return conComas;
	}

	public void setConComas(boolean b) 
	{
		conComas = b;
	}

	public int getMaxVal() 
	{
		return (maxVal<= 0) ? Integer.MAX_VALUE:maxVal;
	}

	public void setMaxVal(int i) 
	{
		maxVal = i;
	}
}
