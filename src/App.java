import java.util.concurrent.Callable;

import controllers.SortMethods;

public class App {
    public static void main(String[] args) throws Exception {

        int [] originaArray = generate(50000);

        int [] array1000 = new int[1000];
        System.arraycopy(originaArray, 0, array1000, 0, 1000);

        int[] array5000 = new int[5000];
        System.arraycopy(originaArray, 0, array5000, 0, 5000);

        int[] array10000 = new int[10000];
        System.arraycopy(originaArray, 0, array10000, 0, 10000);

        // int[] array100000 = new int[100000];
        // System.arraycopy(originaArray, 0, array100000, 0, 100000);

        // int[] array250000= new int[250000];
        // System.arraycopy(originaArray, 0, array250000, 0, 250000);

        int [] [] arrays = {array1000,array5000,array10000,originaArray};
        
        SortMethods sorter = new SortMethods();

        for (int[] is : arrays) {
            int size = is.length;

            System.out.println("\n-- Tamaño del arreglo: " + size + " --\n");

            Callable<Void> bubbleSort = () -> {
                int[] copy = java.util.Arrays.copyOf(is, size);
                sorter.sortBubble(copy);
                return null;
            };
            System.out.println(BenchMarking.medir_tiempo(bubbleSort, size, "BubbleSort"));

            Callable<Void> bubbleMejSort = () -> {
                int[] copy = java.util.Arrays.copyOf(is, size);
                sorter.sortBubbleMejorado(copy);
                return null;
            };
            System.out.println(BenchMarking.medir_tiempo(bubbleMejSort, size, "BubbleSortMejorado"));

            Callable<Void> shellSort = () -> {
                int[] copy = java.util.Arrays.copyOf(is, size);
                sorter.sortShell(copy);
                return null;
            };
            System.out.println(BenchMarking.medir_tiempo(shellSort, size, "ShellSort"));

            Callable<Void> mergeSort = () -> {
                int[] copy = java.util.Arrays.copyOf(is, size);
                sorter.sortMerge(copy);
                return null;
            };
            System.out.println(BenchMarking.medir_tiempo(mergeSort, size, "MergeSort"));
        }
    }

    public static void funcion1 (){
        for (int i = 0; i < 100000; i++) {
            String s = "Numero: " + i;
            System.out.println(s);
        }
    }

    public static int [] generate (int size){
        int [] numeros = new int[size];
        for (int i = 0; i < size; i++) {
            numeros[i] = (int) (Math.random() * 10000);   
        }
        return numeros;
    }
}
