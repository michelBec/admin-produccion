package entidades.hibernate.catalogos.entidades;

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
@Table(name="modelo")
public class Modelo extends BaseEntity
{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "modelo_id")
	private Integer id;
	
	@Column(name = "nombre_modelo")
	private String nombreModelo;
	
	@OneToOne
	@JoinColumn(name = "marca_id")
	private Marca marca;
	
	public Integer getId() 
	{
		return id;
	}

	public void setId(Integer id) 
	{
		this.id = id;
	}

	public String getNombreModelo() 
	{
		return nombreModelo;
	}

	public void setNombreModelo(String nombreModelo) 
	{
		this.nombreModelo = nombreModelo;
	}
	
	public Marca getMarca() 
	{
		return marca;
	}

	public void setMarca(Marca marca) 
	{
		this.marca = marca;
	}

	public Vector<Object> toVector() 
	{
		Vector<Object> v = new Vector<Object>();
		v.add(nombreModelo);
		v.add(marca == null? null : marca.getNombreMarca());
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
		if (!(obj instanceof Modelo)) 
			return false;
		else 
		{
			Modelo mObj = (Modelo) obj;
			if (null == this.getId() || null == mObj.getId()) 
				return false;
			else 
				return (this.getId().equals(mObj.getId()));
		}
	}
	
}
