public class AlumnoCursoDTO {
        private String nombre;
        private Integer edad;
        private String cursoNombre;

        public AlumnoCursoDTO(String nombre, Integer edad, String cursoNombre) {
            this.nombre = nombre;
            this.edad = edad;
            this.cursoNombre = cursoNombre;
        }

        @Override
        public String toString() {
            return "AlumnoCursoDTO{" +
                    "nombre='" + nombre + '\'' +
                    ", edad=" + edad +
                    ", cursoNombre='" + cursoNombre + '\'' +
                    '}';
        }
    }

