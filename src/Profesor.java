import java.time.LocalDate;

public class Profesor {
    String nombre;
    String apellido;
    int id_asignatura;
    LocalDate fecha_inicio;

    public Profesor(String nombre, String apellido, int id_asignatura, LocalDate fecha_inicio) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.id_asignatura = id_asignatura;
        this.fecha_inicio = fecha_inicio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getId_asignatura() {
        return id_asignatura;
    }

    public void setId_asignatura(int id_asignatura) {
        this.id_asignatura = id_asignatura;
    }

    public LocalDate getFecha_inicio() {
        return fecha_inicio;
    }

    public void setFecha_inicio(LocalDate fecha_inicio) {
        this.fecha_inicio = fecha_inicio;
    }
}
