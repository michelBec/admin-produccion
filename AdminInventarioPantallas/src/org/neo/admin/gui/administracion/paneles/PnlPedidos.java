package org.neo.admin.gui.administracion.paneles;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import org.neo.admin.gui.administracion.DlgPedidoProducto;

public class PnlPedidos extends JPanel
{
	private static final long serialVersionUID = 1L;
	private JLabel lblFecha;
	private JTextField txtFechaPedido;
	private JLabel lblCliente;
	private JComboBox cboCliente;
	private JLabel lblRFC;
	private JTextField txtRFC;
	private JPanel pnlCliente;
	private JLabel lblPedido;
	private JTextField txtNumPedido;
	private JScrollPane pnlProducto;
	private JPanel pnlProductoBotones;
	private JTable tblDatos;
	private JButton cmdAgregar;
	private JButton cmdQuitar;
	private JButton cmdCliente;
	private JLabel lblFechaCompromiso;
	private JTextField txtFechaCompromiso;
	
	public PnlPedidos() 
	{
		initialize();
		iniciaDatos();
	}
	
	private void iniciaDatos() 
	{
		 //{"CODIGO DE PRODUCTO", "DESCRIPCION", "LADO", "CANTIDAD", "HERRERIA", "LIJA", "PINTURA", "ENSAMBLE", };
		
		DefaultTableModel dtm = (DefaultTableModel) getTblDatos().getModel();
		
		Vector<Object> v1 = new Vector<Object>();
		v1.add("SMERI8I");
		v1.add("ESPEJO RETROVISOR I8 CON CONECTOR MERCEDES IZQUIERDO REMANUFACTURADO");
		v1.add("IZQUIERDO");
		v1.add(8);
		v1.add("SI");
		v1.add("SI");
		v1.add("SI");
		v1.add("SI");
		v1.add("SI");
		
		Vector<Object> v2 = new Vector<Object>();
		v2.add("SMERI8D");
		v2.add("ESPEJO RETROVISOR I8 CON CONECTOR MERCEDES DERECHO REMANUFACTURADO");
		v2.add("DERECHO");
		v2.add(5);
		v2.add("SI");
		v2.add("SI");
		v2.add("SI");
		v2.add("SI");
		v2.add("NO");
		
		dtm.addRow(v1);
		dtm.addRow(v2);
		
		getTblDatos().setModel(dtm);
	}

	private void initialize()
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		setLayout(gridBagLayout);
		
		GridBagConstraints gbc_pnlCliente = new GridBagConstraints();
		gbc_pnlCliente.gridwidth = 4;
		gbc_pnlCliente.insets = new Insets(5, 5, 5, 0);
		gbc_pnlCliente.fill = GridBagConstraints.HORIZONTAL;
		gbc_pnlCliente.gridx = 0;
		gbc_pnlCliente.gridy = 0;
		add(getPnlCliente(), gbc_pnlCliente);
		
		GridBagConstraints gbc_pnlProductoBotones = new GridBagConstraints();
		gbc_pnlProductoBotones.insets = new Insets(5, 5, 0, 5);
		gbc_pnlProductoBotones.fill = GridBagConstraints.VERTICAL;
		gbc_pnlProductoBotones.gridx = 0;
		gbc_pnlProductoBotones.gridy = 2;
		add(getPnlProductoBotones(), gbc_pnlProductoBotones);
		
		GridBagConstraints gbc_pnlProducto = new GridBagConstraints();
		gbc_pnlProducto.fill = GridBagConstraints.BOTH;
		gbc_pnlProducto.insets = new Insets(5, 5, 0, 0);
		gbc_pnlProducto.gridx = 3;
		gbc_pnlProducto.gridy = 2;
		gbc_pnlProducto.weightx = 1;
		gbc_pnlProducto.weighty = 1;
		
		add(getPnlProducto(), gbc_pnlProducto);
		
		addListeners();
	}

	private void addListeners() 
	{
		cmdAgregar.addActionListener(new ActionListener() 
		{
			@Override
			public void actionPerformed(ActionEvent e) 
			{
				eventoAgregar();
			}
		});
	}

	private void eventoAgregar() 
	{
		DlgPedidoProducto dlg = new DlgPedidoProducto();
		dlg.setVisible(true);
	}

	private JLabel getLblFecha() 
	{
		if (lblFecha == null) 
		{
			lblFecha = new JLabel("Fecha de Alta de Pedido:");
		}
		return lblFecha;
	}
	
	private JTextField getTxtFechaPedido()
	{
		if (txtFechaPedido == null) {
			txtFechaPedido = new JTextField();
			txtFechaPedido.setMinimumSize(new Dimension(140,22));
			txtFechaPedido.setMaximumSize(new Dimension(140,22));
			txtFechaPedido.setPreferredSize(new Dimension(140,22));
		}
		return txtFechaPedido;
	}
	
	private JLabel getLblCliente() {
		if (lblCliente == null) {
			lblCliente = new JLabel("Cliente:");
		}
		return lblCliente;
	}
	
	private JComboBox getCboCliente() 
	{
		if (cboCliente == null)
		{
			cboCliente = new JComboBox();
			cboCliente.setMinimumSize(new Dimension(400,22));
			cboCliente.setMaximumSize(new Dimension(400,22));
			cboCliente.setPreferredSize(new Dimension(400,22));
		
			cboCliente.addItem("Seleccione un cliente");
			cboCliente.addItem("AUTOBUSES LA PIEDAD   SA DE CV");
			cboCliente.addItem("FUTURA  SA DE CV");
			cboCliente.addItem("OMNIBUS DE MEXICO SA DE CV");
			cboCliente.addItem("AUTOBUSES ALAS DE ORO  SA DE CV");
			cboCliente.addItem("AUTOBUSES DE ORIENTE  SA DE CV");
		
		}
		return cboCliente;
	}
	
	private JLabel getLblRFC()
	{
		if (lblRFC == null) 
		{
			lblRFC = new JLabel("RFC:");
		}
		return lblRFC;
	}
	
	private JTextField getTxtRFC()
	{
		if (txtRFC == null) 
		{
			txtRFC = new JTextField();
			txtRFC.setMinimumSize(new Dimension(400,22));
			txtRFC.setMaximumSize(new Dimension(400,22));
			txtRFC.setPreferredSize(new Dimension(400,22));
		}
		return txtRFC;
	}
	private JPanel getPnlCliente() 
	{
		if (pnlCliente == null) 
		{
			pnlCliente = new JPanel();
			GridBagLayout gbl_pnlCliente = new GridBagLayout();
			pnlCliente.setLayout(gbl_pnlCliente);
			GridBagConstraints gbc_lblFecha = new GridBagConstraints();
			gbc_lblFecha.anchor = GridBagConstraints.EAST;
			gbc_lblFecha.insets = new Insets(5,5,5,5);
			gbc_lblFecha.gridx = 0;
			gbc_lblFecha.gridy = 0;
			pnlCliente.add(getLblFecha(), gbc_lblFecha);
			GridBagConstraints gbc_txtFechaPedido = new GridBagConstraints();
			gbc_txtFechaPedido.anchor = GridBagConstraints.WEST;
			gbc_txtFechaPedido.insets = new Insets(5,5,5,5);
			gbc_txtFechaPedido.gridx = 1;
			gbc_txtFechaPedido.gridy = 0;
			pnlCliente.add(getTxtFechaPedido(), gbc_txtFechaPedido);
			GridBagConstraints gbc_lblPedido = new GridBagConstraints();
			gbc_lblPedido.anchor = GridBagConstraints.EAST;
			gbc_lblPedido.insets = new Insets(5,5,5,5);
			gbc_lblPedido.gridx = 0;
			gbc_lblPedido.gridy = 1;
			pnlCliente.add(getLblPedido(), gbc_lblPedido);
			GridBagConstraints gbc_txtNumPedido = new GridBagConstraints();
			gbc_txtNumPedido.anchor = GridBagConstraints.WEST;
			gbc_txtNumPedido.insets = new Insets(5,5,5,5);
			gbc_txtNumPedido.gridx = 1;
			gbc_txtNumPedido.gridy = 1;
			pnlCliente.add(getTxtNumPedido(), gbc_txtNumPedido);
			GridBagConstraints gbc_lblCliente = new GridBagConstraints();
			gbc_lblCliente.anchor = GridBagConstraints.EAST;
			gbc_lblCliente.insets = new Insets(5,5,5,5);
			gbc_lblCliente.gridx = 0;
			gbc_lblCliente.gridy = 2;
			pnlCliente.add(getLblCliente(), gbc_lblCliente);
			GridBagConstraints gbc_cboCliente = new GridBagConstraints();
			gbc_cboCliente.anchor = GridBagConstraints.WEST;
			gbc_cboCliente.insets = new Insets(5,5,5,5);
			gbc_cboCliente.gridx = 1;
			gbc_cboCliente.gridy = 2;
			pnlCliente.add(getCboCliente(), gbc_cboCliente);
			GridBagConstraints gbc_cmdCliente = new GridBagConstraints();
			gbc_cmdCliente.anchor = GridBagConstraints.EAST;
			gbc_cmdCliente.insets = new Insets(5,5,5,5);
			gbc_cmdCliente.gridx = 2;
			gbc_cmdCliente.gridy = 2;
			pnlCliente.add(getCmdCliente(), gbc_cmdCliente);
			GridBagConstraints gbc_lblRFC = new GridBagConstraints();
			gbc_lblRFC.anchor = GridBagConstraints.EAST;
			gbc_lblRFC.insets = new Insets(5, 5, 5, 5);
			gbc_lblRFC.gridx = 0;
			gbc_lblRFC.gridy = 3;
			pnlCliente.add(getLblRFC(), gbc_lblRFC);
			GridBagConstraints gbc_txtRFC = new GridBagConstraints();
			gbc_txtRFC.anchor = GridBagConstraints.WEST;
			gbc_txtRFC.insets = new Insets(5, 5, 5, 5);
			gbc_txtRFC.gridx = 1;
			gbc_txtRFC.gridy = 3;
			pnlCliente.add(getTxtRFC(), gbc_txtRFC);
			
			GridBagConstraints gbc_lblFechaCompromiso = new GridBagConstraints();
			gbc_lblFechaCompromiso.anchor = GridBagConstraints.EAST;
			gbc_lblFechaCompromiso.insets = new Insets(5,5,5,5);
			gbc_lblFechaCompromiso.gridx = 0;
			gbc_lblFechaCompromiso.gridy = 4;
			pnlCliente.add(getLblFechaCompromiso(), gbc_lblFechaCompromiso);
			GridBagConstraints gbc_txtFechaCompromiso = new GridBagConstraints();
			gbc_txtFechaCompromiso.insets = new Insets(5,5,5,5);
			gbc_txtFechaCompromiso.gridx = 1;
			gbc_txtFechaCompromiso.gridy = 4;
			gbc_txtFechaCompromiso.anchor = GridBagConstraints.WEST;
			pnlCliente.add(getTxtFechaCompromiso(), gbc_txtFechaCompromiso);
		}
		return pnlCliente;
	}
	private JLabel getLblPedido() {
		if (lblPedido == null) {
			lblPedido = new JLabel("Numero de Pedido:");
		}
		return lblPedido;
	}
	private JTextField getTxtNumPedido() {
		if (txtNumPedido == null) {
			txtNumPedido = new JTextField();
			txtNumPedido.setMinimumSize(new Dimension(400,22));
			txtNumPedido.setMaximumSize(new Dimension(400,22));
			txtNumPedido.setPreferredSize(new Dimension(400,22));
		}
		return txtNumPedido;
	}
	private JScrollPane getPnlProducto() {
		if (pnlProducto == null) {
			pnlProducto = new JScrollPane();
			pnlProducto.setViewportView(getTblDatos());
		}
		return pnlProducto;
	}
	private JPanel getPnlProductoBotones() {
		if (pnlProductoBotones == null) {
			pnlProductoBotones = new JPanel();
			GridBagLayout gbl_pnlProductoBotones = new GridBagLayout();
			pnlProductoBotones.setLayout(gbl_pnlProductoBotones);
			GridBagConstraints gbc_cmdAgregar = new GridBagConstraints();
			gbc_cmdAgregar.insets = new Insets(5,5,5,5);
			gbc_cmdAgregar.gridx = 0;
			gbc_cmdAgregar.gridy = 0;
			pnlProductoBotones.add(getCmdAgregar(), gbc_cmdAgregar);
			GridBagConstraints gbc_cmdQuitar = new GridBagConstraints();
			gbc_cmdQuitar.insets = new Insets(5,5,5,5);
			gbc_cmdQuitar.gridx = 0;
			gbc_cmdQuitar.gridy = 1;
			pnlProductoBotones.add(getCmdQuitar(), gbc_cmdQuitar);
		}
		return pnlProductoBotones;
	}
	
	private JTable getTblDatos() 
	{
		if (tblDatos == null) 
		{
			tblDatos = new JTable()
			{
				private static final long serialVersionUID = 1L;
				
				@Override
				public boolean isCellEditable(int row, int column) 
				{
					return false;
				}
			};
			
			String cols[] = {"CODIGO DE PRODUCTO", "DESCRIPCION", "LADO", "CANTIDAD", "HERRERIA", "LIJA", "PINTURA", "ENSAMBLE","EN STOCK"};
			
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(cols);
			
			tblDatos.setModel(dtm);
			
			tblDatos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("CODIGO DE PRODUCTO")).setPreferredWidth(150);
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("CODIGO DE PRODUCTO")).setPreferredWidth(150);
			
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("DESCRIPCION")).setPreferredWidth(500);
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("DESCRIPCION")).setPreferredWidth(500);
			
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("LADO")).setPreferredWidth(100);
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("LADO")).setPreferredWidth(100);
			
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("CANTIDAD")).setPreferredWidth(100);
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("CANTIDAD")).setPreferredWidth(100);
			
			
		}
		return tblDatos;
	}
	private JButton getCmdAgregar() {
		if (cmdAgregar == null) {
			cmdAgregar = new JButton("Agregar");
			cmdAgregar.setToolTipText("Agregar Producto");
		}
		return cmdAgregar;
	}
	private JButton getCmdQuitar() {
		if (cmdQuitar == null) {
			cmdQuitar = new JButton("Quitar");
			cmdQuitar.setToolTipText("Quitar Producto");
		}
		return cmdQuitar;
	}
	private JButton getCmdCliente() {
		if (cmdCliente == null) {
			cmdCliente = new JButton("+");
		}
		return cmdCliente;
	}
	private JLabel getLblFechaCompromiso() {
		if (lblFechaCompromiso == null) {
			lblFechaCompromiso = new JLabel("Fecha Compromiso:");
		}
		return lblFechaCompromiso;
	}
	private JTextField getTxtFechaCompromiso() {
		if (txtFechaCompromiso == null) {
			txtFechaCompromiso = new JTextField();
			txtFechaCompromiso.setMinimumSize(new Dimension(140,22));
			txtFechaCompromiso.setMaximumSize(new Dimension(140,22));
			txtFechaCompromiso.setPreferredSize(new Dimension(140,22));
		}
		return txtFechaCompromiso;
	}
}
