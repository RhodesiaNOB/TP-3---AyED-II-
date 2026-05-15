import java.util.ArrayList;

public class Estudiante extends Persona {

    private String carrera;
    private String legajo;
    private ArrayList<Materia> materias;

    public Estudiante(String nombre, String apellido, int edad, String documento, String carrera, String legajo) {
        super(nombre, apellido, edad, documento);
        this.carrera = carrera;
        this.legajo = legajo;
        this.materias = new ArrayList<>();
    }

    public String getCarrera() { 
        return carrera; 
    }
    public void setCarrera(String carrera) { 
        this.carrera = carrera; 
    }

    public String getLegajo() { 
        return legajo; 
    }
    public void setLegajo(String legajo) { 
        this.legajo = legajo; 
    }

    public ArrayList<Materia> getMaterias() { 
        return materias; 
    }

    public void agregarMateria(Materia m) {
        materias.add(m);
    }

    public double calcularPromedioIterativo() {
        if (materias.size() == 0){
            return 0;
        }
        double suma = 0;
        for (int i = 0; i < materias.size(); i++) {
            suma += materias.get(i).getNota();
        }
        return suma / materias.size();
    }

    public static double calcularPromedioRecursivo(ArrayList<Materia> materias, int indice) {
        if (indice == materias.size()){
            return 0;
        }
        return materias.get(indice).getNota() + calcularPromedioRecursivo(materias, indice + 1);
    }

    public String toString() {
        return "Estudiante " + super.toString() +" - Carrera: " + carrera + " - Legajo: " + legajo;
    }
}