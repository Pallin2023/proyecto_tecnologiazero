
    package tecnologiazero.models;

    public class Alumno {
        private String nombres;
        private String correo;

        public Alumno(String nombres, String correo) {
            this.nombres = nombres;
            this.correo = correo;
        }

        public String getNombres() { return nombres; }
        public String getCorreo() { return correo; }

        @Override
        public String toString() {
            return nombres + " <" + correo + ">";
        }
    }
