package org.neo.admin.gui.administracion;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FrmProductoManual extends JInternalFrame
{
	private static final long serialVersionUID = 1L;
	private JPanel pnlCampos;
	private JPanel pnlBotones;
	private JLabel lblNewLabel;
	private JComboBox cboOrigen;
	private JLabel lblNewLabel_1;
	private JTextField txtCodigo;
	private JLabel lblNewLabel_2;
	private JTextField txtDescripcion;
	private JLabel lblNewLabel_3;
	private JComboBox cboModelo;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JComboBox cboLado;
	private JComboBox cboTipoEespejo;
	private JLabel lblNewLabel_6;
	private JComboBox cboDispinibildad;
	private JButton cmdGuardar;
	private JButton cmdCancelar;
	
	public FrmProductoManual()
	{
		initialize();
	}
	
	private void initialize() 
	{
		GridBagLayout gridBagLayout = new GridBagLayout();
		getContentPane().setLayout(gridBagLayout);
		GridBagConstraints gbc_pnlCampos = new GridBagConstraints();
		gbc_pnlCampos.insets = new Insets(0, 0, 5, 0);
		gbc_pnlCampos.fill = GridBagConstraints.BOTH;
		gbc_pnlCampos.gridx = 0;
		gbc_pnlCampos.gridy = 0;
		getContentPane().add(getPnlCampos(), gbc_pnlCampos);
		GridBagConstraints gbc_pnlBotones = new GridBagConstraints();
		gbc_pnlBotones.fill = GridBagConstraints.CENTER;
		gbc_pnlBotones.gridx = 0;
		gbc_pnlBotones.gridy = 1;
		getContentPane().add(getPnlBotones(), gbc_pnlBotones);
	
		ImageIcon icono = new ImageIcon(getClass().getResource("../recursos/iCONO16.png"));
	    this.setFrameIcon(icono);
		
		setTitle("PRODUCTO - GARANTIA, REPARACION");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setClosable(true);
		setMaximizable(true);
		setIconifiable(true);
		setSize(new Dimension(600,400));
	}
	
	private JPanel getPnlCampos() {
		if (pnlCampos == null) {
			pnlCampos = new JPanel();
			GridBagLayout gbl_pnlCampos = new GridBagLayout();
			pnlCampos.setLayout(gbl_pnlCampos);
			GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
			gbc_lblNewLabel.insets = new Insets(5,5,5,5);
			gbc_lblNewLabel.anchor = GridBagConstraints.EAST;
			gbc_lblNewLabel.gridx = 0;
			gbc_lblNewLabel.gridy = 0;
			pnlCampos.add(getLblNewLabel(), gbc_lblNewLabel);
			GridBagConstraints gbc_cboOrigen = new GridBagConstraints();
			gbc_cboOrigen.insets = new Insets(5,5,5,5);
			gbc_cboOrigen.fill = GridBagConstraints.HORIZONTAL;
			gbc_cboOrigen.gridx = 1;
			gbc_cboOrigen.gridy = 0;
			pnlCampos.add(getCboOrigen(), gbc_cboOrigen);
			GridBagConstraints gbc_lblNewLabel_1 = new GridBagConstraints();
			gbc_lblNewLabel_1.anchor = GridBagConstraints.EAST;
			gbc_lblNewLabel_1.insets = new Insets(5,5,5,5);
			gbc_lblNewLabel_1.gridx = 0;
			gbc_lblNewLabel_1.gridy = 1;
			pnlCampos.add(getLblNewLabel_1(), gbc_lblNewLabel_1);
			GridBagConstraints gbc_txtCodigo = new GridBagConstraints();
			gbc_txtCodigo.insets = new Insets(5,5,5,5);
			gbc_txtCodigo.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtCodigo.gridx = 1;
			gbc_txtCodigo.gridy = 1;
			pnlCampos.add(getTxtCodigo(), gbc_txtCodigo);
			GridBagConstraints gbc_lblNewLabel_2 = new GridBagConstraints();
			gbc_lblNewLabel_2.anchor = GridBagConstraints.EAST;
			gbc_lblNewLabel_2.insets = new Insets(5,5,5,5);
			gbc_lblNewLabel_2.gridx = 0;
			gbc_lblNewLabel_2.gridy = 2;
			pnlCampos.add(getLblNewLabel_2(), gbc_lblNewLabel_2);
			GridBagConstraints gbc_txtDescripcion = new GridBagConstraints();
			gbc_txtDescripcion.insets = new Insets(5,5,5,5);
			gbc_txtDescripcion.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtDescripcion.gridx = 1;
			gbc_txtDescripcion.gridy = 2;
			pnlCampos.add(getTxtDescripcion(), gbc_txtDescripcion);
			GridBagConstraints gbc_lblNewLabel_3 = new GridBagConstraints();
			gbc_lblNewLabel_3.anchor = GridBagConstraints.EAST;
			gbc_lblNewLabel_3.insets = new Insets(5,5,5,5);
			gbc_lblNewLabel_3.gridx = 0;
			gbc_lblNewLabel_3.gridy = 3;
			pnlCampos.add(getLblNewLabel_3(), gbc_lblNewLabel_3);
			GridBagConstraints gbc_cboModelo = new GridBagConstraints();
			gbc_cboModelo.insets = new Insets(5,5,5,5);
			gbc_cboModelo.fill = GridBagConstraints.HORIZONTAL;
			gbc_cboModelo.gridx = 1;
			gbc_cboModelo.gridy = 3;
			pnlCampos.add(getCboModelo(), gbc_cboModelo);
			GridBagConstraints gbc_lblNewLabel_4 = new GridBagConstraints();
			gbc_lblNewLabel_4.anchor = GridBagConstraints.EAST;
			gbc_lblNewLabel_4.insets = new Insets(5,5,5,5);
			gbc_lblNewLabel_4.gridx = 0;
			gbc_lblNewLabel_4.gridy = 4;
			pnlCampos.add(getLblNewLabel_4(), gbc_lblNewLabel_4);
			GridBagConstraints gbc_cboLado = new GridBagConstraints();
			gbc_cboLado.insets = new Insets(5,5,5,5);
			gbc_cboLado.fill = GridBagConstraints.HORIZONTAL;
			gbc_cboLado.gridx = 1;
			gbc_cboLado.gridy = 4;
			pnlCampos.add(getCboLado(), gbc_cboLado);
			GridBagConstraints gbc_lblNewLabel_5 = new GridBagConstraints();
			gbc_lblNewLabel_5.anchor = GridBagConstraints.EAST;
			gbc_lblNewLabel_5.insets = new Insets(5,5,5,5);
			gbc_lblNewLabel_5.gridx = 0;
			gbc_lblNewLabel_5.gridy = 5;
			pnlCampos.add(getLblNewLabel_5(), gbc_lblNewLabel_5);
			GridBagConstraints gbc_cboTipoEespejo = new GridBagConstraints();
			gbc_cboTipoEespejo.insets = new Insets(5,5,5,5);
			gbc_cboTipoEespejo.fill = GridBagConstraints.HORIZONTAL;
			gbc_cboTipoEespejo.gridx = 1;
			gbc_cboTipoEespejo.gridy = 5;
			pnlCampos.add(getCboTipoEespejo(), gbc_cboTipoEespejo);
			GridBagConstraints gbc_lblNewLabel_6 = new GridBagConstraints();
			gbc_lblNewLabel_6.anchor = GridBagConstraints.EAST;
			gbc_lblNewLabel_6.insets = new Insets(5,5,5,5);
			gbc_lblNewLabel_6.gridx = 0;
			gbc_lblNewLabel_6.gridy = 6;
			pnlCampos.add(getLblNewLabel_6(), gbc_lblNewLabel_6);
			GridBagConstraints gbc_cboDispinibildad = new GridBagConstraints();
			gbc_cboDispinibildad.fill = GridBagConstraints.HORIZONTAL;
			gbc_cboDispinibildad.insets = new Insets(5,5,5,5);
			gbc_cboDispinibildad.gridx = 1;
			gbc_cboDispinibildad.gridy = 6;
			pnlCampos.add(getCboDispinibildad(), gbc_cboDispinibildad);
		}
		return pnlCampos;
	}
	private JPanel getPnlBotones() {
		if (pnlBotones == null) {
			pnlBotones = new JPanel();
			GridBagLayout gbl_pnlBotones = new GridBagLayout();
			pnlBotones.setLayout(gbl_pnlBotones);
			GridBagConstraints gbc_cmdGuardar = new GridBagConstraints();
			gbc_cmdGuardar.insets = new Insets(5,5,5,5);
			gbc_cmdGuardar.gridx = 0;
			gbc_cmdGuardar.gridy = 1;
			pnlBotones.add(getCmdGuardar(), gbc_cmdGuardar);
			GridBagConstraints gbc_cmdCancelar = new GridBagConstraints();
			gbc_cmdCancelar.insets = new Insets(5,5,5,5);
			gbc_cmdCancelar.gridx = 1;
			gbc_cmdCancelar.gridy = 1;
			pnlBotones.add(getCmdCancelar(), gbc_cmdCancelar);
		}
		return pnlBotones;
	}
	private JLabel getLblNewLabel() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel("Origen:");
		}
		return lblNewLabel;
	}
	private JComboBox getCboOrigen() {
		if (cboOrigen == null) {
			cboOrigen = new JComboBox();
			cboOrigen.addItem("NUEVO");
			cboOrigen.addItem("REMANOFACTURADO");
		}
		return cboOrigen;
	}
	private JLabel getLblNewLabel_1() {
		if (lblNewLabel_1 == null) {
			lblNewLabel_1 = new JLabel("Codigo:");
		}
		return lblNewLabel_1;
	}
	private JTextField getTxtCodigo() {
		if (txtCodigo == null) {
			txtCodigo = new JTextField();
			txtCodigo.setMinimumSize(new Dimension(400,21));
			txtCodigo.setMaximumSize(new Dimension(400,21));
			txtCodigo.setPreferredSize(new Dimension(400,21));
			txtCodigo.setText("SMECAY600RI");
		}
		return txtCodigo;
	}
	private JLabel getLblNewLabel_2() {
		if (lblNewLabel_2 == null) {
			lblNewLabel_2 = new JLabel("Descripcion:");
		}
		return lblNewLabel_2;
	}
	private JTextField getTxtDescripcion() {
		if (txtDescripcion == null) {
			txtDescripcion = new JTextField();
			txtDescripcion.setMinimumSize(new Dimension(400,21));
			txtDescripcion.setMaximumSize(new Dimension(400,21));
			txtDescripcion.setPreferredSize(new Dimension(400,21));
			txtDescripcion.setText("ESPEJO RETROVISOR TIPO AYATS IZQUIERDO REMANUFACTURADO");
		}
		return txtDescripcion;
	}
	private JLabel getLblNewLabel_3() {
		if (lblNewLabel_3 == null) {
			lblNewLabel_3 = new JLabel("Modelo");
		}
		return lblNewLabel_3;
	}
	private JComboBox getCboModelo() {
		if (cboModelo == null) {
			cboModelo = new JComboBox();
			cboModelo.addItem("ALLEGRO");
			cboModelo.addItem("AYATS");
			cboModelo.addItem("BECCAR 340");
			cboModelo.addItem("BECCAR 340 2022");
			cboModelo.addItem("BUSSTAR 360 FIJO");
			cboModelo.addItem("BUSSTAR X14");
		}
		return cboModelo;
	}
	private JLabel getLblNewLabel_4() {
		if (lblNewLabel_4 == null) {
			lblNewLabel_4 = new JLabel("Lado:");
		}
		return lblNewLabel_4;
	}
	private JLabel getLblNewLabel_5() {
		if (lblNewLabel_5 == null) {
			lblNewLabel_5 = new JLabel("Tipo Espejo:");
		}
		return lblNewLabel_5;
	}
	private JComboBox getCboLado() {
		if (cboLado == null) {
			cboLado = new JComboBox();
			cboLado.addItem("IZQUIERDO");
			cboLado.addItem("DERECHO");
		}
		return cboLado;
	}
	private JComboBox getCboTipoEespejo() 
	{
		if (cboTipoEespejo == null) {
			cboTipoEespejo = new JComboBox();
			cboTipoEespejo.addItem("CASCO");
			cboTipoEespejo.addItem("CONCHA");
			cboTipoEespejo.addItem("ABATIBLE");
		}
		return cboTipoEespejo;
	}
	private JLabel getLblNewLabel_6() {
		if (lblNewLabel_6 == null) {
			lblNewLabel_6 = new JLabel("Disponibilidad de casco:");
		}
		return lblNewLabel_6;
	}
	private JComboBox getCboDispinibildad() {
		if (cboDispinibildad == null) {
			cboDispinibildad = new JComboBox();
			cboDispinibildad.addItem("EN PLANTA");
			cboDispinibildad.addItem("PENDIENTE PROVEEDOR");
		}
		return cboDispinibildad;
	}
	private JButton getCmdGuardar() {
		if (cmdGuardar == null) {
			cmdGuardar = new JButton("Guardar");
		}
		return cmdGuardar;
	}
	private JButton getCmdCancelar() {
		if (cmdCancelar == null) {
			cmdCancelar = new JButton("Cancelar");
		}
		return cmdCancelar;
	}
}
