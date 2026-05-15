import java.util.ArrayList;

public class Universidad {

    private ArrayList<Estudiante> estudiantes;
    private ArrayList<Profesor> profesores;
    private ArrayList<Personal> personal;

    private IndiceEstudiantes indice;

    public Universidad() {
        estudiantes = new ArrayList<>();
        profesores = new ArrayList<>();
        personal = new ArrayList<>();
        indice = new IndiceEstudiantes(17, 0.7);
    }

    public void agregarEstudiante(Estudiante e) {
        estudiantes.add(e);
        indice.insertar(e);
    }

    public void agregarProfesor(Profesor p) { 
        profesores.add(p); 
    }
    public void agregarPersonal(Personal p) { 
        personal.add(p); 
    }

    public ArrayList<Estudiante> getEstudiantes() { 
        return estudiantes; 
    }

    public Estudiante buscarPorLegajo(String legajo) {
        return indice.buscar(legajo);
    }

    public void mostrarIndice() {
        indice.mostrarTabla();
    }

    public void listarTodos() {
        System.out.println("\nTODOS LOS MIEMBROS");
        for (int i = 0; i < estudiantes.size(); i++){
            System.out.println(estudiantes.get(i));
        }
        for (int i = 0; i < profesores.size(); i++){
            System.out.println(profesores.get(i));
        }
        for (int i = 0; i < personal.size(); i++) {
            System.out.println(personal.get(i));
        }
    }

    public int contarPorCarreraIterativo(String carrera) {
        int contador = 0;
        for (int i = 0; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).getCarrera().equals(carrera)){
                contador++;
            }
        }
        return contador;
    }

    public static int contarPorCarreraRecursivo(ArrayList<Estudiante> lista, String carrera, int indice) {
        if (indice == lista.size()){
            return 0;
        }
        int esDeLaCarrera = lista.get(indice).getCarrera().equals(carrera) ? 1 : 0;
        return esDeLaCarrera + contarPorCarreraRecursivo(lista, carrera, indice + 1);
    }

    public static Estudiante buscarIterativo(ArrayList<Estudiante> lista, String documento) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getDocumento().equals(documento)){
                return lista.get(i);
            }
        }
        return null;
    }

    public static Estudiante buscarRecursivo(ArrayList<Estudiante> lista, String documento, int indice) {
        if (indice == lista.size()){
            return null;
        }
        if (lista.get(indice).getDocumento().equals(documento)){
            return lista.get(indice);
        }
        return buscarRecursivo(lista, documento, indice + 1);
    }

    public static void ordenarPorApellido(ArrayList<Estudiante> lista) {
        int n = lista.size();
        for (int i = 0; i < n - 1; i++) {
            int minimo = i;
            for (int j = i + 1; j < n; j++) {
                if (lista.get(j).getApellido().compareTo(lista.get(minimo).getApellido()) < 0) {
                    minimo = j;
                }
            }
            if (minimo != i) {
                Estudiante temp = lista.get(i);
                lista.set(i, lista.get(minimo));
                lista.set(minimo, temp);
            }
        }
    }

    public static int busquedaBinaria(ArrayList<Estudiante> lista, String apellido) {
        int izquierda = 0;
        int derecha = lista.size() - 1;
        while (izquierda <= derecha) {
            int medio = (izquierda + derecha) / 2;
            int comparacion = lista.get(medio).getApellido().compareTo(apellido);
            if (comparacion == 0){
                return medio;
            } else if (comparacion < 0) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }
        return -1;
    }
}