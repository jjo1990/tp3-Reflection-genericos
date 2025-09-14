package org.example;
import java.util.List;

public class Utilidades {

    public static <T> void imprimirLista(List<T> lista){

        for(T item : lista){
            System.out.println(item);
        }
    }

}
