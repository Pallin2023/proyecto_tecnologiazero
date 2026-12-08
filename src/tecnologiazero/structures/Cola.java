
    package tecnologiazero.structures;

    import java.util.LinkedList;

    public class Cola<T> {
        private LinkedList<T> datos = new LinkedList<>();

        public void encolar(T d) { datos.addLast(d); }

        public T desencolar() {
            return datos.isEmpty() ? null : datos.removeFirst();
        }

        public T peek() {
            return datos.isEmpty() ? null : datos.getFirst();
        }

        public boolean isEmpty() {
            return datos.isEmpty();
        }

        public int size() {
            return datos.size();
        }
    }
