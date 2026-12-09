public class BusquedaBinariaIterativa {

    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        long inicioTiempo = System.nanoTime();
        int inicio = 0;
        int fin = datos.length - 1;
        int comparaciones = 0;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;

            comparaciones++;
            if (datos[medio] == objetivo) {
                long tiempo = System.nanoTime() - inicioTiempo;
                return new ResultadoBusqueda(medio, comparaciones, tiempo);
            }

            comparaciones++;
            if (datos[medio] < objetivo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        long tiempo = System.nanoTime() - inicioTiempo;
        return new ResultadoBusqueda(-1, comparaciones, tiempo);
    }
}