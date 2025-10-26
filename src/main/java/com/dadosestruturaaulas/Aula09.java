package com.dadosestruturaaulas;

import com.estrutura.java.vetor.VetorObjetos;

public class Aula09 {


    public static void main(String[] args) {

        VetorObjetos vectobj = new VetorObjetos(3);


        TestContato c1 = new TestContato("Contato 1", "321-654","contato1@email.com");
        TestContato c2 = new TestContato("Contato 2", "323-614","contato2@email.com");
        TestContato c3 = new TestContato("Contato 3", "324-674","contato3@email.com");

        vectobj.adiciona(c1);
        vectobj.adiciona(c2);
        vectobj.adiciona(c3);

        int pos = vectobj.busca(c1);
        if(pos > -1){
            System.out.println("Elemento existe no Vetor");
        }else{
            System.out.println("Elemento  Nao existe no Vetor");
        }



        System.out.println("Tamanho =" +vectobj.tamanho());
        System.out.println(vectobj);
    }

}
