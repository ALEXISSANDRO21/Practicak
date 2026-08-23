
package com.mycompany.practicak;

public class OrdenamientoAlumno {

    // --- ALGORITMO BURBUJA ---
    public static void burbujaPorCodigo(Alumno[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].getCodigo().compareTo(arr[j + 1].getCodigo()) > 0) {
                    Alumno temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void burbujaPorNombre(Alumno[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].getNombre().compareTo(arr[j + 1].getNombre()) > 0) {
                    Alumno temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // --- ALGORITMO SELECCIÓN ---
    public static void seleccionPorCodigo(Alumno[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].getCodigo().compareTo(arr[minIdx].getCodigo()) < 0) {
                    minIdx = j;
                }
            }
            Alumno temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    public static void seleccionPorNombre(Alumno[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].getNombre().compareTo(arr[minIdx].getNombre()) < 0) {
                    minIdx = j;
                }
            }
            Alumno temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    // --- ALGORITMO INSERCIÓN ---
    public static void insercionPorCodigo(Alumno[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            Alumno clave = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getCodigo().compareTo(clave.getCodigo()) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = clave;
        }
    }

    public static void insercionPorNombre(Alumno[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            Alumno clave = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getNombre().compareTo(clave.getNombre()) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = clave;
        }
    }
}