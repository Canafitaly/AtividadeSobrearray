package org.models;

public class Biblioteca {
    private String nome;
    private String[] livros;

    public Biblioteca(){
        this.nome="biblioteca desconhecida";
        this.livros=new String[10];
    }
    public Biblioteca(String nome, String livros[]){
        this.nome=nome;
        this.livros=new String[livros.length];
        for(int i=0;i<this.livros.length;i++){
            this.livros[i]=livros[i];
        }
    }
    public void imprimirLivros(){
        System.out.println("nome da biblioteca: "+this.nome);
        for(int i=0;i<this.livros.length;i++){
            System.out.println("Livro: "+this.livros[i]);
        }
    }
    public int contarLivrosDisponiveis(){
        int resposta=0;
        for(int i=0;i<this.livros.length;i++){
            if(this.livros[i]!=null){
                resposta++;
            }
        }
        return resposta;
    }
    public boolean verificarDisponibilidade(String nomeLivro){
        boolean resposta=false;
        for(int i=0;i<this.livros.length;i++){
            if (this.livros[i]==nomeLivro){
                resposta=true;
                break;
            }
        }
        return resposta;
    }

}
