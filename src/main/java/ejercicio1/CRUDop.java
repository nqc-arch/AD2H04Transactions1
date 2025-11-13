package ejercicio1;

import ejercicio1.pojo.*;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;

public class CRUDop {

    private static Conexion conexion = new Conexion("reparaciones" , "repara", "repara-123");

    public static Conexion getConexion() {
        return conexion;
    }

    public static void setConexion(Conexion conexion) {
        CRUDop.conexion = conexion;
    }

    /**
     * Search for a customer by using the id given as paremeter
     *
     * @param pkCliente
     * @return  Cliente object whose id is the given as parameter
     *          NULL if no such customer exists
     */
    public Cliente buscaCliente(int pkCliente){
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try{
            conn = conexion.MySQLConexion();
            ps = conn.prepareStatement("SELECT * FROM Cliente WHERE pkCliente = ?");
            ps.setInt(1, pkCliente);
            rs = ps.executeQuery();
            if(rs.next()){
                Cliente c = new Cliente();
                c.setNombre(rs.getString("nombre"));
                c.setPkcliente(rs.getInt("pkcliente"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try{
                if(conn != null){
                    conn.close();
                }
                if(ps != null){
                    ps.close();
                }
                if(rs != null){
                    rs.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Cliente no encontrado: " + pkCliente);
        return null;
    }

    /**
     * Search for a Servicio by usin the id given as parameter
     *
     * @param pkservicio
     * @return  Servicio whose id is given as parameter
     *          NULL if no such object is found
     */
    public Servicio buscaServicio(int pkservicio){
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try{
            conn = conexion.MySQLConexion();
            ps = conn.prepareStatement("Select * from servicio where pkservicio=?");
            ps.setInt(1, pkservicio);
            rs = ps.executeQuery();
            if(rs.next()){
                Servicio s = new Servicio();
                s.setNombre(rs.getString("nombre"));
                s.setPkservicio(rs.getInt("pkservicio"));
                s.setPrecio(rs.getBigDecimal("precio"));
                return s;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try{
                if(conn != null){
                    conn.close();
                }
                if(ps != null){
                    ps.close();
                }
                if (rs != null){
                    rs.close();
                }
            } catch (SQLException e) {}
        }
        System.out.println("Servicio no encontrado: " + pkservicio);
        return null;
    }

    /**
     * Search for the Aparato object whose pk is the same as the one
     * given as paramenter
     *
     * @param pkaparato
     * @return  Aparato object whose pk is given as parameter
     *          NULL if no such object is found
     */
    public Aparato buscaAparato(int pkaparato){
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection conn = null;
        try{
            conn = conexion.MySQLConexion();
            ps = conn.prepareStatement("Select * from aparato where pkaparato = ?");
            rs = ps.executeQuery();
            if(rs.next()){
                Aparato a = new Aparato();
                a.setPkaparato(rs.getInt("pkaparato"));
                a.setModelo(rs.getString("modelo"));
                a.setFkcliente(rs.getInt("pkcliente"));
                return a;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            try{
                if(conn != null){
                    conn.close();
                }
                if(ps != null){
                    ps.close();
                }
                if(rs != null){
                    rs.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Aparato no encontrado: " + pkaparato);
        return null;
    }

    /**
     * Search for the Repara object whose id is the same as the one
     * given as parameter
     *
     * @param pkrepara
     * @return  Repara object whose id is given as parameter
     *          NULL if no such object was found
     */
    public Repara buscaRepara(int pkrepara){
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection conn = null;
        try {
            conn = conexion.MySQLConexion();
            ps = conn.prepareStatement("Select * from repara where pkrepara = ?");
            ps.setInt(1, pkrepara);
            rs = ps.executeQuery();
            if(rs.next()){
                Repara r = new Repara();
                r.setPkrepara(rs.getInt("pkrepara"));
                r.setFkaparato(rs.getInt("fkaparato"));
                r.setFechaIni(rs.getDate("fecha_ini").toLocalDate());
                r.setFechaFin(rs.getDate("fecha_fin").toLocalDate());
                return r;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try{
                if (conn != null) {
                    conn.close();
                }
                if (ps != null) {
                    ps.close();
                }
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Repara no encontrado: " + pkrepara);
        return null;
    }

    /**
     * Search for the Linearepara Object whose id is the one given as parameter
     *
     * @param pklinearepara
     * @return  Linearepara object whose id is given as parameter
     *          NULL if no such object was found
     */
    public Linearepara buscaLinearepara(int pklinearepara){
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection conn = null;
        try{
            conn = conexion.MySQLConexion();
            ps = conn.prepareStatement("Select * from linearepara where pkinea = ?");
            ps.setInt(1, pklinearepara);
            rs = ps.executeQuery();
            if(rs.next()){
                Linearepara l = new Linearepara();
                l.setPklinea(rs.getInt("pklinearepara"));
                l.setFkrepara(rs.getInt("fkrepara"));
                l.setFkservicio(rs.getInt("fkservicio"));
                l.setMinutos(rs.getInt("minutos"));
                return l;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try{
                if(conn != null){
                    conn.close();
                }
                if(ps != null){
                    ps.close();
                }
                if (rs != null){
                    rs.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Linearepara no encontrado: " + pklinearepara);
        return null;
    }

    /**
     * Checks if the device whose id is given as parameter is already waiting for
     * reparation to be completed
     *
     * @param pkAparato
     * @return  TRUE if it has a pending reparation
     *          FALSE if it's not waiting for any reparation
     */
    public boolean isPendiente(int pkAparato){
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try{
            conn = conexion.MySQLConexion();
            ps = conn.prepareStatement("Select pkrepara from repara where fkaparato = ?");
            rs = ps.executeQuery();
            if(rs.next()){
                return true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally    {
            try{
                if(conn != null){
                    conn.close();
                }
                if(ps != null){
                    ps.close();
                }
                rs.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("The device is not waiting to be repaired.");
        return false;
    }

    /**
     * Inserts a new Cliente into the Cliente table
     *
     * @param pkCliente
     * @param nombre
     */
    public void insertToCliente(int pkCliente ,String nombre){
        Connection conn = null;
        PreparedStatement ps = null;
        try{
            conn = conexion.MySQLConexion();
            ps = conn.prepareStatement("insert into Clientes (pkcliente,nombre) values (?,?)");
            ps.setInt(1, pkCliente);
            ps.setString(2, nombre);
            if(ps.executeUpdate()>0){
                System.out.println("New Client created.");
            } else{
                System.out.println("Client not created");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try{
                if(conn != null){
                    conn.close();
                }
                if(ps != null){
                    ps.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Inserts a new Aparato into the Aparato Table
     * @param pkAparato
     * @param nombre
     * @param fkCliente
     */
    public void insertToAparato(int pkAparato ,String nombre , int fkCliente){
        if(this.buscaCliente(fkCliente) == null){
            System.out.println("The client does not exist");
        } else {
            PreparedStatement ps = null;
            Connection conn = null;
            try{
                conn = conexion.MySQLConexion();
                ps = conn.prepareStatement("Insert into aparato values (?,?,?)");
                if(ps.executeUpdate()>0){
                    System.out.println("New Aparato created.");
                } else {
                    System.out.println("Aparato not created");
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            } finally {
                try{
                    if(conn != null){
                        conn.close();
                    }
                    if(ps != null){
                        ps.close();
                    }
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }

        }
    }

    /**
     * Inserts a new Repara element into the Repara table
     *
     * @param pkRepara
     * @param fkaparato
     * @param fecha_ini
     * @param fecha_fin
     */
    public void insertToRepara(int pkRepara, int fkaparato , LocalDate fecha_ini , LocalDate fecha_fin){
        if(this.buscaAparato(fkaparato) == null){
            System.out.println("The Aparato does not exist");
        } else {
            PreparedStatement ps = null;
            Connection conn = null;
            try{
                conn = conexion.MySQLConexion();
                ps = conn.prepareStatement("insert into repara values (?,?,?,?)");
                ps.setInt(1, pkRepara);
                ps.setInt(2, fkaparato);
                ps.setDate(3, Date.valueOf(fecha_ini));
                ps.setDate(4, Date.valueOf(fecha_fin));
                if(ps.executeUpdate()>0){
                    System.out.println("New Repara created.");
                } else {
                    System.out.println("Repara not created");
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            } finally {
                try{
                    if(conn != null){
                        conn.close();
                    }
                    if(ps != null){
                        ps.close();
                    }
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    /**
     * Inserts a new Servicio into the servicio table
     *
     * @param pkservicio
     * @param nombre
     * @param precio
     */
    public void insertIntoServicio(int pkservicio , String nombre , BigDecimal precio){
        Connection conn = null;
        PreparedStatement ps = null;
        try{
            conn = conexion.MySQLConexion();
            ps = conn.prepareStatement("Insert into servicio values (?,?,?)");
            if(ps.executeUpdate()>0){
                System.out.println("New Servicio created.");
            } else {
                System.out.println("Servicio not created");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if(conn != null){
                    conn.close();
                }
                if(ps != null){
                    ps.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

    }

    /**
     * Inserts a new lineaRepara into the linearepara table
     *
     * @param pklinea
     * @param fkrepara
     * @param fkservicio
     * @param minutos
     */
    public void insertToLineaRepara(int pklinea ,int fkrepara , int fkservicio, int minutos){
        if(buscaRepara(fkrepara) == null){
            System.out.println("The repara does not exist");
        } else if(buscaServicio(fkservicio) == null){
            System.out.println("The servicio does not exist");
        } else {
            Connection conn = null;
            PreparedStatement ps = null;
            try{
                conn = conexion.MySQLConexion();
                ps = conn.prepareStatement("insert into linearepara values (?,?,?,?)");
                ps.setInt(1, pklinea);
                ps.setInt(2, fkrepara);
                ps.setInt(3, fkservicio);
                ps.setInt(4, minutos);
                if(ps.executeUpdate()>0){
                    System.out.println("New Linea repara created.");
                } else {
                    System.out.println("Linea repara not created");
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            } finally {
                try{
                    if(conn != null){
                        conn.close();
                    }
                    if (ps != null) {
                        ps.close();
                    }
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }


}
