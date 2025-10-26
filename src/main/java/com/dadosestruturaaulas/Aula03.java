package com.dadosestruturaaulas;

import com.estrutura.java.vetor.Vetor;

public class Aula03 {

    public static void main(String[] args) {


        Vetor vect = new Vetor(10);

        vect.adiciona("elemento 1");
        vect.adiciona("elemento 2");
        vect.adiciona("elemento 3");

        System.out.println(vect.tamanho());
        System.out.println(vect.toString());

    }
}
