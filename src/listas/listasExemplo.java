package listas;

import java.util.ArrayList;
import java.util.List;

public class listasExemplo {
    public static void main(String[] args) {

        List <String> listaTeste = new ArrayList<>();

        //Adição de dados para a lista
        listaTeste.add("João");
        listaTeste.add("Maria");
        listaTeste.add("Elida");
        listaTeste.add("Claudio");
        listaTeste.add("Adriana");

        //Adição de dados para a lista seguindo a sua posição
        listaTeste.add(4, "Toinha");
        listaTeste.add(2, "Ivy");

        //Remoção de dados da lista
        listaTeste.remove("Ivy");
        listaTeste.remove (2);

        System.out.println(listaTeste.size());

        for (String x : listaTeste) {
            System.out.println(x);
        }

        //Remoção de dados por Predicado
        System.out.println("-------------------------------------------------");

        //Remove todoo primeiro caracter que tem a letra M
        listaTeste.removeIf(x -> x.charAt(0) == 'M');
        for (String x : listaTeste) {
            System.out.println(x);
        }

        //Encontrar posição de um elemento
        System.out.println("-------------------------------------------------");

        System.out.println("Posição do Claudio" + listaTeste.indexOf("Claudio"));
        System.out.println("Posição da elida" + listaTeste.indexOf("Elida"));

        for (String x : listaTeste) {
            System.out.println(x);
        }


    }

}
