package clases;

import java.io.Serializable;
import java.util.Date;

public class Curriculum extends Documento implements Serializable{
	
	private Date fechaNacimiento;
	
	public Curriculum () {}
	
	public Curriculum (Date fechaEdicion, String id, Date fechaNacimiento) {
		super (id, fechaEdicion);
		this.id=id;
		this.fechaNacimiento=fechaNacimiento;
	}

}
