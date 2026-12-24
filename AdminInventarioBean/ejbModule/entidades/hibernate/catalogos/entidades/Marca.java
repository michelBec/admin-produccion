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
@Table(name="marca")
public class Marca extends BaseEntity
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "marca_id")
	private Integer id;
	
	@Column(name = "nombre_marca")
	private String nombreMarca;

	public Integer getId() 
	{
		return id;
	}

	public void setId(Integer id) 
	{
		this.id = id;
	}

	public String getNombreMarca() 
	{
		return nombreMarca;
	}

	public void setNombreMarca(String nombreMarca) 
	{
		this.nombreMarca = nombreMarca;
	}

	public Vector<Object> toVector() 
	{
		Vector<Object> v = new Vector<Object>();
		v.add(nombreMarca);
		v.add(status == 1? "ACTIVO" : "INACTIVO");
		v.add(this);
		return v;
	}

	@Override
	public String getQueryID() 
	{
		
		return null;
	}
	
	@Override
	public boolean equals (Object obj) 
	{
		if (null == obj) 
				return false;
		if (!(obj instanceof Marca)) 
			return false;
		else 
		{
			Marca mObj = (Marca) obj;
			if (null == this.getId() || null == mObj.getId()) 
				return false;
			else 
				return (this.getId().equals(mObj.getId()));
		}
	}
}
