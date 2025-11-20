package controllers;

import java.util.Arrays;

public class SortMethods {
    public void sortBubbleOpt(int[] numeros) {
        int[] cp = Arrays.copyOf(numeros, numeros.length);

        for (int i = 0; i < cp.length - 1; i++) {
            for (int j = 0; j < cp.length - 1 - i; j++) {
                if (cp[j] > cp[j + 1]) {
                    int aux = cp[j + 1];
                    cp[j + 1] = cp[j];
                    cp[j] = aux;
                }
            }
        }
    }
                                                                                                                                                                     
    public void sortBubble(int[] numeros) {
        int[] cp = Arrays.copyOf(numeros, numeros.length);

        for (int i = 0; i < cp.length; i++) {
            for (int j = 0; j < cp.length; j++) {
                if (cp[i] > cp[j]) {
                    int aux = cp[j];
                    cp[i] = cp[j];
                    cp[j] = aux;
                }
            }
        }
    }

    public void sortMerge(int[] numeros, int left, int right) {
        int[] cp = Arrays.copyOf(numeros, numeros.length);

        if (left < right) {
            int middle = (left + right) / 2;

            sortMerge(cp, left, middle);
            sortMerge(cp, middle + 1, right);
            merge(cp, left, middle, right);
        }
    }

    private void merge(int[] numeros, int left, int middle, int right) {
        int[] cp = Arrays.copyOf(numeros, numeros.length);

        int n1 = middle - left + 1;
        int n2 = right - middle;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i) {
            L[i] = cp[left + i];
        }
        for (int j = 0; j < n2; ++j) {
            R[j] = cp[middle + 1 + j];
        }

        int i = 0, j = 0;

        int k = left;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                cp[k] = L[i];
                i++;
            } else {
                cp[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            cp[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            cp[k] = R[j];
            j++;
            k++;
        }
    }

    public void sortQuick(int[] numeros, int low, int high) {
        int[] cp = Arrays.copyOf(numeros, numeros.length);

        if (low < high) {
            int pi = partition(cp, low, high);

            sortQuick(cp, low, pi - 1);
            sortQuick(cp, pi + 1, high);
        }
    }

    private int partition(int[] numeros, int low, int high) {
        int[] cp = Arrays.copyOf(numeros, numeros.length);

        int pivot = cp[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (cp[j] <= pivot) {
                i++;

                swap(cp, i, j);
            }
        }

        swap(cp, i + 1, high);

        return i + 1;
    }
    
    private void swap(int[] numeros, int i, int j) {
        int[] cp = Arrays.copyOf(numeros, numeros.length);

        int temp = cp[i];
        cp[i] = cp[j];
        cp[j] = temp;
    }
}
