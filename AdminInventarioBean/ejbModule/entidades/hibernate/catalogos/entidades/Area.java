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
@Table(name="area")
public class Area extends BaseEntity
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "area_ID")
	private Integer id;
	
	@Column(name = "nombre_area")
	private String nombreArea;

	public Integer getId() 
	{
		return id;
	}

	public void setId(Integer id) 
	{
		this.id = id;
	}

	public String getNombreArea()
	{
		return nombreArea;
	}

	public void setNombreArea(String nombreArea)
	{
		this.nombreArea = nombreArea;
	}

	public Vector<Object> toVector() 
	{
		Vector<Object> v = new Vector<Object>();
		v.add(nombreArea);
		v.add(status == 1? "ACTIVO" : "INACTIVO");
		v.add(this);
		return v;
	}

	@Override
	public String getQueryID() {
		return null;
	}
	
	@Override
	public boolean equals(Object obj) 
	{
		if (null == obj) 
			return false;
		
		if (!(obj instanceof Area)) 
			return false;
		else 
		{
			Area mObj = (Area) obj;
			if (null == this.getId() || null == mObj.getId()) 
				return false;
			else 
				return (this.getId().equals(mObj.getId()));
		}
	}
}
