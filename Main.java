package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {

        //lista de numeros
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);

        //lista de cadenas
        List<String> nombres = Arrays.asList("juan","pedro", "carlos");

        System.out.println("Lista de enteros:");
        Utilidades.imprimirLista(numeros);

        System.out.println("Lista de nombres:");
        Utilidades.imprimirLista(nombres);


    }
}