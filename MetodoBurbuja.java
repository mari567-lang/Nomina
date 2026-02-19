
package metodoburbuja;


public class MetodoBurbuja {

    
    public static void main(String[] args) {
        int[] numero = {4, 2, 7, 1};
        int n = numero.length;
        
        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - 1; j++) {

                if (numero[j] > numero[j + 1]) {

                    int temp = numero[j];
                    numero[j] = numero[j + 1];
                    numero[j + 1] = temp;
                }
            }
        }

        System.out.println("Arreglo ordenado:");

        for (int i = 0; i < n; i++) {
            System.out.print(numero[i] + " ");
        }
    }
}

