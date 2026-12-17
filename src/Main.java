import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Objeto> objetos = new ArrayList<Objeto>();
    static int capacidad = 8000;
    static Scanner sc = new Scanner(System.in);
    static final int LIMITE_BACKTRACKING = 25;   

    public static void main(String[] args) {
        cargarEjemploRealista();
        int opcion = -1;
        while (opcion != 0) {
            System.out.println();
            System.out.println("===== PREPARADOR INTELIGENTE DE MALETAS =====");
            System.out.println("Objetos: " + objetos.size() + " | Capacidad: " + capacidad + " g");
            System.out.println(" 1. Ver objetos");
            System.out.println(" 2. Añadir objeto");
            System.out.println(" 3. Eliminar objeto");
            System.out.println(" 4. Cambiar capacidad");
            System.out.println(" 5. Cargar ejemplo realista (20 objetos)");
            System.out.println(" 6. Cargar ejemplo donde el voraz falla (3 objetos)");
            System.out.println(" 7. Ejecutar BACKTRACKING ");
            System.out.println(" 8. Ejecutar VORAZ (heurística)");
            System.out.println(" 9. Ejecutar VORAZ + BUSQUEDA LOCAL (heuristica)");
            System.out.println("10. COMPARAR los tres algoritmos");
            System.out.println(" 0. Salir");
            opcion = leerEntero("Elige una opcion: ");
            System.out.println();

            if (opcion == 1) verObjetos();
            else if (opcion == 2) anadirObjeto();
            else if (opcion == 3) eliminarObjeto();
            else if (opcion == 4) capacidad = leerEntero("Nueva capacidad (g): ");
            else if (opcion == 5) cargarEjemploRealista();
            else if (opcion == 6) cargarEjemploVorazFalla();
            else if (opcion == 7) ejecutarBacktracking();
            else if (opcion == 8) Algoritmos.voraz(array(), capacidad, true).mostrar();
            else if (opcion == 9) Algoritmos.vorazMasLocal(array(), capacidad, true).mostrar();
            else if (opcion == 10) comparar();
            else if (opcion != 0) System.out.println("Opción no válida.");
        }
        System.out.println("Hasta luego.");
    }

    static Objeto[] array() {
        return objetos.toArray(new Objeto[0]);
    }

    static void ejecutarBacktracking() {
        if (objetos.size() > LIMITE_BACKTRACKING) {
            System.out.println("Con mas de " + LIMITE_BACKTRACKING + " objetos el backtracking tarda demasiado (2^n combinaciones).");
            return;
        }
        Algoritmos.backtracking(array(), capacidad, true).mostrar();
    }

    static void comparar() {
        boolean hayBacktracking = objetos.size() <= LIMITE_BACKTRACKING;
        Algoritmos.voraz(array(), capacidad, false);
        Algoritmos.vorazMasLocal(array(), capacidad, false);

        Resultado bt = null;
        if (hayBacktracking) bt = Algoritmos.backtracking(array(), capacidad, false);
        Resultado vo = Algoritmos.voraz(array(), capacidad, false);
        Resultado lo = Algoritmos.vorazMasLocal(array(), capacidad, false);

        System.out.println("COMPARACIÓN (" + objetos.size() + " objetos, capacidad " + capacidad + " g)");
        System.out.printf("%-26s %9s %9s %13s %10s%n", "Algoritmo", "Utilidad", "Peso", "Operaciones", "Tiempo ms");
        if (bt != null) fila(bt);
        fila(vo);
        fila(lo);

        if (bt != null) {
            System.out.println();
            System.out.println("El backtracking es el óptimo (" + bt.utilidadTotal + ").");
            System.out.printf("El voraz alcanza el %.1f%% del óptimo.%n", 100.0 * vo.utilidadTotal / bt.utilidadTotal);
            System.out.printf("Voraz + búsqueda local alcanza el %.1f%% del óptimo.%n", 100.0 * lo.utilidadTotal / bt.utilidadTotal);
        } else {
            System.out.println("\n(Backtracking omitido: demasiados objetos.)");
        }
    }

    static void fila(Resultado r) {
        System.out.printf("%-26s %9d %9d %13d %10.3f%n", r.algoritmo, r.utilidadTotal, r.pesoTotal, r.operaciones, r.tiempoMs);
    }

    static void verObjetos() {
        if (objetos.isEmpty()) System.out.println("No hay objetos.");
        for (int i = 0; i < objetos.size(); i++) {
            System.out.println((i + 1) + ". " + objetos.get(i));
        }
    }

    static void anadirObjeto() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        int peso = leerEntero("Peso (g): ");
        int utilidad = leerEntero("Utilidad: ");
        if (nombre.isEmpty() || peso <= 0 || utilidad < 0) {
            System.out.println("Datos no válidos (el peso debe ser mayor que 0).");
            return;
        }
        objetos.add(new Objeto(nombre, peso, utilidad));
        System.out.println("Objeto añadido.");
    }

    static void eliminarObjeto() {
        verObjetos();
        int n = leerEntero("Número del objeto a eliminar: ");
        if (n >= 1 && n <= objetos.size()) objetos.remove(n - 1);
        else System.out.println("Número no válido.");
    }

    static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Escribe un número entero.");
            }
        }
    }

    static void cargarEjemploRealista() {
        objetos.clear();
        capacidad = 8000;
        String[] nombres = {"Documentación", "Botiquín", "Neceser", "Camisetas", "Pantalones", "Cargador portátil",
                "Portátil", "Zapatillas", "Auriculares", "Cámara de fotos", "Chaqueta", "Sudadera", "Toalla",
                "Botas de montaña", "Juego de mesa", "Paraguas", "Libro", "Gafas de sol", "Botella plegable", "Secador"};
        int[] pesos =      {100, 300, 700, 450, 600, 400, 2200, 1000, 250, 1200, 900, 700, 600, 1600, 900, 350, 500, 100, 150, 800};
        int[] utilidades = {100,  65,  70,  60,  50,  55,   85,   45,  40,   50,  40,  35,  30,   30,  25,  25,  20,  20,  15,  15};
        for (int i = 0; i < nombres.length; i++) objetos.add(new Objeto(nombres[i], pesos[i], utilidades[i]));
        System.out.println("Ejemplo realista cargado.");
    }

    static void cargarEjemploVorazFalla() {
        objetos.clear();
        capacidad = 50;
        objetos.add(new Objeto("A", 10, 60));
        objetos.add(new Objeto("B", 20, 100));
        objetos.add(new Objeto("C", 30, 120));
        System.out.println("Ejemplo cargado: el voraz elige A+B (160), pero el óptimo es B+C (220).");
    }
}
