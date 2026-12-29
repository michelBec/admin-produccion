package entidades.hibernate.catalogos.entidades;

import java.util.Vector;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import entidades.hibernate.BaseEntity;

@Entity
@Table(name="almacen")
public class Almacen extends BaseEntity
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "almacen_id")
	private Integer id;
	
	@Column(name = "nombre_almacen")
	private String nombreAlmacen;
	
	@Column(name = "direccion_almacen")
	private String direccionAlmacen;
	
	@Column(name = "telefono1")
	private Integer telefono1;
	
	@Column(name = "telefono2")
	private Integer telefono2;

	public Integer getId() 
	{
		return id;
	}

	public void setId(Integer id) 
	{
		this.id = id;
	}

	public String getNombreAlmacen()
	{
		return nombreAlmacen;
	}

	public void setNombreAlmacen(String nombreAlmacen) 
	{
		this.nombreAlmacen = nombreAlmacen;
	}

	public String getDireccionAlmacen() 
	{
		return direccionAlmacen;
	}

	public void setDireccionAlmacen(String direccionAlmacen) 
	{
		this.direccionAlmacen = direccionAlmacen;
	}

	public Integer getTelefono1() 
	{
		return telefono1;
	}

	public void setTelefono1(Integer telefono1) 
	{
		this.telefono1 = telefono1;
	}

	public Integer getTelefono2()
	{
		return telefono2;
	}

	public void setTelefono2(Integer telefono2) 
	{
		this.telefono2 = telefono2;
	}

	public Vector<Object> toVector() 
	{
		Vector<Object> v = new Vector<Object>();
		v.add(nombreAlmacen);
		v.add(direccionAlmacen == null? "" : direccionAlmacen);
		v.add(telefono1 == null? "" : telefono1);
		v.add(telefono2 == null? "" : telefono2);
		v.add(status == 1? "ACTIVO" : "INACTIVO");
		v.add(this);
		return v;
	}

	@Override
	public String getQueryID() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public boolean equals(Object obj) 
	{
		if (null == obj) 
			return false;
		
		if (!(obj instanceof Almacen)) 
			return false;
		else 
		{
			Almacen mObj = (Almacen) obj;
			if (null == this.getId() || null == mObj.getId()) 
				return false;
			else 
				return (this.getId().equals(mObj.getId()));
		}
	}
}
