package entidades.hibernate.catalogos.transacciones;

import java.io.Serializable;

import entidades.hibernate.catalogos.entidades.Empleado;
import sesion.infraestructura.commun.TransaccionAvanzada;

public class TxEmpleado extends TransaccionAvanzada
{
	private Empleado emp;
	
	private static final long serialVersionUID = 1L;

	@Override
	public Serializable ejecutaTransaccion() throws Exception 
	{
		getDb().save(emp);
		
		return this;
	}

	public Empleado getEmp() {
		return emp;
	}

	public void setEmp(Empleado emp) {
		this.emp = emp;
	}
	
}
