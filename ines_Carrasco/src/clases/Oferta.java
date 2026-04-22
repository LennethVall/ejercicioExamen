package clases;

import java.io.Serializable;
import java.util.Date;

public class Oferta extends Documento implements Serializable{

	
	private String descripcion;
	private String cif;
	private String titulacionrequerida;
	
	public Oferta () {}
	public Oferta (String id, Date fechaEdicion, String descripcion, String cif, String titulacionrequerida) {
		super(id, fechaEdicion);
		this.descripcion=descripcion;
		this.cif=cif;
		this.titulacionrequerida=titulacionrequerida;
	}
	/**
	 * @return the descripcion
	 */
	public String getDescripcion() {
		return descripcion;
	}
	/**
	 * @param descripcion the descripcion to set
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	/**
	 * @return the cif
	 */
	public String getCif() {
		return cif;
	}
	/**
	 * @param cif the cif to set
	 */
	public void setCif(String cif) {
		this.cif = cif;
	}
	/**
	 * @return the titulacionrequerida
	 */
	public String getTitulacionrequerida() {
		return titulacionrequerida;
	}
	/**
	 * @param titulacionrequerida the titulacionrequerida to set
	 */
	public void setTitulacionrequerida(String titulacionrequerida) {
		this.titulacionrequerida = titulacionrequerida;
	}
	@Override
	public String toString() {
		return "Oferta [descripcion=" + descripcion + ", cif=" + cif + ", titulacionrequerida=" + titulacionrequerida
				+ ", id=" + id + ", fechaEdicion=" + fechaEdicion + ", getDescripcion()=" + getDescripcion()
				+ ", getCif()=" + getCif() + ", getTitulacionrequerida()=" + getTitulacionrequerida() + ", getId()="
				+ getId() + ", getFechaEdicion()=" + getFechaEdicion() + ", toString()=" + super.toString()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + "]";
	}
	
}
