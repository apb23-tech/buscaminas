import java.util.Scanner;

public class Main {

    static int[][] matriz;
    static Scanner sc = new Scanner(System.in);
    static int tamanyo;

    public static void main(String[] args) {
        String nombre = pedirNombre();
        System.out.println("Bienvenido: " + nombre + " al juego del buscaminas");
        pedirTamanyo();

        int[][] matriz = new int[5][5];
        Inicializar(5);
    }

    public static String pedirNombre(){
        String nombre;
        System.out.println("Ingresa tu nombre: ");
        nombre = sc.nextLine();
        return nombre;
    }

    public static int pedirTamanyo(){
        System.out.print("Ingresa la dimensión: ");
        System.out.println(" min=5, max=40");
        if (tamanyo < 5 || tamanyo > 60) {
            tamanyo = Integer.parseInt(sc.nextLine());
        }
        return 5;
    }


    public static void Inicializar(int tamanyo) {
        for (int i = 0; i < tamanyo; i++) {
            for (int j = 0; j < tamanyo; j++) {
                matriz[i][j] = 0;
            }
        }
    }

    public static void Tableros(){
        for (int i = 0; i < tamanyo; i++){
            for (int j = 0; j < tamanyo; j++){
                System.out.print(matriz[i][j] + "xd");
            }
            System.out.println();
        }
    }
}