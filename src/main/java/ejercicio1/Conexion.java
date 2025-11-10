package ejercicio1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private String dbName;
    private String user;
    private String pass;
    private String dbURL;
    private java.sql.Connection conn;

    public Conexion(String dbName, String user, String pass) {
        this.dbName = dbName;
        this.user = user;
        this.pass = pass;
        this.dbURL = "jdbc:mysql://localhost:3306/" + dbName;
    }

    public Connection MySQLConexion(){
        try {
            conn = DriverManager.getConnection(dbURL, user, pass);
            return conn;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void DesconectarConexion(){
        try {
            if(conn != null){
                conn.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
