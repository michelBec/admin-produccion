package entidades.hibernate.catalogos.entidades;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import entidades.hibernate.BaseEntity;

@Entity
@Table(name="empleado")
public class Empleado extends BaseEntity
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "empleado_ID")
	private Integer id;
	
	@Column(name = "cve_empleado")
	private Integer cveEmpleado;
	
	@Column(name = "nombre")
	private String nombre;
	
	@Column(name = "paterno")
	private String paterno;
	
	@Column(name = "materno")
	private String materno;
	
	@Column(name = "direccion")
	private String direccion;
	
	@Column(name = "codigo_postal")
	private Integer codigoPostal;
	
	@Column(name = "telefono")
	private Integer telefono;
	
	@OneToOne
	@JoinColumn(name = "almacen_ID")
	private Almacen almacen;
	
	@OneToOne
	@JoinColumn(name = "area_ID")
	private Area area;
	
	@OneToOne
	@JoinColumn(name = "taller_id")
	private Taller taller;
	
	@Column(name = "fecha_alta")
	public Date  fechaAlta;
	
	@Column(name = "fecha_baja")
	public Date  fechaBaja;
	
	@Column(name = "email")
	private String email;
	
	@Column(name = "status")
	private Integer status;
	
	public Empleado() 
	{
	}

	@Override
	public String getQueryID() 
	{
		return null;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getCveEmpleado() {
		return cveEmpleado;
	}

	public void setCveEmpleado(Integer cveEmpleado) {
		this.cveEmpleado = cveEmpleado;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public Integer getCodigoPostal() {
		return codigoPostal;
	}

	public void setCodigoPostal(Integer codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	public Integer getTelefono() {
		return telefono;
	}

	public void setTelefono(Integer telefono) {
		this.telefono = telefono;
	}

	public Area getArea() {
		return area;
	}

	public void setArea(Area area) {
		this.area = area;
	}

	public Taller getTaller() {
		return taller;
	}

	public void setTaller(Taller taller) {
		this.taller = taller;
	}

	public Date getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(Date fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public Date getFechaBaja() {
		return fechaBaja;
	}

	public void setFechaBaja(Date fechaBaja) {
		this.fechaBaja = fechaBaja;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Almacen getAlmacen() {
		return almacen;
	}

	public void setAlmacen(Almacen almacen) {
		this.almacen = almacen;
	}

	public Vector<Object> toVector() 
	{
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		
		Vector<Object> v = new Vector<Object>();
		v.add(cveEmpleado);
		v.add(nombre);
		v.add(paterno);
		v.add(materno == null? "" : materno);
		v.add(telefono == null? "" : telefono);
		v.add(almacen == null? "" : almacen.getNombreAlmacen());
		v.add(area == null? "" : area.getNombreArea());
		v.add(taller == null? "" :taller.getNombreTaller());
		v.add(fechaAlta == null? "" : sdf.format(fechaAlta));
		v.add(fechaBaja == null? ""  :sdf.format(fechaBaja));
		v.add(email == null? "" : email);
		v.add(status == 1? "ACTIVO":"INACTIVO");
		v.add(this);
		
		return v;
	}

	
}
