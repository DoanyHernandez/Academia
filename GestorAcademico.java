import java.util.ArrayList;

public class GestorAcademico {
    private ArrayList<Alumno> listaAlumnos;

    public GestorAcademico() {
        this.listaAlumnos = new ArrayList<>();
    }

    public boolean inscribirAlumno(Alumno nuevoAlumno) {
        if (buscarPorCarnet(nuevoAlumno.getCarnet()) != null) {
            return false;
        }
        listaAlumnos.add(nuevoAlumno);
        return true;
    }

    public Alumno buscarPorCarnet(String carnet) {
        for (Alumno a : listaAlumnos) {
            if (a.getCarnet().equalsIgnoreCase(carnet)) {
                return a;
            }
        }
        return null;
    }

    public void listarAlumnos() {
        if (listaAlumnos.isEmpty()) {
            System.out.println("No hay alumnos inscritos.");
        } else {
            System.out.println("--- Listado de Alumnos ---");
            for (Alumno a : listaAlumnos) {
                System.out.println(a.toString());
            }
        }
    }
}