package controllers;

import java.util.Arrays;

public class SortMethods {

    public void sortBubble(int[] numeros){
        int[] cp = Arrays.copyOf(numeros, numeros.length);

        for (int i = 0; i < cp.length; i++) {
            for (int j = 0; j < cp.length; j++) {
                if (cp[i] < cp[j]) {
                    int temp = cp[i];
                    cp[i] = cp[j];
                    cp[j] = temp;
                }
            }
        }

        System.arraycopy(cp, 0, numeros, 0, numeros.length);
    }


    public void sortBubbleMejorado(int[] numeros) {
        int[] cp = Arrays.copyOf(numeros, numeros.length);

        for (int i = 0; i < cp.length; i++) {
            boolean hayCambio = false;

            for (int j = 0; j < cp.length - 1 - i; j++) {
                if (cp[j] > cp[j + 1]) {
                    int temp = cp[j];
                    cp[j] = cp[j + 1];
                    cp[j + 1] = temp;
                    hayCambio = true;
                }
            }

            if (!hayCambio) break;
        }

        System.arraycopy(cp, 0, numeros, 0, numeros.length);
    }

    public void sortShell(int[] numeros){
        int[] cp = Arrays.copyOf(numeros, numeros.length);
        int n = cp.length;

        for (int gap = n / 2; gap >= 1; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = cp[i];
                int j = i;

                while (j >= gap && cp[j - gap] > temp) {
                    cp[j] = cp[j - gap];
                    j -= gap;
                }
                cp[j] = temp;
            }
        }

        System.arraycopy(cp, 0, numeros, 0, numeros.length);
    }

    public void sortMerge(int[] numeros){
        int[] cp = Arrays.copyOf(numeros, numeros.length);
        mergeSortRec(cp, 0, cp.length - 1);
        System.arraycopy(cp, 0, numeros, 0, numeros.length);
    }

    private void mergeSortRec(int[] arr, int inicio, int fin) {
        if (inicio < fin) {
            int medio = (inicio + fin) / 2;

            mergeSortRec(arr, inicio, medio);
            mergeSortRec(arr, medio + 1, fin);

            merge(arr, inicio, medio, fin);
        }
    }

    private void merge(int[] arr, int inicio, int medio, int fin) {
        int n1 = medio - inicio + 1;
        int n2 = fin - medio;

        int[] izquierda = new int[n1];
        int[] derecha = new int[n2];

        for (int i = 0; i < n1; i++)
            izquierda[i] = arr[inicio + i];
        for (int j = 0; j < n2; j++)
            derecha[j] = arr[medio + 1 + j];

        int i = 0, j = 0, k = inicio;

        while (i < n1 && j < n2) {
            if (izquierda[i] <= derecha[j]) {
                arr[k] = izquierda[i];
                i++;
            } else {
                arr[k] = derecha[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = izquierda[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = derecha[j];
            j++;
            k++;
        }
    }
}
