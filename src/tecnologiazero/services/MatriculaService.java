
    package tecnologiazero.services;

    import java.util.Scanner;
    import tecnologiazero.models.Alumno;
    import tecnologiazero.models.Curso;
    import tecnologiazero.models.Matricula;
    import tecnologiazero.utils.DataBaseMock;

    public class MatriculaService {

        public void registrarAlumno(Alumno a) {
            DataBaseMock.alumnos.add(a);
            System.out.println("Alumno registrado: " + a.getNombres());
        }

        public void procesarMatricula(Scanner sc) {
            if (DataBaseMock.alumnos.isEmpty()) {
                System.out.println("No hay alumnos registrados.");
                return;
            }
            if (DataBaseMock.cursos.isEmpty()) {
                System.out.println("No hay cursos registrados.");
                return;
            }

            System.out.println("\nSeleccione alumno:");
            for (int i = 0; i < DataBaseMock.alumnos.size(); i++) {
                System.out.println("  " + i + ". " + DataBaseMock.alumnos.get(i).getNombres());
            }
            int iA = leerIndice(sc, DataBaseMock.alumnos.size());

            System.out.println("\nSeleccione curso:");
            for (int i = 0; i < DataBaseMock.cursos.size(); i++) {
                System.out.println("  " + i + ". " + DataBaseMock.cursos.get(i).getNombre());
            }
            int iC = leerIndice(sc, DataBaseMock.cursos.size());

            Alumno a = DataBaseMock.alumnos.get(iA);
            Curso c = DataBaseMock.cursos.get(iC);

            Matricula m = new Matricula(a, c);
            DataBaseMock.matriculas.add(m);
            System.out.println("Matrícula registrada correctamente.");
        }

        private int leerIndice(Scanner sc, int max) {
            int idx = -1;
            while (idx < 0 || idx >= max) {
                try {
                    System.out.print("Ingrese número: ");
                    idx = Integer.parseInt(sc.nextLine());
                } catch (Exception e) {
                    System.out.println("Valor inválido.");
                    idx = -1;
                }
                if (idx < 0 || idx >= max)
                    System.out.println("Índice fuera de rango.");
            }
            return idx;
        }

        public void listarMatriculas() {
            System.out.println("\nMatrículas registradas:");
            if (DataBaseMock.matriculas.isEmpty()) {
                System.out.println("  (ninguna matrícula aún)");
                return;
            }
            int i = 0;
            for (Matricula m : DataBaseMock.matriculas) {
                System.out.println("  " + (i++) + ". " + m);
            }
        }
    }
