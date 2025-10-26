package com.dadosestruturaaulas;

import com.estrutura.java.vetor.Vetor;

public class Aula08 {

    public static void main(String[] args) {
        Vetor vect = new Vetor(3);

        vect.adiciona("B");
        vect.adiciona("G");
        vect.adiciona("D");
        vect.adiciona("E");
        vect.adiciona("F");

        System.out.println(vect);

        vect.remove(1);

        System.out.println(vect);

        System.out.println("Remover o Elemento do Vetor");
        int pos = vect.busca("E");
        if(pos > -1){
            vect.remove(pos);
        }else {
            System.out.println("Elemento nao Existe no Vetor");
        }
        System.out.println(vect);
    }
}
