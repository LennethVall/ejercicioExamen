package ventanas;

import java.util.ArrayList;

import clases.Servicio;
import clases.Usuario;

public interface Usuario_Servicio {
	public ArrayList<Usuario> cargarUsuario(String nombre) throws Exception;
	public ArrayList<Servicio> cargarServiciosUsuario (int usuario_id) throws Exception;
	public void actualizarServicioUsuario() throws Exception;
		
	
}
