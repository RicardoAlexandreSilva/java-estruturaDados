package com.dadosestruturaaulas;

import com.estrutura.java.vetor.Vetor;

public class Aula07 {

    public static void main(String[] args) {
        Vetor vect = new Vetor(3);

        vect.adiciona("B");
        vect.adiciona("C");
        vect.adiciona("E");
        vect.adiciona("F");
        vect.adiciona("G");

        System.out.println(vect);
    }
}
