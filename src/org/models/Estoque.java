package org.models;

public class Estoque {
    private String produto;
    private int[] quantidades;

    public Estoque(){
        this.produto="Produto sem nome";
        this.quantidades=new int[4];
        for(int i=0; i< this.quantidades.length;i++){
            this.quantidades[i]=0;
        }
    }
    public Estoque(String nome, int quantidade[]){
        this.produto=nome;
        this.quantidades=new int[quantidade.length];

        for(int i=0; i< this.quantidades.length;i++){
            this.quantidades[i]=quantidade[i];
        }
    }
    public void imprimirEstoque(){
        System.out.println("Empresa: "+this.produto);

        for(int i=0; i< this.quantidades.length;i++){
            System.out.println("Quantidade do lote "+i+": "+this.quantidades[i]);
        }

    }
    public boolean verificarDisponibilidade(double quantidade){
        boolean resposta=false;
        for(int i=0; i< this.quantidades.length;i++){
           if(this.quantidades[i]>=quantidade){
               resposta=true;
           }
        }
        return resposta;
    }

}
