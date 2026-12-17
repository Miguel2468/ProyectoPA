import java.util.Arrays;

public class Algoritmos {

 
    public static Objeto[] mergeSort(Objeto[] v) {
        if (v.length <= 1) return v;                                  
        int mitad = v.length / 2;
        Objeto[] izq = mergeSort(Arrays.copyOfRange(v, 0, mitad));     
        Objeto[] der = mergeSort(Arrays.copyOfRange(v, mitad, v.length));

        Objeto[] res = new Objeto[v.length];                           
        int i = 0, j = 0, k = 0;
        while (i < izq.length && j < der.length) {
            if (izq[i].ratio() >= der[j].ratio()) res[k++] = izq[i++];
            else res[k++] = der[j++];
        }
        while (i < izq.length) res[k++] = izq[i++];
        while (j < der.length) res[k++] = der[j++];
        return res;
    }

 
    private static Objeto[] bObjetos;
    private static int bCapacidad;
    private static boolean[] bActual, bMejor;
    private static int bMejorUtilidad;
    private static long bNodos;
    private static boolean bPasos;

    public static Resultado backtracking(Objeto[] objetos, int capacidad, boolean pasos) {
        long inicio = System.nanoTime();
        bObjetos = objetos;
        bCapacidad = capacidad;
        bActual = new boolean[objetos.length];
        bMejor = new boolean[objetos.length];
        bMejorUtilidad = 0;
        bNodos = 0;
        bPasos = pasos;
        explorar(0, 0, 0);
        return new Resultado("Backtracking (exacto)", objetos, bMejor, bNodos, inicio);
    }

    private static void explorar(int i, int peso, int utilidad) {
        bNodos++;
        if (utilidad > bMejorUtilidad) {                       
            bMejorUtilidad = utilidad;
            for (int k = 0; k < bMejor.length; k++) bMejor[k] = bActual[k];
            if (bPasos) System.out.println("Nodo " + bNodos + ": mejor solución hasta ahora -> utilidad "
                    + utilidad + ", peso " + peso + " g");
        }
        if (i == bObjetos.length) return;                      

        if (peso + bObjetos[i].getPeso() <= bCapacidad) {
            bActual[i] = true;
            explorar(i + 1, peso + bObjetos[i].getPeso(), utilidad + bObjetos[i].getUtilidad());
            bActual[i] = false;                                
        }
        explorar(i + 1, peso, utilidad);
    }

   
    public static Resultado voraz(Objeto[] objetos, int capacidad, boolean pasos) {
        long inicio = System.nanoTime();
        Objeto[] ord = mergeSort(objetos);
        boolean[] elegido = new boolean[ord.length];
        int libre = capacidad;
        long operaciones = 0;

        if (pasos) System.out.println("Objetos ordenados de mayor a menor utilidad/peso. Capacidad: " + capacidad + " g");
        for (int i = 0; i < ord.length; i++) {
            operaciones++;
            String ratio = String.format("%.4f", ord[i].ratio());
            if (ord[i].getPeso() <= libre) {
                elegido[i] = true;
                libre -= ord[i].getPeso();
                if (pasos) System.out.println("Se mete " + ord[i].getNombre() + " (ratio " + ratio + "). Quedan " + libre + " g");
            } else {
                if (pasos) System.out.println("Se descarta " + ord[i].getNombre() + " (ratio " + ratio + "): no cabe");
            }
        }
        return new Resultado("Voraz (utilidad/peso)", ord, elegido, operaciones, inicio);
    }

   
    public static Resultado vorazMasLocal(Objeto[] objetos, int capacidad, boolean pasos) {
        long inicio = System.nanoTime();
        Resultado base = voraz(objetos, capacidad, pasos);
        if (pasos) System.out.println("--- Fin del voraz. Empieza la búsqueda local ---");

        Objeto[] ord = base.objetos;
        boolean[] elegido = base.elegido.clone();
        int peso = base.pesoTotal;
        long operaciones = base.operaciones;
        int n = ord.length;

        boolean mejora = true;
        int iteracion = 0;
        while (mejora) {
            mejora = false;
            int mejorGanancia = 0, quitar = -1, poner = -1;

            for (int j = 0; j < n; j++) {
                if (elegido[j]) continue;                      
                operaciones++;

                if (peso + ord[j].getPeso() <= capacidad && ord[j].getUtilidad() > mejorGanancia) {
                    mejorGanancia = ord[j].getUtilidad();
                    quitar = -1;
                    poner = j;
                }

                for (int i = 0; i < n; i++) {
                    if (!elegido[i]) continue;
                    operaciones++;
                    int ganancia = ord[j].getUtilidad() - ord[i].getUtilidad();
                    if (peso - ord[i].getPeso() + ord[j].getPeso() <= capacidad && ganancia > mejorGanancia) {
                        mejorGanancia = ganancia;
                        quitar = i;
                        poner = j;
                    }
                }
            }

            if (poner != -1) {                                 
                iteracion++;
                if (quitar != -1) {
                    elegido[quitar] = false;
                    peso -= ord[quitar].getPeso();
                    if (pasos) System.out.println("Mejora " + iteracion + ": sale " + ord[quitar].getNombre()
                            + ", entra " + ord[poner].getNombre() + " (+" + mejorGanancia + " de utilidad)");
                } else {
                    if (pasos) System.out.println("Mejora " + iteracion + ": se añade " + ord[poner].getNombre()
                            + " (+" + mejorGanancia + " de utilidad)");
                }
                elegido[poner] = true;
                peso += ord[poner].getPeso();
                mejora = true;
            }
        }
        if (pasos) System.out.println("Ningún movimiento mejora más. Mejoras aplicadas: " + iteracion);
        return new Resultado("Voraz + búsqueda local", ord, elegido, operaciones, inicio);
    }
}
