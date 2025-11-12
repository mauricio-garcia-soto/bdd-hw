import java.time.LocalDate;

public class Estudiante {
    String nombre;
    String apellido;
    int id_casa;
    int anyo_curso;
    LocalDate fecha_nacimiento;

    public Estudiante(String nombre, String apellido, int id_casa, int anyo_curso, LocalDate fecha_nacimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.id_casa = id_casa;
        this.anyo_curso = anyo_curso;
        this.fecha_nacimiento = fecha_nacimiento;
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

    public int getId_casa() {
        return id_casa;
    }

    public void setId_casa(int id_casa) {
        this.id_casa = id_casa;
    }

    public int getAnyo_curso() {
        return anyo_curso;
    }

    public void setAnyo_curso(int anyo_curso) {
        this.anyo_curso = anyo_curso;
    }

    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }
}
