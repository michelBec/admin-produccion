package org.neo.admin.gui.administracion.paneles;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Vector;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class PnlPedidosConsulta extends JPanel
{
	public PnlPedidosConsulta() {
		initialize();
		iniciaDatosPantalla();
	}
	private void iniciaDatosPantalla()
	{
//		String cols[] = {"NUMERO DE PEDIDO", "CLIENTE", "FECHA COMPROMISO", "FECHA ENTREGA", "STATUS"};
		
		DefaultTableModel dtm = (DefaultTableModel) getTblDatos().getModel();
		
		Vector<Object> v1 = new Vector<Object>();
		v1.add("1000002026");
		v1.add("AUTOBUSES LA PIEDAD SA DE CV");
		v1.add("17-04-2026 18:00");
		v1.add("18-04-2026 18:00");
		v1.add("ENTREDADO");
		
		Vector<Object> v2 = new Vector<Object>();
		v2.add("2000002026");
		v2.add("AUTOBUSES LA PIEDAD SA DE CV");
		v2.add("17-04-2026 18:00");
		v2.add("18-04-2026 18:00");
		v2.add("PENDIENTE");
		
		Vector<Object> v3= new Vector<Object>();
		v3.add("3000002026");
		v3.add("AUTOBUSES ALAS DE ORO SA DE CV");
		v3.add("17-04-2026 18:00");
		v3.add("18-04-2026 18:00");
		v3.add("ENTREDADO");
		
		dtm.addRow(v1);
		dtm.addRow(v2);
		dtm.addRow(v3);
		
		getTblDatos().setModel(dtm);
	}
	
	private void initialize() 
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		setLayout(gridBagLayout);
		
		GridBagConstraints gbc_pnlCampos = new GridBagConstraints();
		gbc_pnlCampos.insets = new Insets(5, 5, 5, 5);
		gbc_pnlCampos.fill = GridBagConstraints.HORIZONTAL;
		gbc_pnlCampos.gridx = 0;
		gbc_pnlCampos.gridy = 0;
		add(getPnlCampos(), gbc_pnlCampos);
		
		GridBagConstraints gbc_spTabla = new GridBagConstraints();
		gbc_spTabla.fill = GridBagConstraints.BOTH;
		gbc_spTabla.insets = new Insets(5, 5, 5, 5);
		gbc_spTabla.gridx = 0;
		gbc_spTabla.gridy = 1;
		gbc_spTabla.weightx = 1;
		gbc_spTabla.weighty = 1;
		
		add(getSpTabla(), gbc_spTabla);
	}
	private static final long serialVersionUID = 1L;
	private JPanel pnlCampos;
	private JScrollPane spTabla;
	private JLabel lblNumeroPedido;
	private JTextField txtNumPedido;
	private JLabel lblCliente;
	private JComboBox cboCliente;
	private JTable tblDatos;
	private JRadioButton rbNumPedido;
	private JRadioButton rbCliente;
	private JLabel lblCodigoProducto;
	private JTextField txtCodigoProducto;
	private JRadioButton rbCodigoProducto;
	private JLabel lblTodo;
	private JRadioButton rbTodo;

	private JPanel getPnlCampos() 
	{
		if (pnlCampos == null) 
		{
			pnlCampos = new JPanel();
			GridBagLayout gbl_pnlCampos = new GridBagLayout();
			pnlCampos.setLayout(gbl_pnlCampos);
			GridBagConstraints gbc_lblNumeroPedido = new GridBagConstraints();
			gbc_lblNumeroPedido.insets = new Insets(5,5,5,5);
			gbc_lblNumeroPedido.anchor = GridBagConstraints.EAST;
			gbc_lblNumeroPedido.gridx = 0;
			gbc_lblNumeroPedido.gridy = 0;
			pnlCampos.add(getLblNumeroPedido(), gbc_lblNumeroPedido);
			GridBagConstraints gbc_txtNumPedido = new GridBagConstraints();
			gbc_txtNumPedido.insets = new Insets(5,5,5,5);
			gbc_txtNumPedido.anchor = GridBagConstraints.WEST;
			gbc_txtNumPedido.gridx = 1;
			gbc_txtNumPedido.gridy = 0;
			pnlCampos.add(getTxtNumPedido(), gbc_txtNumPedido);
			GridBagConstraints gbc_rbNumPedido = new GridBagConstraints();
			gbc_rbNumPedido.insets = new Insets(5, 5, 5, 5);
			gbc_rbNumPedido.gridx = 2;
			gbc_rbNumPedido.gridy = 0;
			pnlCampos.add(getRbNumPedido(), gbc_rbNumPedido);
			GridBagConstraints gbc_lblCliente = new GridBagConstraints();
			gbc_lblCliente.anchor = GridBagConstraints.EAST;
			gbc_lblCliente.insets = new Insets(5, 5, 5, 5);
			gbc_lblCliente.gridx = 0;
			gbc_lblCliente.gridy = 1;
			pnlCampos.add(getLblCliente(), gbc_lblCliente);
			GridBagConstraints gbc_cboCliente = new GridBagConstraints();
			gbc_cboCliente.anchor = GridBagConstraints.WEST;
			gbc_cboCliente.gridx = 1;
			gbc_cboCliente.gridy = 1;
			gbc_cboCliente.insets = new Insets(5, 5, 5, 5);
			pnlCampos.add(getCboCliente(), gbc_cboCliente);
			GridBagConstraints gbc_rbCliente = new GridBagConstraints();
			gbc_rbCliente.insets = new Insets(5, 5, 5, 0);
			gbc_rbCliente.gridx = 2;
			gbc_rbCliente.gridy = 1;
			pnlCampos.add(getRbCliente(), gbc_rbCliente);
			GridBagConstraints gbc_lblCodigoProducto = new GridBagConstraints();
			gbc_lblCodigoProducto.anchor = GridBagConstraints.EAST;
			gbc_lblCodigoProducto.insets = new Insets(5, 5, 5, 5);
			gbc_lblCodigoProducto.gridx = 0;
			gbc_lblCodigoProducto.gridy = 2;
			pnlCampos.add(getLblCodigoProducto(), gbc_lblCodigoProducto);
			
			GridBagConstraints gbc_txtCodigoProducto = new GridBagConstraints();
			gbc_txtCodigoProducto.insets = new Insets(5, 5, 5, 5);
			gbc_txtCodigoProducto.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtCodigoProducto.gridx = 1;
			gbc_txtCodigoProducto.gridy = 2;
			pnlCampos.add(getTxtCodigoProducto(), gbc_txtCodigoProducto);
			
			GridBagConstraints gbc_rbCodigoProducto = new GridBagConstraints();
			gbc_rbCodigoProducto.insets = new Insets(5, 5, 5, 5);
			gbc_rbCodigoProducto.gridx = 2;
			gbc_rbCodigoProducto.gridy = 2;
			pnlCampos.add(getRbCodigoProducto(), gbc_rbCodigoProducto);
			GridBagConstraints gbc_lblTodo = new GridBagConstraints();
			gbc_lblTodo.anchor = GridBagConstraints.EAST;
			gbc_lblTodo.insets = new Insets(5, 5, 5, 5);
			gbc_lblTodo.gridx = 0;
			gbc_lblTodo.gridy = 3;
			pnlCampos.add(getLblTodo(), gbc_lblTodo);
			GridBagConstraints gbc_rbTodo = new GridBagConstraints();
			gbc_rbTodo.gridx = 2;
			gbc_rbTodo.gridy = 3;
			gbc_rbTodo.insets = new Insets(5, 5, 5, 5);
			pnlCampos.add(getRbTodo(), gbc_rbTodo);
		}
		return pnlCampos;
	}
	private JScrollPane getSpTabla() {
		if (spTabla == null) {
			spTabla = new JScrollPane();
			spTabla.setViewportView(getTblDatos());
		}
		return spTabla;
	}
	private JLabel getLblNumeroPedido() {
		if (lblNumeroPedido == null) {
			lblNumeroPedido = new JLabel("Numero de pedido");
		}
		return lblNumeroPedido;
	}
	private JTextField getTxtNumPedido() 
	{
		if (txtNumPedido == null)
		{
			txtNumPedido = new JTextField();
			txtNumPedido.setMinimumSize(new Dimension(300,22));
			txtNumPedido.setMaximumSize(new Dimension(300,22));
			txtNumPedido.setPreferredSize(new Dimension(300,22));
		}
		return txtNumPedido;
	}
	private JLabel getLblCliente() {
		if (lblCliente == null) {
			lblCliente = new JLabel("Cliente");
		}
		return lblCliente;
	}
	
	private JComboBox getCboCliente() 
	{
		if (cboCliente == null) 
		{
			cboCliente = new JComboBox();
			cboCliente.setMinimumSize(new Dimension(300,22));
			cboCliente.setMaximumSize(new Dimension(300,22));
			cboCliente.setPreferredSize(new Dimension(300,22));
			
			cboCliente.addItem("Seleccione un cliente");
			cboCliente.addItem("AUTOBUSES LA PIEDAD   SA DE CV");
			cboCliente.addItem("FUTURA  SA DE CV");
			cboCliente.addItem("OMNIBUS DE MEXICO SA DE CV");
			cboCliente.addItem("AUTOBUSES ALAS DE ORO  SA DE CV");
			cboCliente.addItem("AUTOBUSES DE ORIENTE  SA DE CV");
		}
		return cboCliente;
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
					return false;
				}
			};
			
			String cols[] = {"NUMERO DE PEDIDO", "CLIENTE", "FECHA COMPROMISO", "FECHA ENTREGA", "STATUS"};
			
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(cols);
			
			tblDatos.setModel(dtm);
			
			tblDatos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("NUMERO DE PEDIDO")).setPreferredWidth(150);
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("NUMERO DE PEDIDO")).setPreferredWidth(150);
			
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("CLIENTE")).setPreferredWidth(150);
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("CLIENTE")).setPreferredWidth(150);
			
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("FECHA COMPROMISO")).setPreferredWidth(150);
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("FECHA COMPROMISO")).setPreferredWidth(150);
			
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("FECHA ENTREGA")).setPreferredWidth(150);
			tblDatos.getColumnModel().getColumn(tblDatos.getColumnModel().getColumnIndex("FECHA ENTREGA")).setPreferredWidth(150);
			
			
		}
		return tblDatos;
	}
	private JRadioButton getRbNumPedido() {
		if (rbNumPedido == null) {
			rbNumPedido = new JRadioButton("");
		}
		return rbNumPedido;
	}
	private JRadioButton getRbCliente() {
		if (rbCliente == null) {
			rbCliente = new JRadioButton("");
		}
		return rbCliente;
	}
	private JLabel getLblCodigoProducto() {
		if (lblCodigoProducto == null) {
			lblCodigoProducto = new JLabel("Codigo de producto: ");
		}
		return lblCodigoProducto;
	}
	private JTextField getTxtCodigoProducto() {
		if (txtCodigoProducto == null) {
			txtCodigoProducto = new JTextField();
			txtCodigoProducto.setMinimumSize(new Dimension(300,22));
			txtCodigoProducto.setMaximumSize(new Dimension(300,22));
			txtCodigoProducto.setPreferredSize(new Dimension(300,22));
		}
		return txtCodigoProducto;
	}
	private JRadioButton getRbCodigoProducto() {
		if (rbCodigoProducto == null) {
			rbCodigoProducto = new JRadioButton("");
		}
		return rbCodigoProducto;
	}
	private JLabel getLblTodo() {
		if (lblTodo == null) {
			lblTodo = new JLabel("Sin filtro:");
		}
		return lblTodo;
	}
	private JRadioButton getRbTodo() {
		if (rbTodo == null) {
			rbTodo = new JRadioButton("");
		}
		return rbTodo;
	}
}
