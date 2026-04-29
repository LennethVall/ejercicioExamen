package db_connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	public class DatabaseConnection {

	    private static final String URL      = "jdbc:mysql://localhost:3306/examen_db"
	                                         + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
	    private static final String USER     = "root";
	    private static final String PASSWORD = "abcd*1234";

	    private static Connection connection;

	    private DatabaseConnection() {}

	    public static Connection getConnection() throws SQLException {
	        if (connection == null || connection.isClosed()) {
	            try {
	                Class.forName("com.mysql.cj.jdbc.Driver");
	                connection = DriverManager.getConnection(URL, USER, PASSWORD);
	            } catch (ClassNotFoundException e) {
	                throw new SQLException("Driver MySQL no encontrado: " + e.getMessage());
	            }
	        }
	        return connection;
	    }

	    public static void close() {
	        try {
	            if (connection != null && !connection.isClosed()) {
	                connection.close();
	            }
	        } catch (SQLException e) {
	            System.err.println("Error al cerrar la conexión: " + e.getMessage());
	        }
	    }
	}

	public static Connection getConnection() {
		// TODO Auto-generated method stub
		return null;
	}
}
