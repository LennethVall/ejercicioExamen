package clases;

import java.io.Serializable;
import java.util.Date;

public abstract class Documento implements Serializable{
	
	protected String id;
	protected Date fechaEdicion;

	
	public Documento () {}
	
	public Documento (String id, Date fechaEdicion) {
		
		this.id=id;
		this.fechaEdicion=fechaEdicion;
		
	}

	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * @return the fechaEdicion
	 */
	public Date getFechaEdicion() {
		return fechaEdicion;
	}

	/**
	 * @param fechaEdicion the fechaEdicion to set
	 */
	public void setFechaEdicion(Date fechaEdicion) {
		this.fechaEdicion = fechaEdicion;
	}

	@Override
	public String toString() {
		return "Documento [id=" + id + ", fechaEdicion=" + fechaEdicion + ", getId()=" + getId()
				+ ", getFechaEdicion()=" + getFechaEdicion() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}
	
	
}
