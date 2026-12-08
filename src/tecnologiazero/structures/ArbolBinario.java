
    package tecnologiazero.structures;

    public class ArbolBinario {

        class Nodo {
            String valor;
            Nodo izq, der;
            Nodo(String v) { valor = v; }
        }

        private Nodo raiz;

        public void insertar(String v) {
            raiz = insertarRec(raiz, v);
        }

        private Nodo insertarRec(Nodo n, String v) {
            if (n == null) return new Nodo(v);
            if (v.compareToIgnoreCase(n.valor) < 0)
                n.izq = insertarRec(n.izq, v);
            else
                n.der = insertarRec(n.der, v);
            return n;
        }

        public void mostrarEnOrden() {
            mostrar(raiz);
        }

        private void mostrar(Nodo n) {
            if (n != null) {
                mostrar(n.izq);
                System.out.println("- " + n.valor);
                mostrar(n.der);
            }
        }

        public void limpiar() {
            raiz = null;
        }
    }
