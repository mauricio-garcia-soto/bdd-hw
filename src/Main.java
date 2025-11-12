import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Asignatura arte_Muggle= new Asignatura("arte_Muggle","aula_32",false);
        Profesor albus_Dumbledore= new Profesor("Albus","Dumbeldore",5, LocalDate.now());
    }
   public static Profesor crearProfesor(Connection conexion, Asignatura asignatura, Profesor profesor) {
        try {


            String consulta1 = "INSERT INTO Asignatura (nombre_asignatura, aula, obligatoria) VALUES (?, ?, ?)";
            PreparedStatement stm1 = conexion.prepareStatement(consulta1, Statement.RETURN_GENERATED_KEYS);
            stm1.setString(1, asignatura.getNombre_asignatura());
            stm1.setString(2, asignatura.getAula());
            stm1.setBoolean(3, asignatura.getObligatoria());
            stm1.executeUpdate();

            String consulta2= "INSERT INTO PROFESOR(nombre,apellido,id_asignatura,fecha_entrada) Values (?,?,?,?)";
            PreparedStatement stm2= conexion.prepareStatement(consulta2, Statement.RETURN_GENERATED_KEYS);
            stm2.setString(1, profesor.getNombre());
            stm2.setString(2, profesor.getApellido());
            stm2.setInt(3,profesor.getId_asignatura());
            stm2.setDate(4, Date.valueOf(profesor.fecha_inicio));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


   }
}