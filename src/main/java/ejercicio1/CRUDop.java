package ejercicio1;

import ejercicio1.pojo.*;

import javax.xml.transform.Result;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.Scanner;

public class CRUDop {

    private static Conexion conexion = new Conexion("reparaciones", "repara", "repara-123");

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
     * @return Cliente object whose id is the given as parameter
     * NULL if no such customer exists
     */
    public Cliente buscaCliente(int pkCliente) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = conexion.MySQLConexion();
            ps = conn.prepareStatement("SELECT * FROM Cliente WHERE pkCliente = ?");
            ps.setInt(1, pkCliente);
            rs = ps.executeQuery();
            if (rs.next()) {
                Cliente c = new Cliente();
                c.setNombre(rs.getString("nombre"));
                c.setPkcliente(rs.getInt("pkcliente"));
                return c;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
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
        System.out.println("Cliente no encontrado: " + pkCliente);
        return null;
    }

    /**
     * Search for a Servicio by usin the id given as parameter
     *
     * @param pkservicio
     * @return Servicio whose id is given as parameter
     * NULL if no such object is found
     */
    public Servicio buscaServicio(int pkservicio) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = conexion.MySQLConexion();
            ps = conn.prepareStatement("Select * from servicio where pkservicio=?");
            ps.setInt(1, pkservicio);
            rs = ps.executeQuery();
            if (rs.next()) {
                Servicio s = new Servicio();
                s.setNombre(rs.getString("nombre"));
                s.setPkservicio(rs.getInt("pkservicio"));
                s.setPrecio(rs.getBigDecimal("precio"));
                return s;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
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
            }
        }
        System.out.println("Servicio no encontrado: " + pkservicio);
        return null;
    }

    /**
     * Search for the Aparato object whose pk is the same as the one
     * given as paramenter
     *
     * @param pkaparato
     * @return Aparato object whose pk is given as parameter
     * NULL if no such object is found
     */
    public Aparato buscaAparato(int pkaparato) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection conn = null;
        try {
            conn = conexion.MySQLConexion();
            ps = conn.prepareStatement("Select * from aparato where pkaparato = ?");
            ps.setInt(1, pkaparato);
            rs = ps.executeQuery();
            if (rs.next()) {
                Aparato a = new Aparato();
                a.setPkaparato(rs.getInt("pkaparato"));
                a.setModelo(rs.getString("modelo"));
                a.setFkcliente(rs.getInt("fkcliente"));
                return a;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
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
        System.out.println("Aparato no encontrado: " + pkaparato);
        return null;
    }

    /**
     * Search for the Repara object whose id is the same as the one
     * given as parameter
     *
     * @param pkrepara
     * @return Repara object whose id is given as parameter
     * NULL if no such object was found
     */
    public Repara buscaRepara(int pkrepara) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection conn = null;
        try {
            conn = conexion.MySQLConexion();
            ps = conn.prepareStatement("Select * from repara where pkrepara = ?");
            ps.setInt(1, pkrepara);
            rs = ps.executeQuery();
            if (rs.next()) {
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
            try {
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
     * @return Linearepara object whose id is given as parameter
     * NULL if no such object was found
     */
    public Linearepara buscaLinearepara(int pklinearepara) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection conn = null;
        try {
            conn = conexion.MySQLConexion();
            ps = conn.prepareStatement("Select * from linearepara where pkinea = ?");
            ps.setInt(1, pklinearepara);
            rs = ps.executeQuery();
            if (rs.next()) {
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
            try {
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
        System.out.println("Linearepara no encontrado: " + pklinearepara);
        return null;
    }

    /**
     * Checks if the device whose id is given as parameter is already waiting for
     * reparation to be completed
     *
     * @param aparato
     * @return TRUE if it has a pending reparation
     * FALSE if it's not waiting for any reparation
     */
    public boolean isPendiente(Connection conn, Aparato aparato) {
        int pkAparato = aparato.getPkaparato();
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement("Select pkrepara from repara where fkaparato = ?");
            ps.setInt(1, pkAparato);
            rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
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
        System.out.println("The device is not waiting to be repaired.");
        return false;
    }

    /**
     * Inserts a new Cliente into the Cliente table
     *
     * @param cliente
     */
    public void insertToCliente(Connection conn, Cliente cliente) {
        String nombre = cliente.getNombre();
        PreparedStatement ps = null;
        try {
            ps = conn.prepareStatement("insert into Clientes (nombre) values (?)");
            ps.setString(1, nombre);
            if (ps.executeUpdate() > 0) {
                System.out.println("New Client created.");
            } else {
                System.out.println("Client not created");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Inserts a new Aparato into the Aparato Table
     *
     * @param aparato
     */
    public void insertToAparato(Connection conn, Aparato aparato) {
        int pkAparato = aparato.getPkaparato();
        String nombre = aparato.getModelo();
        int fkCliente = aparato.getFkcliente();
        if (this.buscaCliente(fkCliente) == null) {
            System.out.println("The client does not exist");
        } else {
            PreparedStatement ps = null;
            try {
                ps = conn.prepareStatement("Insert into aparato values (?,?,?)");
                ps.setInt(1, pkAparato);
                ps.setString(2, nombre);
                ps.setInt(3, fkCliente);
                if (ps.executeUpdate() > 0) {
                    System.out.println("New Aparato created.");
                } else {
                    System.out.println("Aparato not created");
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            } finally {
                try {
                    if (ps != null) {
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
     * @param repara
     */
    public void insertToRepara(Connection conn, Repara repara) {
        int pkRepara = repara.getPkrepara();
        int fkaparato = repara.getFkaparato();
        LocalDate fecha_ini = repara.getFechaIni();
        LocalDate fecha_fin = repara.getFechaFin();
        if (this.buscaAparato(fkaparato) == null) {
            System.out.println("The Aparato does not exist");
        } else {
            PreparedStatement ps = null;
            try {
                ps = conn.prepareStatement("insert into repara values (?,?,?,?)");
                ps.setInt(1, pkRepara);
                ps.setInt(2, fkaparato);
                ps.setDate(3, Date.valueOf(fecha_ini));
                ps.setDate(4, Date.valueOf(fecha_fin));
                if (ps.executeUpdate() > 0) {
                    System.out.println("New Repara created.");
                } else {
                    System.out.println("Repara not created");
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            } finally {
                try {
                    if (ps != null) {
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
     * @param servicio
     */
    public void insertIntoServicio(Connection conn, Servicio servicio) {
        int pkservicio = servicio.getPkservicio();
        String nombre = servicio.getNombre();
        BigDecimal precio1 = servicio.getPrecio();
        PreparedStatement ps = null;
        try {
            ps = conn.prepareStatement("Insert into servicio values (?,?,?)");
            ps.setInt(1, pkservicio);
            ps.setString(2, nombre);
            ps.setBigDecimal(3, precio1);
            if (ps.executeUpdate() > 0) {
                System.out.println("New Servicio created.");
            } else {
                System.out.println("Servicio not created");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (ps != null) {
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
     * @param linearepara
     */
    public void insertToLineaRepara(Connection conn, Linearepara linearepara) {
        int pklinea = linearepara.getPklinea();
        int fkrepara = linearepara.getFkrepara();
        int fkservicio = linearepara.getFkservicio();
        int minutos = linearepara.getMinutos();
//        if (buscaRepara(fkrepara) == null) {
//            System.out.println("The repara does not exist");
//        } else if (buscaServicio(fkservicio) == null) {
//            System.out.println("The servicio does not exist");
//        } else {
        PreparedStatement ps = null;
        try {
            ps = conn.prepareStatement("insert into linearepara values (?,?,?,?)");
            ps.setInt(1, pklinea);
            ps.setInt(2, fkrepara);
            ps.setInt(3, fkservicio);
            ps.setInt(4, minutos);
            if (ps.executeUpdate() > 0) {
                System.out.println("New Linea repara created.");
            } else {
                System.out.println("Linea repara not created");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        //}
    }

    /**
     * Transacion that creates a new Reparacion and LineaRepara in the
     * reparaciones database
     *
     * @param aparato
     * @param servicio
     */
    public void newReparacionTransaction(Aparato aparato,
                                         Servicio servicio) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs;
        Repara newRepara = new Repara();
        Linearepara newLineaRepara = new Linearepara();
        Scanner sc;
        try {
            sc = new Scanner(System.in);
            //INICIAMOS TRANSACCION
            conn = conexion.MySQLConexion();
            conn.setAutoCommit(false);
            if (!isPendiente(conn, aparato)) {
                System.out.println("Identificador de reparacion:");
                int pkRepara = sc.nextInt();
                sc.nextLine();
                System.out.println("Fecha de inicio de reparacion(formato YYYYY-MM-DD):");
                String fecha_inicio = sc.nextLine().trim();
                System.out.println("Fecha de fin de reparacion(formato YYYYY-MM-DD):");
                String fecha_fin = sc.nextLine().trim();
                newRepara.setPkrepara(pkRepara);
                newRepara.setFkaparato(aparato.getPkaparato());
                newRepara.setFechaIni(LocalDate.parse(fecha_inicio));
                newRepara.setFechaFin(LocalDate.parse(fecha_fin));
                insertToRepara(conn, newRepara);
                System.out.println("IDENTIFICADOR DE LA LINEA:");
                newLineaRepara.setPklinea(sc.nextInt());
                sc.nextLine();
                System.out.println("Minutos dedicados a la reparacion?");
                newLineaRepara.setMinutos(sc.nextInt());
                newLineaRepara.setFkrepara(newRepara.getPkrepara());
                newLineaRepara.setFkservicio(servicio.getPkservicio());
                insertToLineaRepara(conn, newLineaRepara);
                conn.commit();
            } else {
                System.out.println("IDENTIFICADOR DE LA LINEA:");
                newLineaRepara.setPklinea(sc.nextInt());
                sc.nextLine();
                System.out.println("Minutos dedicados a la reparacion?");
                newLineaRepara.setMinutos(sc.nextInt());
                ps = conn.prepareStatement("select pkrepara from repara where fkaparato = ?");
                ps.setInt(1, aparato.getPkaparato());
                rs = ps.executeQuery();
                if (rs.next()) {
                    newLineaRepara.setFkrepara(rs.getInt("pkrepara"));
                }
                newLineaRepara.setFkservicio(servicio.getPkservicio());
                insertToLineaRepara(conn, newLineaRepara);
                conn.commit();
            }
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            throw new RuntimeException(e);
        } catch (Exception e) {
            try {
                System.out.println("antes del rollback");
                conn.rollback();
                System.out.println("deespues del roolback");
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            System.out.println("HUBO UNA EXCEPCION JAJAJAJAJ QUE PNDJO");
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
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

    /**
     * Imprime datos de los clientes que tengan una reparacion registrada, ordenandolos
     * por la fecha de inicio de la reparacion de forma ascendente.
     */
    public void consultaReparaClientes() {
        String sql = "Select cliente.nombre , repara.pkrepara , repara.fecha_ini , repara.fecha_fin " +
                "from (repara inner join aparato on repara.fkaparato = aparato.pkaparato) " +
                "inner join cliente on aparato.fkcliente = cliente.pkcliente " +
                "order by repara.fecha_ini asc";
        try (Connection conn = conexion.MySQLConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
               String consulta = "Consulta { " +
                       "Cliente: " + rs.getString("nombre") +
                       ", pkReparacion " + rs.getInt("pkrepara") +
                       ", fecha inicio " + rs.getDate("fecha_ini") +
                       ", fecha fin " + rs.getDate("fecha_fin") +
                       "}";
               System.out.println(consulta);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
