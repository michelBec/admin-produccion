package entidades.hibernate.catalogos.entidades;

import java.util.Vector;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

import entidades.hibernate.BaseEntity;

@Entity
@Table(name="PRODUCTO_TALLER")
public class ProductoTaller extends BaseEntity
{
	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private ProductoTallerPK pk;
	
	public ProductoTallerPK getPk() 
	{
		return pk;
	}

	public void setPk(ProductoTallerPK pk)
	{
		this.pk = pk;
	}

	@Override
	public String getQueryID()
	{
		return null;
	}

	public Vector<Object> toVectoPnlProducto() 
	{
		Vector<Object> vReng = new Vector<Object>();
		vReng.add(pk.getTaller() == null? "" : pk.getTaller().getNombreTaller());
		vReng.add(this);
		return vReng;
	}
	
	@Override
	public boolean equals(Object o) 
	{
	    if (this == o) 
	    	return true;
	    
	    if (o == null || getClass() != o.getClass()) 
	    	return false;
	    
	    ProductoTaller that = (ProductoTaller) o;
	    return pk != null ? pk.equals(that.pk) : that.pk == null;
	}

	@Override
	public int hashCode() 
	{
	    return pk != null ? pk.hashCode() : 0;
	}
}
