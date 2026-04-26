package clases;
import java.sql.*;
import java.util.ArrayList;

public class Conexion {
    Connection cn;
    PreparedStatement ps;
    ResultSet rs;
    
    // Metodo conexion
    public Conexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection("jdbc:mysql://localhost:YOU-PORT/NOMBRE-DATABASE", "root", "contraseña");
            System.out.println("Coneccion exitosa");
        } catch (Exception e) {
            System.out.println("Error en coneccion");
        }
    }
    
    /*
    **************************************
    ******  ADMINISTRADOR USUARIOS  ******
    Registro + Actualización + Eliminación
    **************************************
    */
    
    // Metodo Registro usuarios
    public int Registrousuario(String nombre, String cedula) {
        int respuesta = 0;
        try {
            ps = cn.prepareStatement(" INSERT INTO usuario (nombre, cedula) VALUES (?,?) ");
            ps.setString(1, nombre);
            ps.setString(2, cedula);
            respuesta = ps.executeUpdate();
            System.out.println("Usuario registrado correctamente");
        } catch (Exception e) {
            System.out.println("Error al registrar usuario");
        }
        return respuesta;
    }
    
    // Metodo para Modificar usuario
    public int Actualizausuario(String nombre, String cedula) {
        int respuesta = 0;
        try {
            ps = cn.prepareStatement(" UPDATE usuario SET nombre = ? WHERE cedula = ? ");
            ps.setString(1, nombre);
            ps.setString(2, cedula);
            respuesta = ps.executeUpdate();
            System.out.println("Datos actualizados correctamente");
        } catch (Exception e) {
            System.out.println("Error al modificar datos");
        }
        return respuesta;
    }
    
    // Metodo para Eliminar usuarios
    public int Eliminausuario(String cedula) {
        int respuesta = 0;
        try {
            ps = cn.prepareStatement(" DELETE FROM usuario WHERE cedula = ? ");
            ps.setString(1, cedula);
            respuesta = ps.executeUpdate();
            System.out.println("Usuario eliminado correctamente");
        } catch (Exception e) {
            System.out.println("Error al eliminar usuario");
        }
        return respuesta;
    }
    
    // Metodo Listar usuarios en tab
    public ArrayList<UsuariosGetSet> Listausuarios() {
        ArrayList<UsuariosGetSet> respuesta = new ArrayList<>();
        try {
            ps = cn.prepareStatement(" SELECT * FROM usuario ");
            rs = ps.executeQuery();
            while (rs.next()) {
                UsuariosGetSet usuario = new UsuariosGetSet();
                usuario.setId(rs.getString("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setCedula(rs.getString("cedula"));
                respuesta.add(usuario);
            }
        } catch (Exception e) {
        }
        return respuesta;
    }
    
    
    /*
    **************************************
    ****** ADMINISTRADOR DE LIBROS  ******
    Registro + Actualización + Eliminación
    **************************************
    */
    
    // Metodo Registro libro
    public int Registrolibro(String titulo, String anio, String editorial, String autor) {
        int respuesta = 0;
        try {
            ps = cn.prepareStatement(" INSERT INTO libro (titulo, anio, editorial, autor) VALUES (?,?,?,?) ");
            ps.setString(1, titulo);
            ps.setString(2, anio);
            ps.setString(3, editorial);
            ps.setString(4, autor);
            respuesta = ps.executeUpdate();
            System.out.println("Libro registrado correctamente");
        } catch (Exception e) {
            System.out.println("Error al registrar libro");
        }
        return respuesta;
    }
    
    // Metodo Mostrar libros en tabla
    public ArrayList<LibrosGetSet> Listarlibros() {
        ArrayList<LibrosGetSet> respuesta = new ArrayList<>();
        try {
            ps = cn.prepareStatement(" SELECT * FROM libro ");
            rs = ps.executeQuery();
            while (rs.next()) {
                LibrosGetSet libro = new LibrosGetSet();
                libro.setId(rs.getString("id"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAnio(rs.getString("anio"));
                libro.setEditorial(rs.getString("editorial"));
                libro.setAutor(rs.getString("autor"));
                respuesta.add(libro);
            }
        } catch (Exception e) {
        }
        return respuesta;
    }
    
    // Metodo para Modificar libros
    public int Actualizalibro(String titulo, String anio, String editorial, String autor, String id) {
        int respuesta = 0;
        try {
            ps = cn.prepareStatement(" UPDATE libro SET titulo = ?, anio = ?, editorial = ?, autor = ? WHERE id = ? ");
            ps.setString(1, titulo);
            ps.setString(2, anio);
            ps.setString(3, editorial);
            ps.setString(4, autor);
            ps.setString(5, id);
            respuesta = ps.executeUpdate();
            System.out.println("Libro actualizado correctamente");
        } catch (Exception e) {
            System.out.println("Error al modificar libro");
        }
        return respuesta;
    }
    
    // Metodo Eliminar libro
    public int Eliminalibro(String id) {
        int respuesta = 0;
        try {
            ps = cn.prepareStatement(" DELETE FROM libro WHERE id = ? ");
            ps.setString(1, id);
            respuesta = ps.executeUpdate();
            System.out.println("Libro eliminado correctamente");
        } catch (Exception e) {
            System.out.println("Error al eliminar libro");
        }
        return respuesta;
    }
    
    /*
    *******************************
    *** ADMINISTRADOR PRESTAMOS ***
    Prestar Libro + Devolver Libro
    *******************************
    */
    
    // Metodo iniciar Prestamo de libro
    public int Prestarlibro(String libro_id, String cedula_uk, String fecha_prestamo) {
        int respuesta = 0;
        try {
            ps = cn.prepareStatement(" INSERT INTO prestamo (libro_id, cedula_uk, fecha_prestamo) VALUES (?,?,?) ");
            ps.setString(1, libro_id);
            ps.setString(2, cedula_uk);
            ps.setString(3, fecha_prestamo);
            respuesta = ps.executeUpdate();
            System.out.println("Prestamo procesado");
        } catch (Exception e) {
            System.out.println("Prestamo fallido");
        }
        return respuesta;
    }
    
    // Metodo Mostrar Lista de Prestamos
    public ArrayList<PrestamosGetSet> Listarprestamos() {
        ArrayList<PrestamosGetSet> respuesta = new ArrayList<>();
        try {
            ps = cn.prepareStatement(" SELECT * FROM prestamo ");
            rs = ps.executeQuery();
            while (rs.next()) {
                PrestamosGetSet prestamo = new PrestamosGetSet();
                prestamo.setId(rs.getString("id"));
                prestamo.setLibro_id(rs.getString("libro_id"));
                prestamo.setCedula_uk(rs.getString("cedula_uk"));
                prestamo.setFecha_prestamo(rs.getString("fecha_prestamo"));
                prestamo.setFecha_devuelto(rs.getString("fecha_devuelto"));
                respuesta.add(prestamo);
            }
        } catch (Exception e) {
        }
        return respuesta;
    }
    
    // Metodo Finalizar Prestamo de libro
    public int Devolverolibro(String fecha_devuelto, String id) {
        int respuesta = 0;
        try {
            ps = cn.prepareStatement(" UPDATE prestamo SET fecha_devuelto = ? WHERE prestamo.id = ? ");
            ps.setString(1, fecha_devuelto);
            ps.setString(2, id);
            respuesta = ps.executeUpdate();
            System.out.println("Devolucion exitosa");
        } catch (Exception e) {
            System.out.println("Devolucion fallida");
        }
        return respuesta;
    }
    
    // Metodo Listar Prestamo por Devolver
    public ArrayList<PrestamosGetSet> Listarpendientes() {
        ArrayList<PrestamosGetSet> respuesta = new ArrayList<>();
        try {
            ps = cn.prepareStatement(" SELECT * FROM prestamo WHERE fecha_devuelto IS NULL ");
            rs = ps.executeQuery();
            while (rs.next()) {
                PrestamosGetSet devolver = new PrestamosGetSet();
                devolver.setId(rs.getString("id"));
                devolver.setLibro_id(rs.getString("libro_id"));
                devolver.setCedula_uk(rs.getString("cedula_uk"));
                devolver.setFecha_prestamo(rs.getString("fecha_prestamo"));
                devolver.setFecha_devuelto(rs.getString("fecha_devuelto"));
                respuesta.add(devolver);
            }
        } catch (Exception e) {
        }
        return respuesta;
    }
    
    /*
    ****************************
    Verificar Usuario en sistema
    ****************************
    */
    
    // Método para verificar si un usuario existe buscando su cedula
    public boolean Usuarioexiste(String cedula) {
        boolean existe = false;
        try {
            ps = cn.prepareStatement(" SELECT COUNT(*) FROM usuario WHERE cedula = ? ");
            ps.setString(1, cedula);
            rs = ps.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                existe = true;
            }
        } catch (SQLException e) {
            System.out.println("Error en la verificación de usuario: " + e.getMessage());
        }
        return existe;
    }
}