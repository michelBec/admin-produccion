package org.neo.admin.gui.produccion;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import org.neo.admin.gui.infraestructura.CommonDialog;

import entidades.hibernate.catalogos.entidades.Empleado;

public class DlgConfirmaProductoArea extends CommonDialog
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
	private JLabel lblArea;
	private JLabel lblEstatus;
	private JTextField txtAreaRegistra;
	private JTextField txtStatus;
	private JLabel txtPersonaRegistra;
	private JComboBox cboPersonal;
	private JLabel lblNumeroSerie;
	private JTextField txtNumeroSerie;
	
	public DlgConfirmaProductoArea() 
	{
		initialize();
		inicioPrograma("GUARDAR AVANCE", null);
	}
	
	@Override
	public void inicioPrograma(String titulo, Empleado emp) 
	{
		setTitle(titulo);
		setSize(650,420);
		addListeners();
		menu.inhabilitaBotones(false, false, true, false, false);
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
	
	@Override
	public void guardar() 
	{
		dispose();
	}

	private void initialize() 
	{
		GridBagConstraints gbc_pnlCampos = new GridBagConstraints();
		gbc_pnlCampos.fill = GridBagConstraints.BOTH;
		gbc_pnlCampos.insets = new Insets(5,5,5,5);
		gbc_pnlCampos.gridx = 0;
		gbc_pnlCampos.gridy = 1;
		gbc_pnlCampos.weightx = 1;
		gbc_pnlCampos.weighty = 1;
		getContentPane().add(getPnlCampos(), gbc_pnlCampos);
		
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
			gbc_txtPedido.anchor = GridBagConstraints.WEST;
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
			gbc_txtCodigoProducto.anchor = GridBagConstraints.WEST;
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
			gbc_txtNumeroSerie.insets = new Insets(5,5,5,5);
			gbc_txtNumeroSerie.anchor = GridBagConstraints.WEST;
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
			gbc_txtAlmacen.insets = new Insets(5,5,5,5);
			gbc_txtAlmacen.anchor = GridBagConstraints.WEST;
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
			gbc_txtFechaSolicitud.insets = new Insets(5,5,5,5);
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
			gbc_txtFechaCompromiso.insets = new Insets(5,5,5,5);
			gbc_txtFechaCompromiso.gridx = 1;
			gbc_txtFechaCompromiso.gridy = 5;
			pnlCampos.add(getTxtFechaCompromiso(), gbc_txtFechaCompromiso);
			GridBagConstraints gbc_lblArea = new GridBagConstraints();
			gbc_lblArea.anchor = GridBagConstraints.EAST;
			gbc_lblArea.insets = new Insets(5,5,5,5);
			gbc_lblArea.gridx = 0;
			gbc_lblArea.gridy = 6;
			pnlCampos.add(getLblArea(), gbc_lblArea);
			GridBagConstraints gbc_txtAreaRegistra = new GridBagConstraints();
			gbc_txtAreaRegistra.insets = new Insets(5,5,5,5);
			gbc_txtAreaRegistra.anchor = GridBagConstraints.WEST;
			gbc_txtAreaRegistra.gridx = 1;
			gbc_txtAreaRegistra.gridy = 6;
			pnlCampos.add(getTxtAreaRegistra(), gbc_txtAreaRegistra);
			GridBagConstraints gbc_lblEstatus = new GridBagConstraints();
			gbc_lblEstatus.anchor = GridBagConstraints.EAST;
			gbc_lblEstatus.insets = new Insets(5,5,5,5);
			gbc_lblEstatus.gridx = 0;
			gbc_lblEstatus.gridy = 7;
			pnlCampos.add(getLblEstatus(), gbc_lblEstatus);
			GridBagConstraints gbc_txtStatus = new GridBagConstraints();
			gbc_txtStatus.insets = new Insets(5,5,5,5);
			gbc_txtStatus.anchor = GridBagConstraints.WEST;
			gbc_txtStatus.gridx = 1;
			gbc_txtStatus.gridy = 7;
			pnlCampos.add(getTxtStatus(), gbc_txtStatus);
			GridBagConstraints gbc_txtPersonaRegistra = new GridBagConstraints();
			gbc_txtPersonaRegistra.anchor = GridBagConstraints.EAST;
			gbc_txtPersonaRegistra.insets = new Insets(5,5,5,5);
			gbc_txtPersonaRegistra.gridx = 0;
			gbc_txtPersonaRegistra.gridy = 8;
			pnlCampos.add(getTxtPersonaRegistra(), gbc_txtPersonaRegistra);
			GridBagConstraints gbc_txtPersonal = new GridBagConstraints();
			gbc_txtPersonal.insets = new Insets(5,5,5,5);
			gbc_txtPersonal.anchor = GridBagConstraints.WEST;
			gbc_txtPersonal.gridx = 1;
			gbc_txtPersonal.gridy = 8;
			pnlCampos.add(getCboPersonal(), gbc_txtPersonal);
		
			pnlCampos.setBorder(BorderFactory.createEtchedBorder());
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
	private JLabel getLblArea() {
		if (lblArea == null) {
			lblArea = new JLabel("AREA QUE REGISTRA AVANCE:");
		}
		return lblArea;
	}
	private JLabel getLblEstatus() {
		if (lblEstatus == null) {
			lblEstatus = new JLabel("Estatus de avance:");
		}
		return lblEstatus;
	}
	private JTextField getTxtAreaRegistra() {
		if (txtAreaRegistra == null) {
			txtAreaRegistra = new JTextField();
			txtAreaRegistra.setMinimumSize(new Dimension(300,22));
			txtAreaRegistra.setMaximumSize(new Dimension(300,22));
			txtAreaRegistra.setPreferredSize(new Dimension(300,22));
			txtAreaRegistra.setBackground(Color.GREEN);
			txtAreaRegistra.setEditable(false);
			txtAreaRegistra.setText("LIJA");
		}
		return txtAreaRegistra;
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
	private JLabel getTxtPersonaRegistra() 
	{
		if (txtPersonaRegistra == null) 
		{
			txtPersonaRegistra = new JLabel("Nombre de Personal que desea resgistra avance");
		}
		return txtPersonaRegistra;
	}
	
	private JComboBox getCboPersonal() 
	{
		if (cboPersonal == null) 
		{
			cboPersonal = new JComboBox();
			cboPersonal.setMinimumSize(new Dimension(300,22));
			cboPersonal.setMaximumSize(new Dimension(300,22));
			cboPersonal.setPreferredSize(new Dimension(300,22));
		
			cboPersonal.addItem("MICHEL ARTURO BECERRA MENESES");
			cboPersonal.addItem("MARCO ANTONIO JIMENEZ ARCHUNDIA");
		}
		return cboPersonal	;
	}
	
	private JLabel getLblNumeroSerie() {
		if (lblNumeroSerie == null) {
			lblNumeroSerie = new JLabel("Numero de serie:");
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
