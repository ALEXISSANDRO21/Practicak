package com.mycompany.practicak;



import com.mycompany.practicak.Alumno;
import java.util.Arrays;

public class Practicak {

    public static void main(String[] args) {
        Alumno[] lista = {
            new Alumno("U003", "Zelaya"),
            new Alumno("U001", "Alvarez"),
            new Alumno("U002", "Mendoza")
        };

        System.out.println("Arreglo Original: " + Arrays.toString(lista));

        Alumno[] copiaBurbuja = lista.clone();
        OrdenamientoAlumno.burbujaPorCodigo(copiaBurbuja);
        System.out.println("Ordenado por Código (Burbuja): " + Arrays.toString(copiaBurbuja));

        Alumno[] copiaSeleccion = lista.clone();
        OrdenamientoAlumno.seleccionPorNombre(copiaSeleccion);
        System.out.println("Ordenado por Nombre (Selección): " + Arrays.toString(copiaSeleccion));

        Alumno[] copiaInsercion = lista.clone();
        OrdenamientoAlumno.insercionPorCodigo(copiaInsercion);
        System.out.println("Ordenado por Código (Inserción): " + Arrays.toString(copiaInsercion));
    }
}