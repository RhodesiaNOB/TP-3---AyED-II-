public class IndiceEstudiantes {

    private Estudiante[] tabla;
    private int tamaño;
    private double factorCargaMax;
    private int cantidadActual;

    public IndiceEstudiantes(int tamaño, double factorCargaMax) {
        this.tamaño = tamaño;
        this.factorCargaMax = factorCargaMax;
        this.cantidadActual = 0;
        this.tabla = new Estudiante[tamaño];
    }

    private int hash(String legajo) {
        int suma = 0;
        for (int i = 0; i < legajo.length(); i++) {
            suma += (int) legajo.charAt(i);
        }
        return suma % tamaño;
    }

    public void insertar(Estudiante e) {

        double cargaActual = (double) cantidadActual / tamaño;
        if (cargaActual >= factorCargaMax) {
            System.out.println("ERROR: Tabla llena. No se puede Insertar: " + e.getLegajo());
            return;
        }

        int posicionBase = hash(e.getLegajo());
        int posicion = posicionBase;
        int i = 0;

        while (tabla[posicion] != null) {
            i++;
            posicion = (posicionBase + i * i) % tamaño;
        }
        tabla[posicion] = e;
        cantidadActual++;
        if (i == 0) {
            System.out.println("Insertado '" + e.getLegajo() + "' - Posición " + posicion + " (sin colisión)");
        } else {
            System.out.println("Insertado '" + e.getLegajo() + "' - posición " + posicion + " (colisión resuelta, intentos: " + i + ", último desplazamiento: +" + (i*i) + ")");
        }
    }

    public Estudiante buscar(String legajo) {
        int posicionBase = hash(legajo);
        int posicion = posicionBase;
        int i = 0;

        while (i < tamaño) {
            if (tabla[posicion] == null) {
                return null;
            }
            if (tabla[posicion].getLegajo().equals(legajo)) {
                return tabla[posicion];
            }
            i++;
            posicion = (posicionBase + i * i) % tamaño;
        }
        return null;
    }

    public void mostrarTabla() {
        System.out.println("\n=== TABLA HASH (tamaño: " + tamaño + ") ===");
        for (int i = 0; i < tamaño; i++) {
            if (tabla[i] == null) {
                System.out.println("  [" + i + "] vacío");
            } else {
                System.out.println("  [" + i + "] " + tabla[i].getLegajo() +" - " + tabla[i].getNombre() + " " + tabla[i].getApellido());
            }
        }
        System.out.println("Ocupados: " + cantidadActual + "/" + tamaño);
    }
}