
    package tecnologiazero.services;

    import tecnologiazero.utils.ArchivoUtil;

    public class ReporteService {

        public void guardarDatosEnArchivos() {
            try {
                ArchivoUtil.guardarCursos();
                ArchivoUtil.guardarAlumnos();
                ArchivoUtil.guardarMatriculas();
                System.out.println("Datos guardados en carpeta 'salida/'.");
            } catch (Exception e) {
                System.out.println("Error al guardar archivos: " + e.getMessage());
            }
        }
    }
