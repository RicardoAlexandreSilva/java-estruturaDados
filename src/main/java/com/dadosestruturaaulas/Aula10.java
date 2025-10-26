package com.dadosestruturaaulas;

import com.estrutura.java.vetor.VetorObjetos;

public class Aula10 {

    public static void main(String[] args) {


        VetorObjetos vetor = new VetorObjetos(2);
        vetor.adiciona(1);
        vetor.adiciona("Elemento do tio String");

        System.out.println(vetor);
    }
}
