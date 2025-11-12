public class Asignatura {
    String nombre_asignatura;
    String aula;
    Boolean obligatoria;

    public Asignatura(String nombre_asignatura, String aula, Boolean obligatoria) {
        this.nombre_asignatura = nombre_asignatura;
        this.aula = aula;
        this.obligatoria = obligatoria;
    }

    public String getNombre_asignatura() {
        return nombre_asignatura;
    }

    public void setNombre_asignatura(String nombre_asignatura) {
        this.nombre_asignatura = nombre_asignatura;
    }

    public String getAula() {
        return aula;
    }

    public void setAula(String aula) {
        this.aula = aula;
    }

    public Boolean getObligatoria() {
        return obligatoria;
    }

    public void setObligatoria(Boolean obligatoria) {
        this.obligatoria = obligatoria;
    }
}
