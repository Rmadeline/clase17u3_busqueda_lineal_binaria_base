public class BusquedaLineal {

    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        long inicioTiempo = System.nanoTime();
        int comparaciones = 0;

        for (int i = 0; i < datos.length; i++) {
            comparaciones++;
            if (datos[i] == objetivo) {
                long tiempo = System.nanoTime() - inicioTiempo;
                return new ResultadoBusqueda(i, comparaciones, tiempo);
            }
        }

        long tiempo = System.nanoTime() - inicioTiempo;
        return new ResultadoBusqueda(-1, comparaciones, tiempo);
    }
}
