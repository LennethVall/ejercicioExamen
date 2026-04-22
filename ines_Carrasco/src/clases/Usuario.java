package clases;

import java.io.Serializable;

public class Usuario implements Serializable{

	
	private String id;
	private String user;
	private String password;
	private Tipo tipo;
	
	public Usuario () {}
	
	public Usuario (String id, String user, String password) {
		this.id=id;
		this.user=user;
		this.password=password;
		this.tipo=tipo;
		
		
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
	 * @return the user
	 */
	public String getUser() {
		return user;
	}

	/**
	 * @param user the user to set
	 */
	public void setUser(String user) {
		this.user = user;
	}

	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * @param password the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * @return the tipo
	 */
	public Tipo getTipo() {
		return tipo;
	}

	/**
	 * @param tipo the tipo to set
	 */
	public void setTipo(Tipo tipo) {
		this.tipo = tipo;
	}

	@Override
	public String toString() {
		return "Usuario [id=" + id + ", user=" + user + ", password=" + password + ", tipo=" + tipo + ", getId()="
				+ getId() + ", getUser()=" + getUser() + ", getPassword()=" + getPassword() + ", getTipo()=" + getTipo()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}
	
}
