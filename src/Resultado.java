public class Resultado {
    public String algoritmo;
    public Objeto[] objetos;   
    public boolean[] elegido;  
    public int pesoTotal = 0;
    public int utilidadTotal = 0;
    public long operaciones;   
    public double tiempoMs;

    public Resultado(String algoritmo, Objeto[] objetos, boolean[] elegido, long operaciones, long inicioNanos) {
        this.algoritmo = algoritmo;
        this.objetos = objetos;
        this.elegido = elegido;
        this.operaciones = operaciones;
        for (int i = 0; i < objetos.length; i++) {
            if (elegido[i]) {
                pesoTotal += objetos[i].getPeso();
                utilidadTotal += objetos[i].getUtilidad();
            }
        }
        this.tiempoMs = (System.nanoTime() - inicioNanos) / 1000000.0;
    }

    public void mostrar() {
        System.out.println("--- Solución de: " + algoritmo + " ---");
        for (int i = 0; i < objetos.length; i++) {
            if (elegido[i]) System.out.println("  - " + objetos[i]);
        }
        System.out.println("  Peso total: " + pesoTotal + " g | Utilidad total: " + utilidadTotal);
        System.out.println("  Operaciones: " + operaciones + " | Tiempo: " + String.format("%.3f", tiempoMs) + " ms");
    }
}
