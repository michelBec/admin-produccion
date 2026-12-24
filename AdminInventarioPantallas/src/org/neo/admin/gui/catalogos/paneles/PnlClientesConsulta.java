package org.neo.admin.gui.catalogos.paneles;

import javax.swing.JPanel;
import java.awt.GridBagLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import javax.swing.JScrollPane;
import java.awt.Insets;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;

public class PnlClientesConsulta extends JPanel
{
	private static final long serialVersionUID = 1L;
	private JPanel pnlBotones;
	private JScrollPane spTabla;
	private JLabel lblNumeroCliente;
	private JTextField txtCodigoCliente;
	private JLabel lblRfc;
	private JTextField txtRFC;
	private JLabel lblNombre;
	private JTextField txtNombre;
	private JTable tblDatos;
	public PnlClientesConsulta() {
		initialize();
	}
	private void initialize() 
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		setLayout(gridBagLayout);
		GridBagConstraints gbc_pnlBotones = new GridBagConstraints();
		gbc_pnlBotones.insets = new Insets(5,5,5,5);
		gbc_pnlBotones.fill = GridBagConstraints.HORIZONTAL;
		gbc_pnlBotones.gridx = 0;
		gbc_pnlBotones.gridy = 0;
		add(getPnlBotones(), gbc_pnlBotones);
		GridBagConstraints gbc_spTabla = new GridBagConstraints();
		gbc_spTabla.fill = GridBagConstraints.BOTH;
		gbc_spTabla.gridx = 0;
		gbc_spTabla.gridy = 1;
		gbc_spTabla.weightx = 1;
		gbc_spTabla.weighty = 1;
		add(getSpTabla(), gbc_spTabla);
	}
	
	private JPanel getPnlBotones() 
	{
		if (pnlBotones == null) 
		{
			pnlBotones = new JPanel();
			GridBagLayout gbl_pnlBotones = new GridBagLayout();
			pnlBotones.setLayout(gbl_pnlBotones);
			GridBagConstraints gbc_lblNumeroCliente = new GridBagConstraints();
			gbc_lblNumeroCliente.insets = new Insets(5,5,5,5);
			gbc_lblNumeroCliente.anchor = GridBagConstraints.EAST;
			gbc_lblNumeroCliente.gridx = 0;
			gbc_lblNumeroCliente.gridy = 0;
			pnlBotones.add(getLblNumeroCliente(), gbc_lblNumeroCliente);
			GridBagConstraints gbc_txtCodigoCliente = new GridBagConstraints();
			gbc_txtCodigoCliente.insets = new Insets(5,5,5,5);
			gbc_txtCodigoCliente.fill = GridBagConstraints.WEST;
			gbc_txtCodigoCliente.gridx = 1;
			gbc_txtCodigoCliente.gridy = 0;
			pnlBotones.add(getTxtCodigoCliente(), gbc_txtCodigoCliente);
			GridBagConstraints gbc_lblRfc = new GridBagConstraints();
			gbc_lblRfc.anchor = GridBagConstraints.EAST;
			gbc_lblRfc.insets = new Insets(5,5,5,5);
			gbc_lblRfc.gridx = 0;
			gbc_lblRfc.gridy = 1;
			pnlBotones.add(getLblRfc(), gbc_lblRfc);
			GridBagConstraints gbc_txtRFC = new GridBagConstraints();
			gbc_txtRFC.insets = new Insets(5,5,5,5);
			gbc_txtRFC.fill = GridBagConstraints.WEST;
			gbc_txtRFC.gridx = 1;
			gbc_txtRFC.gridy = 1;
			pnlBotones.add(getTxtRFC(), gbc_txtRFC);
			GridBagConstraints gbc_lblNombre = new GridBagConstraints();
			gbc_lblNombre.anchor = GridBagConstraints.EAST;
			gbc_lblNombre.insets = new Insets(5,5,5,5);
			gbc_lblNombre.gridx = 0;
			gbc_lblNombre.gridy = 2;
			pnlBotones.add(getLblNombre(), gbc_lblNombre);
			GridBagConstraints gbc_txtNombre = new GridBagConstraints();
			gbc_txtNombre.fill = GridBagConstraints.WEST;
			gbc_txtNombre.gridx = 1;
			gbc_txtNombre.gridy = 2;
			pnlBotones.add(getTxtNombre(), gbc_txtNombre);
		}
		return pnlBotones;
	}
	private JScrollPane getSpTabla() {
		if (spTabla == null) {
			spTabla = new JScrollPane();
			spTabla.setViewportView(getTblDatos());
		}
		return spTabla;
	}
	private JLabel getLblNumeroCliente() {
		if (lblNumeroCliente == null) {
			lblNumeroCliente = new JLabel("Codigo:");
		}
		return lblNumeroCliente;
	}
	private JTextField getTxtCodigoCliente() 
	{
		if (txtCodigoCliente == null) 
		{
			txtCodigoCliente = new JTextField();
			txtCodigoCliente.setMinimumSize(new Dimension(350,22));
			txtCodigoCliente.setMaximumSize(new Dimension(350,22));
			txtCodigoCliente.setPreferredSize(new Dimension(350,22));
		}
		return txtCodigoCliente;
	}
	
	private JLabel getLblRfc() {
		if (lblRfc == null) {
			lblRfc = new JLabel("RFC:");
		}
		return lblRfc;
	}
	private JTextField getTxtRFC() {
		if (txtRFC == null) {
			txtRFC = new JTextField();
			txtRFC.setMinimumSize(new Dimension(350,22));
			txtRFC.setMaximumSize(new Dimension(350,22));
			txtRFC.setPreferredSize(new Dimension(350,22));
		}
		return txtRFC;
	}
	private JLabel getLblNombre() {
		if (lblNombre == null) {
			lblNombre = new JLabel("Nombre:");
		}
		return lblNombre;
	}
	private JTextField getTxtNombre() {
		if (txtNombre == null) {
			txtNombre = new JTextField();
			txtNombre.setMinimumSize(new Dimension(350,22));
			txtNombre.setMaximumSize(new Dimension(350,22));
			txtNombre.setPreferredSize(new Dimension(350,22));
		}
		return txtNombre;
	}
	private JTable getTblDatos() 
	{
		if (tblDatos == null)
		{
			tblDatos = new JTable();
			
			String columns[] = {"CODIGO DE CLIENTE","NOMBRE DE CLEINTE", "RFC", "DIRECCION","TELEFONO 1", "TELEFONO 2"};
		
			DefaultTableModel dtm = new DefaultTableModel();
			dtm.setColumnIdentifiers(columns);
			
			tblDatos.setModel(dtm);
			
		}
		return tblDatos;
	}
	public void eventoNuevo() {
		// TODO Auto-generated method stub
		
	}
}
