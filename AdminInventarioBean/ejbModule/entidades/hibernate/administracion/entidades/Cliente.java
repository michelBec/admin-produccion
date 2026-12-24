package entidades.hibernate.administracion.entidades;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import entidades.hibernate.BaseEntity;

@Entity
@Table(name="cliente")
public class Cliente extends BaseEntity
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "cliente_id")
	private Integer id;
	
	@Column(name = "codigo_cliente")
	private String codigoCliente;
	
	@Column(name = "nombre")
	private String nombre;
	
	@Column(name = "rfc")
	private String rfc;
	
	@Column(name = "direccion")
	private String direccion;
	
	@Column(name = "telefono1")
	private Integer telefono1;
	
	@Column(name = "telefono2")
	private Integer telefono2;
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCodigoCliente() {
		return codigoCliente;
	}

	public void setCodigoCliente(String codigoCliente) {
		this.codigoCliente = codigoCliente;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public Integer getTelefono1() {
		return telefono1;
	}

	public void setTelefono1(Integer telefono1) {
		this.telefono1 = telefono1;
	}

	public Integer getTelefono2() {
		return telefono2;
	}

	public void setTelefono2(Integer telefono2) {
		this.telefono2 = telefono2;
	}

	@Override
	public boolean equals (Object obj) 
	{
		if (null == obj) 
				return false;
		if (!(obj instanceof Cliente)) 
			return false;
		else 
		{
			Cliente mObj = (Cliente) obj;
			if (null == this.getId() || null == mObj.getId()) 
				return false;
			else 
				return (this.getId().equals(mObj.getId()));
		}
	}
	
	@Override
	public String getQueryID() 
	{
		return null;
	}

}
