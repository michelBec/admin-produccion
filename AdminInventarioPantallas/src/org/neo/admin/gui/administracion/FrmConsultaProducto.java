package org.neo.admin.gui.administracion;

import javax.swing.JInternalFrame;
import java.awt.GridBagLayout;
import javax.swing.JPanel;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class FrmConsultaProducto extends JInternalFrame
{
	private JPanel pnlCampos;
	private JPanel pnlTabla;
	private JLabel lblNewLabel;
	private JTextField txtCodigo;
	private JButton cmdBuscar;
	private JScrollPane scrollPane;
	private JTable tblDatos;
	
	public FrmConsultaProducto() {
		initialize();
	}
	
	private void initialize() {
		GridBagLayout gridBagLayout = new GridBagLayout();
		getContentPane().setLayout(gridBagLayout);
		GridBagConstraints gbc_pnlCampos = new GridBagConstraints();
		gbc_pnlCampos.insets = new Insets(0, 0, 5, 0);
		gbc_pnlCampos.fill = GridBagConstraints.HORIZONTAL;
		gbc_pnlCampos.gridx = 0;
		gbc_pnlCampos.gridy = 0;
		getContentPane().add(getPnlCampos(), gbc_pnlCampos);
		GridBagConstraints gbc_pnlTabla = new GridBagConstraints();
		gbc_pnlTabla.fill = GridBagConstraints.BOTH;
		gbc_pnlTabla.gridx = 0;
		gbc_pnlTabla.gridy = 1;
		gbc_pnlTabla.weightx = 1;
		gbc_pnlTabla.weighty = 1;
		
		getContentPane().add(getPnlTabla(), gbc_pnlTabla);
		
		setTitle("CONSULTAR PRODUCTO");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setClosable(true);
		setMaximizable(true);
		setIconifiable(true);
		setSize(new Dimension(900,600));
		
		addListeners();
		
		ImageIcon icono = new ImageIcon(getClass().getResource("../recursos/iCONO16.png"));
	    this.setFrameIcon(icono);
	}

	private void addListeners() 
	{
		cmdBuscar.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				buscarAction();
			}
		});
	}

	protected void buscarAction() 
	{
		DefaultTableModel  mdl = (DefaultTableModel) tblDatos.getModel();
		
		for (int i = 0; i < 50; i++) {
			Vector reng = new Vector();
			reng.add("NUEVO");
			reng.add("SMECAY600RI");
			reng.add("ESPEJO RETROVISOR TIPO AYATS IZQUIERDO REMANUFACTURADO");
			reng.add("AYATS");
			reng.add("IZQUIERDO");
			reng.add("EN PLANTA");
			
			mdl.addRow(reng);
		}
		
		tblDatos.setModel(mdl);
	}

	private JPanel getPnlCampos() {
		if (pnlCampos == null) {
			pnlCampos = new JPanel();
			GridBagLayout gbl_pnlCampos = new GridBagLayout();
			pnlCampos.setLayout(gbl_pnlCampos);
			GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
			gbc_lblNewLabel.insets = new Insets(0, 0, 5, 5);
			gbc_lblNewLabel.anchor = GridBagConstraints.EAST;
			gbc_lblNewLabel.gridx = 0;
			gbc_lblNewLabel.gridy = 0;
			pnlCampos.add(getLblNewLabel(), gbc_lblNewLabel);
			GridBagConstraints gbc_txtCodigo = new GridBagConstraints();
			gbc_txtCodigo.insets = new Insets(0, 0, 5, 0);
			gbc_txtCodigo.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtCodigo.gridx = 1;
			gbc_txtCodigo.gridy = 0;
			pnlCampos.add(getTxtCodigo(), gbc_txtCodigo);
			GridBagConstraints gbc_cmdBuscar = new GridBagConstraints();
			gbc_cmdBuscar.gridx = 1;
			gbc_cmdBuscar.gridy = 1;
			pnlCampos.add(getCmdBuscar(), gbc_cmdBuscar);
		}
		return pnlCampos;
	}
	private JPanel getPnlTabla() {
		if (pnlTabla == null) {
			pnlTabla = new JPanel();
			GridBagLayout gbl_pnlTabla = new GridBagLayout();
			pnlTabla.setLayout(gbl_pnlTabla);
			GridBagConstraints gbc_scrollPane = new GridBagConstraints();
			gbc_scrollPane.fill = GridBagConstraints.BOTH;
			gbc_scrollPane.gridx = 0;
			gbc_scrollPane.gridy = 0;
			gbc_scrollPane.weightx = 1;
			gbc_scrollPane.weighty = 1;
			pnlTabla.add(getScrollPane(), gbc_scrollPane);
		}
		return pnlTabla;
	}
	private JLabel getLblNewLabel() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel("Codigo:");
		}
		return lblNewLabel;
	}
	private JTextField getTxtCodigo() {
		if (txtCodigo == null) {
			txtCodigo = new JTextField();
			txtCodigo.setMinimumSize(new Dimension(400,22));
			txtCodigo.setMaximumSize(new Dimension(400,22));
			txtCodigo.setPreferredSize(new Dimension(400,22));
		}
		return txtCodigo;
	}
	private JButton getCmdBuscar() {
		if (cmdBuscar == null) {
			cmdBuscar = new JButton("Buscar");
		}
		return cmdBuscar;
	}
	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setViewportView(getTblDatos());
		}
		return scrollPane;
	}
	private JTable getTblDatos() {
		if (tblDatos == null) {
			tblDatos = new JTable();
			
			String columIdent[] = {"ORDEN"," CODIGO","DESCRIPCION","MODELO","LADO", "DISPONIBILIDAD"};
			
			DefaultTableModel  mdl = new DefaultTableModel();
			mdl.setColumnIdentifiers(columIdent);
			
			tblDatos.setModel(mdl);
		}
		return tblDatos;
	}
}
