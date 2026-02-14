public class Alumno extends Persona {
    private String carnet;
    private double promedio;

    public Alumno(String nombre, String carnet, double promedio) {
        super(nombre); // Llamada al constructor del padre
        this.carnet = carnet;
        this.promedio = promedio;
    }

    public String getCarnet() {
        return carnet;
    }

    @Override
    public String toString() {
        return super.toString() + " | Carnet: " + carnet + " | Promedio: " + promedio;
    }
}