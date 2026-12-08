
    package tecnologiazero.utils;

    import java.io.File;
    import java.io.FileWriter;
    import java.io.IOException;
    import tecnologiazero.models.*;

    public class ArchivoUtil {

        private static final String CARPETA = "salida";

        private static void asegurarCarpeta() {
            File f = new File(CARPETA);
            if (!f.exists()) {
                f.mkdirs();
            }
        }

        public static void guardarCursos() throws IOException {
            asegurarCarpeta();
            FileWriter fw = new FileWriter(CARPETA + "/cursos.txt", false);
            for (Curso c : DataBaseMock.cursos) {
                fw.write(c.toString() + System.lineSeparator());
            }
            fw.close();
        }

        public static void guardarAlumnos() throws IOException {
            asegurarCarpeta();
            FileWriter fw = new FileWriter(CARPETA + "/alumnos.txt", false);
            for (Alumno a : DataBaseMock.alumnos) {
                fw.write(a.toString() + System.lineSeparator());
            }
            fw.close();
        }

        public static void guardarMatriculas() throws IOException {
            asegurarCarpeta();
            FileWriter fw = new FileWriter(CARPETA + "/matriculas.txt", false);
            for (Matricula m : DataBaseMock.matriculas) {
                fw.write(m.toString() + System.lineSeparator());
            }
            fw.close();
        }
    }
