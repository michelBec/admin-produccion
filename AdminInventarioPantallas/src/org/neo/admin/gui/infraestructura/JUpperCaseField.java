package org.neo.admin.gui.infraestructura;

import javax.swing.JTextField;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import javax.swing.text.PlainDocument;

public class JUpperCaseField extends JTextField
{
	private static final long serialVersionUID = 1L;
	private int size = 100;
	private boolean upperCase = true;

	public JUpperCaseField()
	{
		super();
	}

	public JUpperCaseField(int unTamanio)
	{
		size = unTamanio;
	}

	protected Document createDefaultModel()
	{
		return new UperCaseDocument();
	}

	class UperCaseDocument extends PlainDocument
	{
		private static final long serialVersionUID = 1L;

		public void insertString(int offs, String str, AttributeSet a) throws BadLocationException
		{
			if (str == null || str.equals(""))
			{
				return;
			}
			if (upperCase)
			{
				str = str.toUpperCase();
			}
			if (str.length() > size)
			{
				str = str.substring(0, size);
				super.insertString(offs, str, a);
				return;
			}
			if ((str.length() + getLength()) <= size)
			{
				super.insertString(offs, str, a);
			}
		}
	}

	public void setUpperCase(boolean flag)
	{
		upperCase = flag;
	}

	public void setMaxSize(int maxNumChars)
	{
		size = maxNumChars;
	}
}
