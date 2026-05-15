import java.util.ArrayList;

public class Profesor extends Persona {

    private String especialidad;
    private int añosDeExp;
    private ArrayList<Materia> materiasAsignadas;

    public Profesor(String nombre, String apellido, int edad, String documento, String especialidad, int añosDeExp){
        super(nombre, apellido, edad, documento);
        this.especialidad = especialidad;
        this.añosDeExp = añosDeExp;
        this.materiasAsignadas = new ArrayList<>();
    }

    public String getEspecialidad(){ 
        return especialidad; 
    }
    public int getAñosDeExp(){ 
        return añosDeExp; 
    }

    public void asignarMateria(Materia m){
        materiasAsignadas.add(m);
    }
    public String toString(){
        return "Profesor: " + super.toString() + " - Especialidad: " + especialidad + " - Experiencia: " + añosDeExp + " años";
    }
}