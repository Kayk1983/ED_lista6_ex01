
package view;

import controller.Ordenar_Quick;

public class Main {

    public static void main(String[] args) {

        int[] vetor = {74,20,74,87,81,16,25,99,44,58};

        Ordenar_Quick quick = new Ordenar_Quick();

        vetor = quick.quicksort(vetor, 0, vetor.length - 1);

        for (int i : vetor) {
            System.out.print(i + " ");
        }
    }
}