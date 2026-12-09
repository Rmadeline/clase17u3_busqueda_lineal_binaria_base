public class BusquedaBinariaRecursiva {

    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        long inicioTiempo = System.nanoTime();
        int[] contador = new int[1];

        int indice = buscarRecursivo(datos, objetivo, 0, datos.length - 1, contador);

        long tiempo = System.nanoTime() - inicioTiempo;
        return new ResultadoBusqueda(indice, contador[0], tiempo);
    }

    @SuppressWarnings("unused")
    private int buscarRecursivo(int[] datos, int objetivo, int inicio, int fin, int[] contador) {
        if (inicio > fin) {
            return -1;
        }

        int medio = inicio + (fin - inicio) / 2;

        contador[0]++;
        if (datos[medio] == objetivo) {
            return medio;
        }

        contador[0]++;
        if (datos[medio] < objetivo) {
            return buscarRecursivo(datos, objetivo, medio + 1, fin, contador);
        } else {
            return buscarRecursivo(datos, objetivo, inicio, medio - 1, contador);
        }
    }
}