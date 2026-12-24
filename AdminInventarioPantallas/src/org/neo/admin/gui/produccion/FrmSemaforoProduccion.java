package org.neo.admin.gui.produccion;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.TimeZone;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import org.neo.admin.gui.infraestructura.CommonIFrame;
import org.neo.admin.gui.infraestructura.EjecutaAccion;
import org.neo.admin.gui.infraestructura.EjecutaProceso;
import org.neo.admin.gui.infraestructura.SaveTableModel;
import org.neo.admin.gui.infraestructura.TableSorterChk;

import entidades.hibernate.catalogos.entidades.Empleado;
import sesion.infraestructura.utilerias.ImprimeConsola;

public class FrmSemaforoProduccion extends CommonIFrame
{
	private static final long serialVersionUID = 1L;
	private JPanel pnlCampos;
	private JScrollPane spTabla;
	private JTable tblDatos;
	
	Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("America/Mexico_City"));
	SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm");
	private JScrollPane spTablaStock;
	private JTable tblDatosStocck;
	private JComboBox<String> cboAlmacen;
	private JLabel lblAlmacen;
	private JScrollPane spTablaRepaYGarantia;
	private JTable tblRepaGaran;
	
	public FrmSemaforoProduccion() 
	{
		initialize();
		inicioPrograma("SEMAFORO DE PRODUCCION", null);
	}
	
	@Override
	public void inicioPrograma(String titulo, Empleado emp) 
	{
		setTitle(titulo);
		setSize(new Dimension(900,650));
		iniciaPantalla();
		addListeners();
	}
	
	private void initialize() 
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		getContentPane().setLayout(gridBagLayout);
		
		GridBagConstraints gbc_pnlCampos = new GridBagConstraints();
		gbc_pnlCampos.insets = new Insets(5, 5, 5, 5);
		gbc_pnlCampos.fill = GridBagConstraints.HORIZONTAL;
		gbc_pnlCampos.gridx = 0;
		gbc_pnlCampos.gridy = 1;
		getContentPane().add(getPnlCampos(), gbc_pnlCampos);
		
		GridBagConstraints gbc_spTabla = new GridBagConstraints();
		gbc_spTabla.insets = new Insets(5, 5, 5, 5);
		gbc_spTabla.fill = GridBagConstraints.BOTH;
		gbc_spTabla.gridx = 0;
		gbc_spTabla.gridy = 2;
		gbc_spTabla.weightx = 1;
		gbc_spTabla.weighty = 1;
		getContentPane().add(getSpTabla(), gbc_spTabla);
		
		GridBagConstraints gbc_spTablaRepaYGarantia = new GridBagConstraints();
		gbc_spTablaRepaYGarantia.insets = new Insets(5, 5, 5, 5);
		gbc_spTablaRepaYGarantia.fill = GridBagConstraints.BOTH;
		gbc_spTablaRepaYGarantia.gridx = 0;
		gbc_spTablaRepaYGarantia.gridy = 3;
		gbc_spTablaRepaYGarantia.weightx = 1;
		gbc_spTablaRepaYGarantia.weighty = 1;
		getContentPane().add(getSpTablaRepaYGarantia(), gbc_spTablaRepaYGarantia);
		
		GridBagConstraints gbc_spTablaStock = new GridBagConstraints();
		gbc_spTablaStock.fill = GridBagConstraints.BOTH;
		gbc_spTablaStock.gridx = 0;
		gbc_spTablaStock.gridy = 4;
		gbc_spTablaStock.weightx = 1;
		gbc_spTablaStock.weighty = 1;
		gbc_spTablaStock.insets = new Insets(5, 5, 5, 5);
		getContentPane().add(getSpTablaStock(), gbc_spTablaStock);
	}
	
	private void addListeners() 
	{
		getTblDatos().addMouseListener(new MouseAdapter() 
		{
			@Override
			public void mouseReleased(MouseEvent e) 
			{
				if(e.getClickCount() == 2)
					muestraDialogoEdicion();
			}
		});
		
		getTblDatosStocck().addMouseListener(new MouseAdapter() 
		{
			@Override
			public void mouseReleased(MouseEvent e) 
			{
				if(e.getClickCount() == 2)
					muestraDialogoEdicion();
			}
		});
	}
	
	@Override
	public void imprimir() 
	{
		try 
		{
			LinkedHashMap<String, String> hs = new LinkedHashMap<String, String>();
			hs.put("Reporte", "SEMAFORO DE PRODUCCION");
			
			TableSorterChk dtm = (TableSorterChk) getTblDatos().getModel();
		
			SaveTableModel.getInstance().sendTableToFile(dtm.getModel(), hs);
		}
		catch (Exception e) 
		{
			ImprimeConsola.imprimeMensaje(e);
		}
	}
	protected void muestraDialogoEdicion() 
	{
		DlgDetalleConfirmaProductoArea dlg = new DlgDetalleConfirmaProductoArea();
		dlg.setVisible(true);
	}
	protected void eventoGuardar() 
	{
		EjecutaProceso.ejecutaAccion(new EjecutaAccion() 
		{
			@Override
			public void metodoAEjecutar() 
			{
				boolean continuar = dialogo.dialogoPregunta("¿Estás seguro que deseas guardar los avances?");
				if (continuar) 
				{
					DlgConfirmaProductoArea dlg = new DlgConfirmaProductoArea();
					dlg.setVisible(true);
				}
			}
			
			@Override
			public void finalizar() 
			{
				
			}
		}, this);
		
	}
	
	@Override
	public void guardar() 
	{
		boolean continuar = dialogo.dialogoPregunta("¿Estás seguro que deseas guardar los avances?");
		if (continuar) 
		{
			try {
				DlgConfirmaProductoArea dlg = new DlgConfirmaProductoArea();
				dlg.setVisible(true);
			} catch (Exception e) 
			{
				ImprimeConsola.imprimeMensaje(e);
			}
			
		}
	}
	
	private void iniciaPantalla() 
	{
		TableSorterChk dtm = (TableSorterChk) getTblDatos().getModel();
		TableSorterChk dtmStock = (TableSorterChk) getTblDatosStocck().getModel();
		TableSorterChk dtmRepGaran = (TableSorterChk) getTblRepaGaran().getModel();
		
		try 
		{
			
			for (int i = 1; i < 10; i++) 
			{
				Vector<Object> v1 = new Vector<Object>();
				v1.add("100002026");
				v1.add("SMERI8I");
				v1.add("MEC-2604-00000"+i);
				v1.add("LEON");
				v1.add( sdf.parseObject("22-04-2026 19:00"));
				v1.add( sdf.parseObject("22-04-2026 19:00"));
				v1.add(new Boolean(false));
				v1.add(new Boolean(false));
				v1.add(new Boolean(false));
				v1.add(new Boolean(false));
				v1.add("EN PROCESO");
				
				dtm.addRow(v1);
				dtmStock.addRow(v1);
				dtmRepGaran.addRow(v1);
			}
			
			getTblDatos().setModel(dtm);
			getTblDatosStocck().setModel(dtmStock);
			getTblRepaGaran().setModel(dtmRepGaran);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
	}

	private JPanel getPnlCampos() 
	{
		if (pnlCampos == null) 
		{
			pnlCampos = new JPanel();
			GridBagLayout gbl_pnlCampos = new GridBagLayout();
			pnlCampos.setLayout(gbl_pnlCampos);
			GridBagConstraints gbc_lblAlmacen = new GridBagConstraints();
			gbc_lblAlmacen.insets = new Insets(5,5,5,5);
			gbc_lblAlmacen.anchor = GridBagConstraints.EAST;
			gbc_lblAlmacen.gridx = 0;
			gbc_lblAlmacen.gridy = 0;
			pnlCampos.add(getLblAlmacen(), gbc_lblAlmacen);
			GridBagConstraints gbc_cboAlmacen = new GridBagConstraints();
			gbc_cboAlmacen.insets = new Insets(5,5,5,5);
			gbc_cboAlmacen.fill = GridBagConstraints.HORIZONTAL;
			gbc_cboAlmacen.gridx = 1;
			gbc_cboAlmacen.gridy = 0;
			pnlCampos.add(getCboAlmacen(), gbc_cboAlmacen);
		}
		return pnlCampos;
	}
	
	private JScrollPane getSpTabla() 
	{
		if (spTabla == null) {
			spTabla = new JScrollPane();
			spTabla.setViewportView(getTblDatos());
			
			TitledBorder borde = BorderFactory.createTitledBorder("P E D I D O S");
			borde.setTitleJustification(TitledBorder.LEFT); 
			borde.setTitleFont(new Font("Arial", Font.BOLD, 14));
//			borde.setTitleColor(Color.YELLOW);
			spTabla.setBorder(borde);
		}
		return spTabla;
	}
	private JTable getTblDatos() 
	{
		if (tblDatos == null) 
		{
			tblDatos = new JTable(){
				private static final long serialVersionUID = 1L;

				@Override
				public boolean isCellEditable(int row, int column) 
				{
					if(tblDatos.getColumnModel().getColumnIndex("LIJA") == column ||
							tblDatos.getColumnModel().getColumnIndex("HERRERIA") == column ||
									tblDatos.getColumnModel().getColumnIndex("PINTURA") == column ||
											tblDatos.getColumnModel().getColumnIndex("ENSAMBLE") == column )
					{
						return true;
					}
					
					return false;
				}
			};
			
			String columns[]= {"PEDIDO","CODIGO PRODUCTO", "NUMERO DE SERIE" , "ALCACEN","FECHA SOLICITUD","FECHA COMPROMISO", "LIJA", "HERRERIA", "PINTURA", "ENSAMBLE","STATUS"};
			
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(columns);
			
			TableSorterChk ts = new TableSorterChk(dtm);
			ts.addSorterListener(tblDatos);
			tblDatos.setModel(ts);
			tblDatos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			tblDatos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			
			for (int i = 0; i < tblDatos.getColumnModel().getColumnCount(); i++) 
				tblDatos.getColumnModel().getColumn(i).setCellRenderer(new MiRenderPersonalizado());
			
		}
	
		return tblDatos;
	}
	
	public class MiRenderPersonalizado extends DefaultTableCellRenderer 
	{
		private static final long serialVersionUID = 1L;

		@Override
	    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) 
		{
	        // Llamar al comportamiento base para obtener el componente (un JLabel)
	        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
	        int indexLija = table.getColumnModel().getColumnIndex("LIJA");
	        int indexHerreria = table.getColumnModel().getColumnIndex("HERRERIA");
	        int indexPintura = table.getColumnModel().getColumnIndex("PINTURA");
	        int indexEnsamble = table.getColumnModel().getColumnIndex("ENSAMBLE");
	        
	        if(indexLija == column || indexHerreria == column ||
	        		indexPintura == column ||indexEnsamble == column)
	        {
	        	JCheckBox vv = new JCheckBox();
	        	vv.setHorizontalAlignment(JLabel.CENTER);
	        	if (value instanceof Boolean) {
	        		vv.setSelected((Boolean) value);
	            } else {
	            	vv.setSelected(false);
	            }
	        	return vv;
	        }
	        
	        int indexFechaSolicitud = table.getColumnModel().getColumnIndex("FECHA SOLICITUD");
	        int indexFechaCompromiso = table.getColumnModel().getColumnIndex("FECHA COMPROMISO");
	        int indexStatus = table.getColumnModel().getColumnIndex("STATUS");
	        
	        Date fechaCompromiso = (Date) table.getValueAt(row, indexFechaCompromiso);

	        if(indexFechaSolicitud == column)
	        {
	        	Date fechaSolicitud = (Date) table.getValueAt(row, indexFechaSolicitud);
	        	if(fechaSolicitud != null)
	        		c = super.getTableCellRendererComponent(table, sdf.format(fechaSolicitud), isSelected, hasFocus, row, column);
	        }

	        if(indexFechaCompromiso == column)
	        {
	        	if(fechaCompromiso != null)
	        		c = super.getTableCellRendererComponent(table, sdf.format(fechaCompromiso), isSelected, hasFocus, row, column);
	        }
	        
	        String descStatus = (String) table.getValueAt(row, indexStatus);
	        
	        setHorizontalAlignment(SwingConstants.CENTER);

	        if(isSelected)
	        {
	        	c.setForeground(Color.BLACK);
	        	c.setBackground(Color.LIGHT_GRAY);
	        	return c;
	        }
	        
	        if(descStatus.equalsIgnoreCase("TERMINADO"))
	        	return c;
	        
	        Date ahora = new Date();
	        
	        cal.setTime(fechaCompromiso);
	        cal.add(Calendar.HOUR, -1);
	        Date enRetraso = cal.getTime();
	        
	        if(ahora.getTime() >= enRetraso.getTime())
	        {
	        	c.setForeground(Color.WHITE);
	        	c.setBackground(Color.RED);
	        	return c;
	        }
	        
	        cal.setTime(fechaCompromiso);
	        cal.add(Calendar.HOUR, -2);
	        Date enAdvertencia = cal.getTime();
	        
	        if(ahora.getTime() >= enAdvertencia.getTime() && ahora.getTime() < enRetraso.getTime())
	        {
	        	c.setForeground(Color.BLACK);
	        	c.setBackground(Color.YELLOW);
	        	return c;
	        }
	        
	        if(ahora.getTime() < enAdvertencia.getTime())
	        {
	        	c.setForeground(Color.BLACK);
	        	c.setBackground(Color.GREEN);
	        	return c;
	        }

	        return c;
	    }
	}
	
	private JScrollPane getSpTablaStock() 
	{
		if (spTablaStock == null) 
		{
			spTablaStock = new JScrollPane();
			spTablaStock.setViewportView(getTblDatosStocck());
			TitledBorder borde = BorderFactory.createTitledBorder("S O L I C I T U D   D E   P R O D U C C I O N     D E    S T O C K");
			borde.setTitleJustification(TitledBorder.LEFT); // Centrar el texto
			borde.setTitleFont(new Font("Dialog", Font.BOLD, 14)); // Cambiar fuente
			borde.setTitleColor(Color.BLACK); // Cambiar color
			spTablaStock.setBorder(borde);
		}
		return spTablaStock;
	}
	
	private JTable getTblDatosStocck()
	{
		if (tblDatosStocck == null) 
		{
			tblDatosStocck = new JTable(){
				private static final long serialVersionUID = 1L;

				@Override
				public boolean isCellEditable(int row, int column) 
				{
					if(tblDatosStocck.getColumnModel().getColumnIndex("LIJA") == column ||
							tblDatosStocck.getColumnModel().getColumnIndex("HERRERIA") == column ||
									tblDatosStocck.getColumnModel().getColumnIndex("PINTURA") == column ||
											tblDatosStocck.getColumnModel().getColumnIndex("ENSAMBLE") == column )
					{
						return true;
					}
					
					return false;
				}
			};
			
			String columns[]= {"PEDIDO","CODIGO PRODUCTO", "NUMERO DE SERIE", "ALCACEN","FECHA SOLICITUD","FECHA COMPROMISO", "LIJA", "HERRERIA", "PINTURA", "ENSAMBLE","STATUS"};
			
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(columns);
			
			TableSorterChk ts = new TableSorterChk(dtm);
			ts.addSorterListener(tblDatosStocck);
			tblDatosStocck.setModel(ts);
			tblDatosStocck.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			tblDatosStocck.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			
			for (int i = 0; i < tblDatosStocck.getColumnModel().getColumnCount(); i++) 
				tblDatosStocck.getColumnModel().getColumn(i).setCellRenderer(new MiRenderPersonalizado());
			
		}
		
		return tblDatosStocck;
	}
	private JComboBox<String> getCboAlmacen() 
	{
		if (cboAlmacen == null) 
		{
			cboAlmacen = new JComboBox();
			cboAlmacen.setMinimumSize(new Dimension(200,22));
			cboAlmacen.setMaximumSize(new Dimension(200,22));
			cboAlmacen.setPreferredSize(new Dimension(200,22));
			
			cboAlmacen.addItem("Seleccione un almacen");
			cboAlmacen.addItem("LEON");
			cboAlmacen.addItem("PACHUCA");
		}
		return cboAlmacen;
	}
	
	private JLabel getLblAlmacen() 
	{
		if (lblAlmacen == null) 
		{
			lblAlmacen = new JLabel("Almacen:");
		}
		return lblAlmacen;
	}
	
	private JScrollPane getSpTablaRepaYGarantia() 
	{
		if (spTablaRepaYGarantia == null) 
		{
			spTablaRepaYGarantia = new JScrollPane();
			spTablaRepaYGarantia.setViewportView(getTblRepaGaran());
			
			TitledBorder borde = BorderFactory.createTitledBorder("R E P A R A C I O N E S   Y   G A R A N T I A S");
			borde.setTitleJustification(TitledBorder.LEFT); // Centrar el texto
			borde.setTitleFont(new Font("Dialog", Font.BOLD, 14)); // Cambiar fuente
			borde.setTitleColor(Color.BLACK); // Cambiar color
			spTablaRepaYGarantia.setBorder(borde);
		}
		return spTablaRepaYGarantia;
	}
	private JTable getTblRepaGaran() 
	{
		if (tblRepaGaran == null) 
		{
			tblRepaGaran = new JTable(){
				private static final long serialVersionUID = 1L;

				@Override
				public boolean isCellEditable(int row, int column) 
				{
					if(tblDatosStocck.getColumnModel().getColumnIndex("LIJA") == column ||
							tblDatosStocck.getColumnModel().getColumnIndex("HERRERIA") == column ||
									tblDatosStocck.getColumnModel().getColumnIndex("PINTURA") == column ||
											tblDatosStocck.getColumnModel().getColumnIndex("ENSAMBLE") == column )
					{
						return true;
					}
					
					return false;
				}
			};
			
			String columns[]= {"PEDIDO","CODIGO PRODUCTO", "NUMERO DE SERIE", "ALCACEN","FECHA SOLICITUD","FECHA COMPROMISO", "LIJA", "HERRERIA", "PINTURA", "ENSAMBLE","STATUS"};
			
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(columns);
			
			TableSorterChk ts = new TableSorterChk(dtm);
			ts.addSorterListener(tblRepaGaran);
			tblRepaGaran.setModel(ts);
			tblRepaGaran.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			tblRepaGaran.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			
			for (int i = 0; i < tblRepaGaran.getColumnModel().getColumnCount(); i++) 
				tblRepaGaran.getColumnModel().getColumn(i).setCellRenderer(new MiRenderPersonalizado());
			
		}
		return tblRepaGaran;
	}
}
