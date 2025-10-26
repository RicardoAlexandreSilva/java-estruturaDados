package com.dadosestruturaaulas.exercicios;

public class Ex01 {

    //melhorar a classe lista e implementar o metodo
    //contem semelhante ao metodo contains da classe ArrayList

    public static void main(String[] args) {

        ExerList<String> list = new ExerList<String>(5);

        list.adiciona("A");
        list.adiciona("B");
        list.adiciona("C");

        System.out.println(list.contem("A"));
        System.out.println(list.contem("B"));
        System.out.println(list.contem("E"));
    }
}
