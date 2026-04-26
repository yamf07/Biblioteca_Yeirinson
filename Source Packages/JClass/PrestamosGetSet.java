package clases;

public class PrestamosGetSet {

    String id;
    String Libro_id;
    String cedula_uk;
    String fecha_prestamo;
    String fecha_devuelto;
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLibro_id() {
        return Libro_id;
    }

    public void setLibro_id(String Libro_id) {
        this.Libro_id = Libro_id;
    }

    public String getCedula_uk() {
        return cedula_uk;
    }

    public void setCedula_uk(String cedula_uk) {
        this.cedula_uk = cedula_uk;
    }

    public String getFecha_prestamo() {
        return fecha_prestamo;
    }

    public void setFecha_prestamo(String fecha_prestamo) {
        this.fecha_prestamo = fecha_prestamo;
    }

    public String getFecha_devuelto() {
        return fecha_devuelto;
    }

    public void setFecha_devuelto(String fecha_devuelto) {
        this.fecha_devuelto = fecha_devuelto;
    }
}