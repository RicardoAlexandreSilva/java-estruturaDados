package com.estrutura.java.vetor;

import java.util.Arrays;

public class Vetor {


    // criar vetores
    private String[] elementos;
    private int tamanho;


    public Vetor(int capacidade){
        this.elementos = new String[capacidade];
        this.tamanho =0;

    }
    //adicionar elemento no final do vetor opçao 1
   /* public void  adiciona(String elemento){
        for(int i = 0 ; i<this.elementos.length ;i++ ){
            if(this.elementos[i] == null){
                this.elementos[i] = elemento;
                break;
            }
        }
    }*/
    //adicionar elemento no final do vetor opçao 2
   /* public void adiciona(String elemento) throws Exception{
         if(this.tamanho < this.elementos.length){
             this.elementos[this.tamanho] = elemento;
             this.tamanho++;
         }else{
             throw  new Exception("Vetor esta cheio,nao e possivel adicionae elementos");
         }
    }*/

    //adicionar elemento no final do vetor opçao 2 mais limpa

    public boolean adiciona(String elemento){

        this.aumentaCapacidade();
        if(this.tamanho < this.elementos.length){
            this.elementos[this.tamanho] = elemento;
            this.tamanho++;
            return true;
        }
        return false;
    }

    //0 1 2 3 4 5 6 = tamanho = 5 adicionar elemento em qualquer posicao do vetor
    //B C D F E G + + +
     public boolean adiciona(int posicao , String elemento){
        if (!(posicao >=0 && posicao < tamanho)){
            throw  new IllegalArgumentException("Posição Invalida");
        }

        this.aumentaCapacidade();
        for (int i = this.tamanho -1 ;i>= posicao; i--){
            this.elementos[i+1] = this.elementos[i];  //i=4
        }
        this.elementos[posicao] = elemento;
        this.tamanho++;
        return  true;
     }
     // aumentar Capacitade de um vetor
     private void aumentaCapacidade(){
        if(this.tamanho == this.elementos.length){
            String[]elementosNovos = new String[this.elementos.length*2];
            for(int i= 0; i < elementos.length ; i++){
                elementosNovos[i] = this.elementos[i];
            }
            this.elementos = elementosNovos;
        }
     }
    //obter um elemento em um determinada posição
    public String busca(int posicao){
        if(!(posicao >=0 && posicao < tamanho)){
            throw new IllegalArgumentException("Posição Invalida");
        }
        return this.elementos[posicao];
    }
    //vereficar se elemento existe e bucar sequencial  em um vetor
    public int busca(String elemento){
        for(int i = 0 ; i < this.tamanho ; i++){
            if(this.elementos[i].equals(elemento)){
                return i;
            }

        }
        return -1;
    }

    //removendo  posicao do vetor
    //B G D E F posicao a ser removida e 1 (G)
    //B D E F F
    //0 1 3 3 4 tamanho =5
    //vetor[1] = vetor[2]
    //vetor[2] = vetor[3]
    //vetor[3] = vetor[4]

    public void remove(int posicao){
        if(!(posicao >=0 && posicao < tamanho)){
            throw new IllegalArgumentException("Posição Invalida");
        }
        for(int i = posicao; i < this.tamanho-1 ; i++ ){
            this.elementos[i] = this.elementos[i+1];
        }
        this.tamanho--;
    }
    //vereficar tamanho de um vetor
    public int tamanho(){
        return this.tamanho;
    }

    //Imprimir  um vetor opcao 1

   /* @Override
    public String toString(){
        return Arrays.toString(elementos);
    }*/

    //Imprimir  um vetor opcao 2
   /* @Override
    public String toString(){

        String s ="[";
        for (int i = 0; i < this.tamanho-1 ; i++){
           s+= this.elementos[i];
           s+= ";";
        }

        if (this.tamanho > 0){
            s+=this.elementos[this.tamanho-1];

        }
        s+="]";

        return Arrays.toString(elementos);
    }*/
    //Imprimir  um vetor opcao 3
    public String toString(){

        StringBuilder s = new StringBuilder();
        s.append("[");

        for (int i = 0; i < this.tamanho-1 ; i++){
            s.append(this.elementos[i]);
            s.append(";");
        }

        if (this.tamanho > 0){
            s.append(this.elementos[this.tamanho-1]);

        }
        s.append("]");

        return s.toString();
    }

}
