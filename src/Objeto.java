public class Objeto {
    private String nombre;
    private int peso;       
    private int utilidad;   

    public Objeto(String nombre, int peso, int utilidad) {
        this.nombre = nombre;
        this.peso = peso;
        this.utilidad = utilidad;
    }

    public String getNombre() { return nombre; }
    public int getPeso() { return peso; }
    public int getUtilidad() { return utilidad; }

    public double ratio() {
        return (double) utilidad / peso;
    }

    public String toString() {
        return nombre + " (peso " + peso + " g, utilidad " + utilidad + ")";
    }
}
