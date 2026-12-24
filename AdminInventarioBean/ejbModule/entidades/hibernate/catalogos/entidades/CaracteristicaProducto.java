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
@Table(name="CARACTERISTICA_PRODUCTO")
public class CaracteristicaProducto extends BaseEntity
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "caracteristicaprod_id")
	private Integer id;
	
	@Column(name = "nombre_caracteristica_prod")
	private String nombre;

	public Integer getId() 
	{
		return id;
	}

	public void setId(Integer id) 
	{
		this.id = id;
	}

	public String getNombre() 
	{
		return nombre;
	}

	public void setNombre(String nombre) 
	{
		this.nombre = nombre;
	}

	public Vector<Object> toVector() 
	{
		Vector<Object> v = new Vector<Object>();
		v.add(nombre);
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
	public boolean equals (Object obj) 
	{
		if (null == obj) 
				return false;
		if (!(obj instanceof CaracteristicaProducto)) 
			return false;
		else 
		{
			CaracteristicaProducto mObj = (CaracteristicaProducto) obj;
			if (null == this.getId() || null == mObj.getId()) 
				return false;
			else 
				return (this.getId().equals(mObj.getId()));
		}
	}
	
}
