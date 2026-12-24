package entidades.hibernate.catalogos.entidades;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import entidades.hibernate.BaseEntity;

@Entity
@Table(name="PRODUCTO")
public class Producto extends BaseEntity
{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "producto_id")
	private Integer id;
	
	@Column(name = "nombre_producto")
	private String nombre;
	
	@Column(name = "codigo_producto")
	private String codigoProducto;
	
	@OneToOne
	@JoinColumn(name = "tipoproducto_id")
	private TipoProducto tipoProducto;
	
	@OneToOne
	@JoinColumn(name = "orientacion_producto_id")
	private OrientacionProducto orientacionProducto;
	
	@OneToOne
	@JoinColumn(name = "modelo_id")
	private Modelo modelo;
	
	@OneToOne
	@JoinColumn(name = "caracteristicaprod_id")
	private CaracteristicaProducto caracteristicaProducto;
	
	@OneToMany(mappedBy = "pk.producto", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
	private List<ProductoTaller> lstProductoTaller = new ArrayList<ProductoTaller>();
	
	@Override
	public String getQueryID() 
	{
		return null;
	}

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

	public String getCodigoProducto() 
	{
		return codigoProducto;
	}

	public void setCodigoProducto(String codigoProducto) 
	{
		this.codigoProducto = codigoProducto;
	}

	public TipoProducto getTipoProducto() 
	{
		return tipoProducto;
	}

	public void setTipoProducto(TipoProducto tipoProducto) 
	{
		this.tipoProducto = tipoProducto;
	}

	public OrientacionProducto getOrientacionProducto() 
	{
		return orientacionProducto;
	}

	public void setOrientacionProducto(OrientacionProducto orientacionProducto) 
	{
		this.orientacionProducto = orientacionProducto;
	}

	public Modelo getModelo() 
	{
		return modelo;
	}

	public void setModelo(Modelo modelo) 
	{
		this.modelo = modelo;
	}

	public CaracteristicaProducto getCaracteristicaProducto() 
	{
		return caracteristicaProducto;
	}

	public void setCaracteristicaProducto(CaracteristicaProducto caracteristicaProducto) 
	{
		this.caracteristicaProducto = caracteristicaProducto;
	}

	public List<ProductoTaller> getLstProductoTaller() 
	{
		return lstProductoTaller;
	}

	public void setLstProductoTaller(List<ProductoTaller> lstProductoTaller) 
	{
		this.lstProductoTaller = lstProductoTaller;
	}
	
	public Vector<Object> toVector()
	{
		Vector<Object> v = new Vector<Object>();
		v.add(nombre);
		v.add(codigoProducto);
		v.add(tipoProducto == null? "": tipoProducto.getNombre());
		v.add(orientacionProducto == null? "" : orientacionProducto.getNombre());
		v.add(modelo == null? "" : modelo.getMarca().getNombreMarca());
		v.add(modelo == null? "" : modelo.getNombreModelo());
		v.add(caracteristicaProducto == null? "" : caracteristicaProducto.getNombre());
		v.add(status == null? "" : (status == 1? "ACTIVO": "INACTIVO"));
		v.add(this);
		
		return v;
	}
	
	@Override
	public boolean equals (Object obj) 
	{
		if (null == obj) 
				return false;
		if (!(obj instanceof Producto)) 
			return false;
		else 
		{
			Producto mObj = (Producto) obj;
			if (null == this.getId() || null == mObj.getId()) 
				return false;
			else 
				return (this.getId().equals(mObj.getId()));
		}
	}
}
