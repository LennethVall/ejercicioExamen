package ventanas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import clases.Servicio;
import clases.Usuario;
import db_connection.DBConnection;




public abstract class GestionUsuarios implements Usuario_Servicio{

	public ArrayList<Usuario> cargarUsuario() throws Exception {
		Connection con=null;
		PreparedStatement ps = null;
	    ResultSet rs = null;
	    ArrayList<Usuario> lista=new ArrayList<Usuario>();
	    String sql ="select nombre from usuario order by id";
		
	    try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setNombre(rs.getString("nombre"));
                lista.add(u);
            }

            return lista;
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (con != null) {
                con.close();
            }
        }
    }

    public ArrayList<Servicio> cargarServiciosUsuario(int usuario_id ) throws Exception {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList<Servicio> lista = new ArrayList<Servicio>();
        String sql = "select nombre from servicio where usuario_id = ? order by id";

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            ((Servicio) ps).setId(usuario_id);
            rs = ps.executeQuery();

            while (rs.next()) {
                Servicio s = new Servicio();
                s.setId(rs.getInt("id"));
                lista.add(s);
            }

            return lista;
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (con != null) {
                con.close();
            }
        }
    }

	
}
