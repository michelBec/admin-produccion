package org.neo.admin.gui.produccion;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class DlgDetalleConfirmaProductoArea extends JDialog
{
	private static final long serialVersionUID = 1L;
	
	private JPanel pnlCampos;
	private JLabel lblPedido;
	private JTextField txtPedido;
	private JLabel lblProducto;
	private JTextField txtCodigoProducto;
	private JLabel lblAlmacen;
	private JTextField txtAlmacen;
	private JLabel lblFechaSolicitado;
	private JTextField txtFechaSolicitud;
	private JLabel lblFechaCompromiso;
	private JTextField txtFechaCompromiso;
	private JLabel lblEstatus;
	private JTextField txtStatus;
	private JScrollPane spTabla;
	private JTable tblDatos;
	private JLabel lblNumeroSerie;
	private JTextField txtNumeroSerie;
	
	public DlgDetalleConfirmaProductoArea() 
	{
		initialize();

		setTitle("AVANCE DE PRODUCCION");
		setSize(613,395);
		addListeners();
		setModal(true);
	}
	
	private void addListeners() 
	{
		this.addWindowListener(new WindowAdapter() 
		{
			@Override
			public void windowClosing(WindowEvent e) 
			{
				int respuesta = JOptionPane.showConfirmDialog(null,"¿Estás seguro que deseas salir?, no se guardara el avance",
					    "Confirmacion",       
					    JOptionPane.YES_NO_OPTION,     
					    JOptionPane.WARNING_MESSAGE    
					);

					if (respuesta == JOptionPane.YES_OPTION) 
						dispose();
			}
		});
	}

	private void initialize() 
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		getContentPane().setLayout(gridBagLayout);
		
		GridBagConstraints gbc_pnlCampos = new GridBagConstraints();
		gbc_pnlCampos.fill = GridBagConstraints.HORIZONTAL;
		gbc_pnlCampos.insets = new Insets(5, 5, 5, 0);
		gbc_pnlCampos.gridx = 0;
		gbc_pnlCampos.gridy = 0;
		getContentPane().add(getPnlCampos(), gbc_pnlCampos);
		
		GridBagConstraints gbc_spTablaDatos = new GridBagConstraints();
		gbc_spTablaDatos.fill = GridBagConstraints.BOTH;
		gbc_spTablaDatos.gridx = 0;
		gbc_spTablaDatos.gridy = 1;
		gbc_spTablaDatos.weightx = 1;
		gbc_spTablaDatos.weighty = 1;
		gbc_spTablaDatos.insets = new Insets(5, 5, 5, 5);
		getContentPane().add(getSpTabla(), gbc_spTablaDatos);
		
		ImageIcon icono = new ImageIcon(getClass().getResource("../recursos/iCONO16.png"));
	    Image imagen = icono.getImage();
	    this.setIconImage(imagen);
	}
	
	private JPanel getPnlCampos()
	{
		if (pnlCampos == null) 
		{
			pnlCampos = new JPanel();
			GridBagLayout gbl_pnlCampos = new GridBagLayout();
			pnlCampos.setLayout(gbl_pnlCampos);
			GridBagConstraints gbc_lblPedido = new GridBagConstraints();
			gbc_lblPedido.insets = new Insets(5,5,5,5);
			gbc_lblPedido.anchor = GridBagConstraints.EAST;
			gbc_lblPedido.gridx = 0;
			gbc_lblPedido.gridy = 0;
			pnlCampos.add(getLblPedido(), gbc_lblPedido);
			GridBagConstraints gbc_txtPedido = new GridBagConstraints();
			gbc_txtPedido.insets = new Insets(5,5,5,5);
			gbc_txtPedido.fill = GridBagConstraints.WEST;
			gbc_txtPedido.gridx = 1;
			gbc_txtPedido.gridy = 0;
			pnlCampos.add(getTxtPedido(), gbc_txtPedido);
			GridBagConstraints gbc_lblProducto = new GridBagConstraints();
			gbc_lblProducto.anchor = GridBagConstraints.EAST;
			gbc_lblProducto.insets = new Insets(5,5,5,5);
			gbc_lblProducto.gridx = 0;
			gbc_lblProducto.gridy = 1;
			pnlCampos.add(getLblProducto(), gbc_lblProducto);
			GridBagConstraints gbc_txtCodigoProducto = new GridBagConstraints();
			gbc_txtCodigoProducto.insets = new Insets(5,5,5,5);
			gbc_txtCodigoProducto.fill = GridBagConstraints.WEST;
			gbc_txtCodigoProducto.gridx = 1;
			gbc_txtCodigoProducto.gridy = 1;
			pnlCampos.add(getTxtCodigoProducto(), gbc_txtCodigoProducto);
			GridBagConstraints gbc_lblNumeroSerie = new GridBagConstraints();
			gbc_lblNumeroSerie.anchor = GridBagConstraints.EAST;
			gbc_lblNumeroSerie.insets = new Insets(5,5,5,5);
			gbc_lblNumeroSerie.gridx = 0;
			gbc_lblNumeroSerie.gridy = 2;
			pnlCampos.add(getLblNumeroSerie(), gbc_lblNumeroSerie);
			GridBagConstraints gbc_txtNumeroSerie = new GridBagConstraints();
			gbc_txtNumeroSerie.anchor = GridBagConstraints.WEST;
			gbc_txtNumeroSerie.insets = new Insets(5,5,5,5);
			gbc_txtNumeroSerie.gridx = 1;
			gbc_txtNumeroSerie.gridy = 2;
			pnlCampos.add(getTxtNumeroSerie(), gbc_txtNumeroSerie);
			GridBagConstraints gbc_lblAlmacen = new GridBagConstraints();
			gbc_lblAlmacen.anchor = GridBagConstraints.EAST;
			gbc_lblAlmacen.insets = new Insets(5,5,5,5);
			gbc_lblAlmacen.gridx = 0;
			gbc_lblAlmacen.gridy = 3;
			pnlCampos.add(getLblAlmacen(), gbc_lblAlmacen);
			GridBagConstraints gbc_txtAlmacen = new GridBagConstraints();
			gbc_txtAlmacen.insets = new Insets(5, 5, 5, 5);
			gbc_txtAlmacen.fill = GridBagConstraints.WEST;
			gbc_txtAlmacen.gridx = 1;
			gbc_txtAlmacen.gridy = 3;
			pnlCampos.add(getTxtAlmacen(), gbc_txtAlmacen);
			GridBagConstraints gbc_lblFechaSolicitado = new GridBagConstraints();
			gbc_lblFechaSolicitado.anchor = GridBagConstraints.EAST;
			gbc_lblFechaSolicitado.insets = new Insets(5,5,5,5);
			gbc_lblFechaSolicitado.gridx = 0;
			gbc_lblFechaSolicitado.gridy = 4;
			pnlCampos.add(getLblFechaSolicitado(), gbc_lblFechaSolicitado);
			GridBagConstraints gbc_txtFechaSolicitud = new GridBagConstraints();
			gbc_txtFechaSolicitud.anchor = GridBagConstraints.WEST;
			gbc_txtFechaSolicitud.insets = new Insets(5, 5, 5, 5);
			gbc_txtFechaSolicitud.gridx = 1;
			gbc_txtFechaSolicitud.gridy = 4;
			pnlCampos.add(getTxtFechaSolicitud(), gbc_txtFechaSolicitud);
			GridBagConstraints gbc_lblFechaCompromiso = new GridBagConstraints();
			gbc_lblFechaCompromiso.anchor = GridBagConstraints.EAST;
			gbc_lblFechaCompromiso.insets = new Insets(5,5,5,5);
			gbc_lblFechaCompromiso.gridx = 0;
			gbc_lblFechaCompromiso.gridy = 5;
			pnlCampos.add(getLblFechaCompromiso(), gbc_lblFechaCompromiso);
			GridBagConstraints gbc_txtFechaCompromiso = new GridBagConstraints();
			gbc_txtFechaCompromiso.anchor = GridBagConstraints.WEST;
			gbc_txtFechaCompromiso.insets = new Insets(5, 5, 5, 5);
			gbc_txtFechaCompromiso.gridx = 1;
			gbc_txtFechaCompromiso.gridy = 5;
			pnlCampos.add(getTxtFechaCompromiso(), gbc_txtFechaCompromiso);
			GridBagConstraints gbc_lblEstatus = new GridBagConstraints();
			gbc_lblEstatus.anchor = GridBagConstraints.EAST;
			gbc_lblEstatus.insets = new Insets(5, 5, 5, 5);
			gbc_lblEstatus.gridx = 0;
			gbc_lblEstatus.gridy = 6;
			pnlCampos.add(getLblEstatus(), gbc_lblEstatus);
		
			pnlCampos.setBorder(BorderFactory.createEtchedBorder());
			GridBagConstraints gbc_txtStatus = new GridBagConstraints();
			gbc_txtStatus.insets = new Insets(5, 5, 5, 5);
			gbc_txtStatus.fill = GridBagConstraints.WEST;
			gbc_txtStatus.gridx = 1;
			gbc_txtStatus.gridy = 6;
			pnlCampos.add(getTxtStatus(), gbc_txtStatus);
		}
		return pnlCampos;
	}
	private JLabel getLblPedido() {
		if (lblPedido == null) {
			lblPedido = new JLabel("Pedido:");
		}
		return lblPedido;
	}
	
	private JTextField getTxtPedido()
	{
		if (txtPedido == null) 
		{
			txtPedido = new JTextField();
			txtPedido.setMinimumSize(new Dimension(300,22));
			txtPedido.setMaximumSize(new Dimension(300,22));
			txtPedido.setPreferredSize(new Dimension(300,22));
			txtPedido.setEditable(false);
			txtPedido.setText("100002026");
		}
		return txtPedido;
	}
	private JLabel getLblProducto() {
		if (lblProducto == null) {
			lblProducto = new JLabel("Codigo de Producto");
		}
		return lblProducto;
	}
	private JTextField getTxtCodigoProducto() 
	{
		if (txtCodigoProducto == null) 
		{
			txtCodigoProducto = new JTextField();
			txtCodigoProducto.setMinimumSize(new Dimension(300,22));
			txtCodigoProducto.setMaximumSize(new Dimension(300,22));
			txtCodigoProducto.setPreferredSize(new Dimension(300,22));
			txtCodigoProducto.setEditable(false);
			txtCodigoProducto.setText("SMERI8I");
		}
		return txtCodigoProducto;
	}
	private JLabel getLblAlmacen() {
		if (lblAlmacen == null) {
			lblAlmacen = new JLabel("Almacen:");
		}
		return lblAlmacen;
	}
	
	private JTextField getTxtAlmacen() 
	{
		if (txtAlmacen == null)
		{
			txtAlmacen = new JTextField();
			txtAlmacen.setMinimumSize(new Dimension(300,22));
			txtAlmacen.setMaximumSize(new Dimension(300,22));
			txtAlmacen.setPreferredSize(new Dimension(300,22));
			txtAlmacen.setEditable(false);
			txtAlmacen.setText("LEON");
		}
		return txtAlmacen;
	}
	private JLabel getLblFechaSolicitado() {
		if (lblFechaSolicitado == null) {
			lblFechaSolicitado = new JLabel("Fecha de Solicitud:");
		}
		return lblFechaSolicitado;
	}
	
	private JTextField getTxtFechaSolicitud() 
	{
		if (txtFechaSolicitud == null) 
		{
			txtFechaSolicitud = new JTextField();
			txtFechaSolicitud.setEditable(false);
			txtFechaSolicitud.setMinimumSize(new Dimension(150,22));
			txtFechaSolicitud.setMaximumSize(new Dimension(150,22));
			txtFechaSolicitud.setPreferredSize(new Dimension(150,22));
			txtFechaSolicitud.setEditable(false);
			txtFechaSolicitud.setText("21-04-2026 14:00");
		}
		return txtFechaSolicitud;
	}
	
	private JLabel getLblFechaCompromiso() {
		if (lblFechaCompromiso == null) {
			lblFechaCompromiso = new JLabel("Fecha compromiso:");
		}
		return lblFechaCompromiso;
	}
	
	private JTextField getTxtFechaCompromiso() 
	{
		if (txtFechaCompromiso == null)
		{
			txtFechaCompromiso = new JTextField();
			txtFechaCompromiso.setMinimumSize(new Dimension(150,22));
			txtFechaCompromiso.setMaximumSize(new Dimension(150,22));
			txtFechaCompromiso.setPreferredSize(new Dimension(150,22));
			txtFechaCompromiso.setEditable(false);
			txtFechaCompromiso.setText("21-04-2026 14:00");
		}
		return txtFechaCompromiso;
	}
	private JLabel getLblEstatus() {
		if (lblEstatus == null) {
			lblEstatus = new JLabel("Estatus de avance:");
		}
		return lblEstatus;
	}
	private JTextField getTxtStatus() {
		if (txtStatus == null) {
			txtStatus = new JTextField();
			txtStatus.setMinimumSize(new Dimension(300,22));
			txtStatus.setMaximumSize(new Dimension(300,22));
			txtStatus.setPreferredSize(new Dimension(300,22));
			txtStatus.setEditable(false);
			txtStatus.setText("EN PROCESO");
		}
		return txtStatus;
	}
	private JScrollPane getSpTabla() {
		if (spTabla == null) {
			spTabla = new JScrollPane();
			spTabla.setViewportView(getTblDatos());
		}
		return spTabla;
	}
	private JTable getTblDatos()
	{
		if (tblDatos == null) 
		{
			tblDatos = new JTable();
			
			String columns[] = {"AREA MEC", "STATUS", "NOMBRE DE RESPONSABLE DE CONFIRMACION", "FECHA DE CONFIRMACION"};
		
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(columns);
			
			Vector reng = new Vector();
			reng.add("LIJA");
			reng.add("TERMINADO");
			reng.add("ENRIQUE VALENCIA");
			reng.add("23-04-2025 10:00");
			
			Vector reng2 = new Vector();
			reng2.add("HERRERIA");
			reng2.add("TERMINADO");
			reng2.add("FRANCISCO PEREZ ");
			reng2.add("23-04-2025 11:00");
			
			Vector reng3 = new Vector();
			reng3.add("PINTURA");
			reng3.add("EN PROCESO");
			reng3.add("");
			reng3.add("");
			
			Vector reng4 = new Vector();
			reng4.add("ENSAMBLE");
			reng4.add("EN PROCESO");
			reng4.add("");
			reng4.add("");
				
			dtm.addRow(reng);
			dtm.addRow(reng2);
			dtm.addRow(reng3);
			dtm.addRow(reng4);
			
			tblDatos.setModel(dtm);
			
		}
		return tblDatos;
	}
	private JLabel getLblNumeroSerie() {
		if (lblNumeroSerie == null) {
			lblNumeroSerie = new JLabel("Numero de Serie:");
		}
		return lblNumeroSerie;
	}
	private JTextField getTxtNumeroSerie() 
	{
		if (txtNumeroSerie == null) 
		{
			txtNumeroSerie = new JTextField();
			txtNumeroSerie.setMinimumSize(new Dimension(300,22));
			txtNumeroSerie.setMaximumSize(new Dimension(300,22));
			txtNumeroSerie.setPreferredSize(new Dimension(300,22));
			txtNumeroSerie.setEditable(false);
			txtNumeroSerie.setText("MEC-2604-00001");
		}
		return txtNumeroSerie;
	}
}
