package entidades.hibernate.catalogos.entidades;

import java.io.Serializable;

import javax.persistence.Embeddable;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Embeddable
public class ProductoTallerPK implements Serializable{

	private static final long serialVersionUID = 1L;

	@ManyToOne
	@JoinColumn(name = "producto_id")
	private Producto producto;
	
	@ManyToOne
	@JoinColumn(name = "taller_id")
	private Taller taller;
	
	public Producto getProducto()
	{
		return producto;
	}

	public void setProducto(Producto producto) 
	{
		this.producto = producto;
	}

	public Taller getTaller() {
		return taller;
	}

	public void setTaller(Taller taller) {
		this.taller = taller;
	}

	@Override
	public boolean equals(Object obj) 
	{
		if (this == obj) 
			return true;
		
		if (obj == null || getClass() != obj.getClass()) 
			return false;
		
		ProductoTallerPK other = (ProductoTallerPK) obj;
		
		// Comparación del producto
		if (this.producto == null) 
		{
			if (other.producto != null) 
				return false;
		} 
		else if (this.producto.getId() == null || other.producto == null || !this.producto.getId().equals(other.producto.getId())) 
		{
			return false;
		}
		
		// Comparación del taller
		if (this.taller == null)
		{
			if (other.taller != null) 
				return false;
		} 
		else if (this.taller.getId() == null || other.taller == null || !this.taller.getId().equals(other.taller.getId())) 
		{
			return false;
		}
		
		return true;
	}

	@Override
	public int hashCode() 
	{
		final int prime = 31;
		int result = 1;
		result = prime * result + ((producto == null || producto.getId() == null) ? 0 : producto.getId().hashCode());
		result = prime * result + ((taller == null || taller.getId() == null) ? 0 : taller.getId().hashCode());
		return result;
	}
}
