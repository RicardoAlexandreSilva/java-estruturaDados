package com.dadosestruturaaulas;

import com.estrutura.java.vetor.Vetor;

public class Aula05 {

    public static void main(String[] args) {
        Vetor vect = new Vetor(10);

        vect.adiciona("elemento 1");//0
        vect.adiciona("elemento 2");//1
        vect.adiciona("elemento 3");//2

        System.out.println(vect.busca("15"));
    }
}
