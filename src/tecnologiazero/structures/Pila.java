
    package tecnologiazero.structures;

    import java.util.ArrayList;

    public class Pila<T> {
        private ArrayList<T> datos = new ArrayList<>();

        public void push(T d) { datos.add(d); }

        public T pop() {
            return datos.isEmpty() ? null : datos.remove(datos.size() - 1);
        }

        public T peek() {
            return datos.isEmpty() ? null : datos.get(datos.size() - 1);
        }

        public boolean isEmpty() {
            return datos.isEmpty();
        }

        public int size() {
            return datos.size();
        }
    }
