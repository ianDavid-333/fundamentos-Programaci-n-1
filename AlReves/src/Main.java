public class Main {
    //Elaborado por Ian David Romero Castillo Ian David 30/11/2026
    public static void main(String[] args) {

                int[] numeros = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};

                mostrarArregloOriginal(numeros);

                invertirArreglo(numeros);

                mostrarArregloInvertido(numeros);

                int posicion_20 = buscarNumero(numeros, 20);
                int posicion_99 = buscarNumero(numeros, 99);

                System.out.println("Posicion del numero 20: " + posicion_20);

                System.out.println("Posicion del numero 99: " + posicion_99);
            }

            public static void mostrarArregloOriginal(int[] arreglo) {
                System.out.println("Mostrar el arreglo original:");
                System.out.print(" [  ");
                for (int i = 0; i < 10; i++) {
                    System.out.print(arreglo[i]);

                    if (i < 9)
                        System.out.print(", ");

                }
                System.out.println("  ]");
                System.out.println(" ");
            }

            public static void invertirArreglo(int[] arreglo) {
                int j = 9;

                for (int i = 0; i < 5; i++) {
                    int inicio = arreglo[i];
                    int fin = arreglo[j];
                    arreglo[i] = fin;
                    arreglo[j] = inicio;
                    j--;
                }
            }

            public static void mostrarArregloInvertido(int[] arreglo) {
                System.out.println("Mostrar el arreglo invertido:");
                System.out.print(" [  ");
                for (int i = 0; i < 10; i++) {
                    System.out.print(arreglo[i]);

                    if (i < 9)
                        System.out.print(", ");

                }
                System.out.println("  ]");
                System.out.println(" ");
            }

            public static int buscarNumero(int[] arreglo, int numero) {
                for (int i = 0; i < 10; i++) {
                    if (arreglo[i] == numero) {
                        return i + 1;
                    }
                }
                return -1;

    }
}