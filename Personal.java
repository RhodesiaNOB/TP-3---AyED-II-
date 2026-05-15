public class Personal extends Persona {

    private String departamento;
    private String puesto;
    private String fechaIngreso;

    public Personal(String nombre, String apellido, int edad, String documento, String departamento, String puesto, String fechaIngreso) {
        super(nombre, apellido, edad, documento);
        this.departamento = departamento;
        this.puesto = puesto;
        this.fechaIngreso = fechaIngreso;
    }

    public String getDepartamento(){ 
        return departamento; 
    }
    public String getPuesto(){ 
        return puesto; 
    }
    public String getFechaIngreso(){ 
        return fechaIngreso; 
    }

    public String toString(){
        return "Personal: " + super.toString() + " - Departamento: " + departamento + " - Puesto: " + puesto;
    }
}