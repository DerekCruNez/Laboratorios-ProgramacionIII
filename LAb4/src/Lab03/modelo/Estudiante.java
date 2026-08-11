package Lab03.modelo;

// Declaración de la clase pública Estudiante (plantilla o molde para crear objetos)
public class Estudiante {
    private String carnet;

    private String matricula;

    private String carrera;

    public Estudiante(String carnet, String matricula, String carrera) {
        this.carnet = carnet;
        this.matricula = matricula;
        this.carrera = carrera;
    }

    public String getCarnet() {
        return carnet;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getCarrera() {
        return carrera;
    }

    @Override
    public String toString(){
        return carnet + " " + matricula + " " + carrera;
    }



}
