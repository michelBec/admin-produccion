package entidades.hibernate;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;

import sesion.infraestructura.commun.WrapperIDDesc;

@MappedSuperclass
public abstract class BaseEntity implements Serializable, WrapperIDDesc
{
	private static final long serialVersionUID = 1L;

	@Column(name = "status")
	public Integer status;
	
	@Column(name = "user_create")
	public Integer userCreate;
	
	@Column(name = "date_create")
	public Date  dateCreate;
	
	@Column(name = "user_modif")
	public Integer userModif;
	
	@Column(name = "date_modif")
	public Date  dateModif;
	
	@Column(name = "user_delete")
	public Integer userDelete;
	
	@Column(name = "date_Delete")
	public Date  dateDelete;

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Integer getUserCreate() {
		return userCreate;
	}

	public void setUserCreate(Integer userCreate) {
		this.userCreate = userCreate;
	}

	public Date getDateCreate() {
		return dateCreate;
	}

	public void setDateCreate(Date dateCreate) {
		this.dateCreate = dateCreate;
	}

	public Integer getUserModif() {
		return userModif;
	}

	public void setUserModif(Integer userModif) {
		this.userModif = userModif;
	}

	public Date getDateDelete() {
		return dateDelete;
	}

	public void setDateDelete(Date dateDelete) {
		this.dateDelete = dateDelete;
	}

	public Date getDateModif() {
		return dateModif;
	}

	public void setDateModif(Date dateModif) {
		this.dateModif = dateModif;
	}

	public Integer getUserDelete() {
		return userDelete;
	}

	public void setUserDelete(Integer userDelete) {
		this.userDelete = userDelete;
	}
}
