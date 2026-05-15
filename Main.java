import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Universidad uni = new Universidad();

        System.out.println("CARGANDO ESTUDIANTES DE PRUEBA");

        Estudiante e1 = new Estudiante("Juan", "Pérez", 20, "DOC001", "Sistemas", "AA12");
        e1.agregarMateria(new Materia("Matemática", 8.5));
        e1.agregarMateria(new Materia("Programación", 9.0));
        uni.agregarEstudiante(e1);

        Estudiante e2 = new Estudiante("Ana", "López", 22, "DOC002", "Sistemas", "BB34");
        e2.agregarMateria(new Materia("Física", 7.0));
        uni.agregarEstudiante(e2);

        Estudiante e3 = new Estudiante("Luis", "García", 21, "DOC003", "Civil", "ZZ00");
        e3.agregarMateria(new Materia("Resistencia", 6.5));
        uni.agregarEstudiante(e3);

        Estudiante e4 = new Estudiante("María", "Torres", 23, "DOC004", "Sistemas", "CC56");
        e4.agregarMateria(new Materia("Base de Datos", 9.5));
        uni.agregarEstudiante(e4);

        Estudiante e5 = new Estudiante("Maxi", "Rodriguez", 24, "DOC005", "Civil", "NOB74");
        e5.agregarMateria(new Materia("Fulbo", 7.5));
        uni.agregarEstudiante(e5);

        uni.mostrarIndice();

        System.out.println("\nPRUEBA DE BÚSQUEDA POR LEGAJO");

        String[] legajosPrueba = {"AA12", "BB34", "CC56", "NOB74"};
        for (int i = 0; i < legajosPrueba.length; i++) {
            Estudiante encontrado = uni.buscarPorLegajo(legajosPrueba[i]);
            if (encontrado != null) {
                System.out.println("Buscar '" + legajosPrueba[i] + "' - Encontrado: " + encontrado.getNombre() + " " + encontrado.getApellido());
            } else {
                System.out.println("Buscar '" + legajosPrueba[i] + "' - ERROR: No encontrado.");
            }
        }

        //menú interactivo
        int opcion;
        do {
            System.out.println("\n=== UNIVERSIDAD ===");
            System.out.println("Ingrese 1 para Agregar Estudiante");
            System.out.println("Ingrese 2 para Agregar Profesor");
            System.out.println("Ingrese 3 para Agregar Personal");
            System.out.println("Ingrese 4 para Listar todos");
            System.out.println("Ingrese 5 para Contar estudiantes por carrera");
            System.out.println("Ingrese 6 para Buscar estudiante por documento");
            System.out.println("Ingrese 7 para Ordenar estudiantes por apellido");
            System.out.println("Ingrese 8 para  Buscar estudiante por apellido (binaria)");
            System.out.println("Ingrese 9 para  Buscar estudiante por legajo (hash)");
            System.out.println("Ingrese 10 para Ver tabla hash");
            System.out.println("Ingrese 0 para Salir del Programa");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nomE = scanner.nextLine();
                    System.out.print("Apellido: ");
                    String apeE = scanner.nextLine();
                    System.out.print("Edad: ");
                    int edadE = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Documento: ");
                    String docE = scanner.nextLine();
                    System.out.print("Carrera: ");
                    String carrera = scanner.nextLine();
                    System.out.print("Legajo (ej: AB12): ");
                    String legajo = scanner.nextLine();

                    Estudiante e = new Estudiante(nomE, apeE, edadE, docE, carrera, legajo);

                    System.out.print("¿Cuántas materias tiene? ");
                    int cantMat = scanner.nextInt();
                    scanner.nextLine();
                    for (int i = 0; i < cantMat; i++) {
                        System.out.print("Nombre materia " + (i + 1) + ": ");
                        String nomM = scanner.nextLine();
                        System.out.print("Nota: ");
                        double nota = scanner.nextDouble();
                        scanner.nextLine();
                        e.agregarMateria(new Materia(nomM, nota));
                    }

                    uni.agregarEstudiante(e);
                    System.out.println("Estudiante agregado con ÉXITO.");
                    break;

                case 2:
                    System.out.print("Nombre: ");
                    String nomP = scanner.nextLine();
                    System.out.print("Apellido: ");
                    String apeP = scanner.nextLine();
                    System.out.print("Edad: ");
                    int edadP = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Documento: ");
                    String docP = scanner.nextLine();
                    System.out.print("Especialidad: ");
                    String esp = scanner.nextLine();
                    System.out.print("Años de experiencia: ");
                    int anos = scanner.nextInt();
                    scanner.nextLine();

                    uni.agregarProfesor(new Profesor(nomP, apeP, edadP, docP, esp, anos));
                    System.out.println("Profesor agregado con ÉXITO.");
                    break;

                case 3:
                    System.out.print("Nombre: ");
                    String nomPer = scanner.nextLine();
                    System.out.print("Apellido: ");
                    String apePer = scanner.nextLine();
                    System.out.print("Edad: ");
                    int edadPer = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Documento: ");
                    String docPer = scanner.nextLine();
                    System.out.print("Departamento: ");
                    String depto = scanner.nextLine();
                    System.out.print("Puesto: ");
                    String puesto = scanner.nextLine();
                    System.out.print("Fecha de ingreso: ");
                    String fecha = scanner.nextLine();

                    uni.agregarPersonal(new Personal(nomPer, apePer, edadPer, docPer, depto, puesto, fecha));
                    System.out.println("Personal agregado con ÉXITO.");
                    break;

                case 4:
                    uni.listarTodos();
                    break;
                case 5:
                    System.out.print("Ingrese la Carrera que desea Buscar: ");
                    String carreraFiltro = scanner.nextLine();
                    System.out.println("Iterativo: " + uni.contarPorCarreraIterativo(carreraFiltro));
                    System.out.println("Recursivo: " + Universidad.contarPorCarreraRecursivo(uni.getEstudiantes(), carreraFiltro, 0));
                    break;
                case 6:
                    System.out.print("Ingrese el Documento que desea Buscar: ");
                    String docBuscar = scanner.nextLine();
                    Estudiante porDoc = Universidad.buscarRecursivo(uni.getEstudiantes(), docBuscar, 0);
                    if (porDoc != null) {
                        System.out.println("Encontrado: " + porDoc);
                        if (porDoc.getMaterias().size() > 0) {
                            System.out.println("Promedio iterativo: " + porDoc.calcularPromedioIterativo());
                            double suma = Estudiante.calcularPromedioRecursivo(porDoc.getMaterias(), 0);
                            System.out.println("Promedio recursivo: " + (suma / porDoc.getMaterias().size()));
                        }
                    } else {
                        System.out.println("ERROR: Documento no encontrado.");
                    }
                    break;
                case 7:
                    Universidad.ordenarPorApellido(uni.getEstudiantes());
                    System.out.println("\n=== ESTUDIANTES ORDENADOS POR APELLIDO ===");
                    for (int i = 0; i < uni.getEstudiantes().size(); i++) {
                        System.out.println(uni.getEstudiantes().get(i));
                    }
                    break;

                case 8:
                    System.out.println("(Para que la búsqueda binaria funcione, debe haber ordenado antes con la opción 7)");
                    System.out.print("Ingrese el Apellido que desesa Buscar: ");
                    String apeBuscar = scanner.nextLine();
                    int pos = Universidad.busquedaBinaria(uni.getEstudiantes(), apeBuscar);
                    if (pos != -1) {
                        System.out.println("Encontrado: " + uni.getEstudiantes().get(pos));
                    } else {
                        System.out.println("ERROR: Apellido no encontrado.");
                    }
                    break;

                case 9:
                    System.out.print("Ingrese el Legajo que desea Buscar: ");
                    String legajoBuscar = scanner.nextLine();
                    Estudiante porLegajo = uni.buscarPorLegajo(legajoBuscar);
                    if (porLegajo != null) {
                        System.out.println("Encontrado: " + porLegajo);
                    } else {
                        System.out.println("ERROR: Legajo no encontrado.");
                    }
                    break;
                case 10:
                    uni.mostrarIndice();
                    break;
                case 0:
                    System.out.println("Saliendo del Programa.");
                    break;
                default:
                    System.out.println("Opción Inválida. Inténtelo Nuevamente");
                    break;
            }
        } while (opcion != 0);
        scanner.close();
    }
}