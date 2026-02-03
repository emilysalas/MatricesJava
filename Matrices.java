
import java.util.Scanner;

public class Matrices {

    public static void main(String[] args) {
        Matrices objeto = new Matrices();


        int[][] m1 = new int[2][3];
        int[][] m2 = new int[2][3];
        int[][] resultado;

        objeto.completarMatrices(m1, m2);

        // --- OPERACIÓN SUMAR ---
        System.out.println("\n--- SUMA ---");
        resultado = objeto.sumaMatrices(m1, m2); 
        objeto.mostrarResultados(resultado); 

        // --- OPERACIÓN RESTAR ---
        System.out.println("\n--- RESTA ---");
        resultado = objeto.restaMatrices(m1, m2);
        objeto.mostrarResultados(resultado);

        // --- OPERACIÓN MULTIPLICAR ---
        System.out.println("\n--- MULTIPLICACIÓN (Elemento a elemento) ---");
        resultado = objeto.multiplicacionMatrices(m1, m2);
        objeto.mostrarResultados(resultado);
    }

    // Recibe las matrices creadas en el main y las llena
    public void completarMatrices(int[][] matriz1, int[][] matriz2) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Llenando la matriz 1:");
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[i].length; j++) {
                System.out.print("M1 - Fila " + i + ", Columna " + j + ": ");
                matriz1[i][j] = sc.nextInt();
            }
        }
        System.out.println("Llenando la matriz 2:");
        for (int i = 0; i < matriz2.length; i++) {
            for (int j = 0; j < matriz2[i].length; j++) {
                System.out.print("M2 - Fila " + i + ", Columna " + j + ": ");
                matriz2[i][j] = sc.nextInt();
            }
        }
    }

    public int[][] sumaMatrices(int[][] m1, int[][] m2) {
        int[][] res = new int[2][3];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                res[i][j] = m1[i][j] + m2[i][j];
            }
        }
        return res;
    }

    public int[][] restaMatrices(int[][] m1, int[][] m2) {
        int[][] res = new int[2][3];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                res[i][j] = m1[i][j] - m2[i][j]; 
            }
        }
        return res;
    }

    public int[][] multiplicacionMatrices(int[][] m1, int[][] m2) {
        int[][] res = new int[2][3];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                res[i][j] = m1[i][j] * m2[i][j]; 
            }
        }
        return res;
    }

    private void mostrarResultados(int[][] resultado) {
        System.out.println("El resultado es:");
        for (int i = 0; i < resultado.length; i++) {
            for (int j = 0; j < resultado[i].length; j++) {
                System.out.print(resultado[i][j] + "\t");
            }
            System.out.println(); 
        }
    }
}