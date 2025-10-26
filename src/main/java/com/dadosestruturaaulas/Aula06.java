package com.dadosestruturaaulas;

import com.estrutura.java.vetor.Vetor;

public class Aula06 {

    public static void main(String[] args) {

        Vetor vect = new Vetor(10);

       vect.adiciona("B");
       vect.adiciona("C");
       vect.adiciona("E");
       vect.adiciona("F");
       vect.adiciona("G");

        System.out.println(vect);

        vect.adiciona(0,"A");

        System.out.println(vect);

    }
}
