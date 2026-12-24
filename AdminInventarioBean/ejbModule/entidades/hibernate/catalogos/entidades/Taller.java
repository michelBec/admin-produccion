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
@Table(name="taller")
public class Taller extends BaseEntity
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "taller_id")
	private Integer id;
	
	@Column(name = "nombre_taller")
	private String nombreTaller;

	public Integer getId() 
	{
		return id;
	}

	public void setId(Integer id) 
	{
		this.id = id;
	}

	public String getNombreTaller() 
	{
		return nombreTaller;
	}

	public void setNombreTaller(String nombreTaller) 
	{
		this.nombreTaller = nombreTaller;
	}

	public Vector<Object> toVector() 
	{
		Vector<Object> v = new Vector<Object>();
		v.add(nombreTaller);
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
		if (!(obj instanceof Taller)) 
			return false;
		else 
		{
			Taller mObj = (Taller) obj;
			if (null == this.getId() || null == mObj.getId()) 
				return false;
			else 
				return (this.getId().equals(mObj.getId()));
		}
	}
}
