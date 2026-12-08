
    package tecnologiazero.models;

    public class Matricula {
        private Alumno alumno;
        private Curso curso;

        public Matricula(Alumno alumno, Curso curso) {
            this.alumno = alumno;
            this.curso = curso;
        }

        public Alumno getAlumno() { return alumno; }
        public Curso getCurso() { return curso; }

        @Override
        public String toString() {
            return alumno.getNombres() + " → " + curso.getNombre();
        }
    }
