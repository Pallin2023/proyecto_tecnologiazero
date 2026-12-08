
    package tecnologiazero;

    import java.util.Scanner;
    import tecnologiazero.models.Curso;
    import tecnologiazero.models.Alumno;
    import tecnologiazero.services.CursoService;
    import tecnologiazero.services.MatriculaService;
    import tecnologiazero.services.ReporteService;
    import tecnologiazero.utils.DataBaseMock;
    import tecnologiazero.structures.Pila;
    import tecnologiazero.structures.Cola;
    import tecnologiazero.structures.ArbolBinario;

    public class Main {

        // Códigos ANSI para colores (funciona en muchas consolas, incluido VS Code)
        public static final String RESET = "\u001B[0m";
        public static final String ROJO = "\u001B[31m";
        public static final String VERDE = "\u001B[32m";
        public static final String AMARILLO = "\u001B[33m";
        public static final String AZUL = "\u001B[34m";
        public static final String CIAN = "\u001B[36m";

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            CursoService cursoService = new CursoService();
            MatriculaService matriculaService = new MatriculaService();
            ReporteService reporteService = new ReporteService();

            Pila<String> pila = new Pila<>();
            Cola<String> cola = new Cola<>();
            ArbolBinario arbol = new ArbolBinario();

            int opcion = -1;

            mostrarBanner();

            do {
                mostrarMenuPrincipal();
                System.out.print(AMARILLO + "Seleccione una opción: " + RESET);

                try {
                    opcion = Integer.parseInt(sc.nextLine());
                } catch (Exception e) {
                    System.out.println(ROJO + "Error: Debe ingresar un número válido." + RESET);
                    continue;
                }

                switch (opcion) {

                    case 1:
                        // Registrar curso con validaciones
                        String nombre;
                        do {
                            System.out.print("Nombre del curso: ");
                            nombre = sc.nextLine().trim();
                            if (nombre.isEmpty())
                                System.out.println(ROJO + "El nombre no puede estar vacío." + RESET);
                        } while (nombre.isEmpty());

                        int horas = -1;
                        while (horas <= 0) {
                            try {
                                System.out.print("Horas (número positivo): ");
                                horas = Integer.parseInt(sc.nextLine());
                            } catch (Exception e) {
                                System.out.println(ROJO + "Ingrese un número válido." + RESET);
                                horas = -1;
                            }
                            if (horas <= 0)
                                System.out.println(ROJO + "El número debe ser mayor a 0." + RESET);
                        }

                        Curso c = new Curso(nombre, horas);
                        cursoService.registrarCurso(c);
                        break;

                    case 2:
                        cursoService.listarCursos();
                        break;

                    case 3:
                        registrarAlumno(sc, matriculaService);
                        break;

                    case 4:
                        matriculaService.procesarMatricula(sc);
                        break;

                    case 5:
                        matriculaService.listarMatriculas();
                        break;

                    case 6:
                        operarPila(sc, pila);
                        break;

                    case 7:
                        operarCola(sc, cola);
                        break;

                    case 8:
                        System.out.println(AZUL + "\nÁrbol de cursos (orden alfabético):" + RESET);
                        
                        arbol.limpiar();
                        for (Curso cu : DataBaseMock.cursos)
                            arbol.insertar(cu.getNombre());
                        arbol.mostrarEnOrden();
                        break;

                    case 9:
                        reporteService.guardarDatosEnArchivos();
                        break;

                    case 0:
                        System.out.println(VERDE + "Saliendo del sistema... ¡Gracias!" + RESET);
                        break;

                    default:
                        System.out.println(ROJO + "Opción inválida." + RESET);
                }

            } while (opcion != 0);

            sc.close();
        }

        private static void mostrarBanner() {
            System.out.println(CIAN +
                "========================================\n" +
                "     INSTITUTO TECNOLOGÍA ZERO\n" +
                "  Sistema de Matrículas - Consola PRO\n" +
                "========================================" + RESET);
        }

        private static void mostrarMenuPrincipal() {
            System.out.println(AZUL + "\n========= MENÚ PRINCIPAL =========" + RESET);
            System.out.println("1. Registrar curso");
            System.out.println("2. Listar cursos");
            System.out.println("3. Registrar alumno");
            System.out.println("4. Matricular alumno en curso");
            System.out.println("5. Listar matrículas");
            System.out.println("6. Operar Pila (ejemplo estructura)");
            System.out.println("7. Operar Cola (ejemplo estructura)");
            System.out.println("8. Mostrar árbol de cursos");
            System.out.println("9. Guardar datos en archivos .txt");
            System.out.println("0. Salir");
        }

        private static void registrarAlumno(Scanner sc, MatriculaService matriculaService) {
            String nom;
            do {
                System.out.print("Nombres del alumno: ");
                nom = sc.nextLine().trim();
                if (nom.isEmpty())
                    System.out.println(ROJO + "El nombre no puede estar vacío." + RESET);
            } while (nom.isEmpty());

            String correo;
            do {
                System.out.print("Correo del alumno: ");
                correo = sc.nextLine().trim();
                if (!correo.contains("@") || !correo.contains(".")) {
                    System.out.println(ROJO + "Correo inválido." + RESET);
                    correo = "";
                }
            } while (correo.isEmpty());

            Alumno a = new Alumno(nom, correo);
            matriculaService.registrarAlumno(a);
        }

        private static void operarPila(Scanner sc, Pila<String> pila) {
            System.out.println(AZUL + "\n--- DEMO PILA (LIFO) ---" + RESET);
            System.out.print("Ingrese un texto para apilar: ");
            String dato = sc.nextLine();
            pila.push(dato);
            System.out.println(VERDE + "Dato apilado. Tope actual: " + pila.peek() + RESET);
        }

        private static void operarCola(Scanner sc, Cola<String> cola) {
            System.out.println(AZUL + "\n--- DEMO COLA (FIFO) ---" + RESET);
            System.out.print("Ingrese un texto para encolar: ");
            String dato = sc.nextLine();
            cola.encolar(dato);
            System.out.println(VERDE + "Dato encolado. Siguiente en salir: " + cola.peek() + RESET);
        }
    }
