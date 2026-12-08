\
    package tecnologiazero.services;

    import tecnologiazero.models.Curso;
    import tecnologiazero.utils.DataBaseMock;

    public class CursoService {

        public void registrarCurso(Curso c) {
            DataBaseMock.cursos.add(c);
            System.out.println("Curso registrado: " + c.getNombre());
        }

        public void listarCursos() {
            System.out.println("\nCursos registrados:");
            if (DataBaseMock.cursos.isEmpty()) {
                System.out.println("  (ningún curso aún)");
                return;
            }
            int i = 0;
            for (Curso c : DataBaseMock.cursos) {
                System.out.println("  " + (i++) + ". " + c);
            }
        }
    }
