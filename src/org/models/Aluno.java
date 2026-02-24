package org.models;

public class Aluno {
    private String nome;
    private double[] notas;

    public Aluno(){
        this.nome="desconhecido";
        this.notas= new double[4];
        this.notas[0]=0;
        this.notas[1]=0;
        this.notas[2]=0;
        this.notas[3]=0;
    }
    public Aluno(String nome, int notas[]){
        this.nome=nome;
        this.notas=new double[notas.length];

        for (int i=0;i<this.notas.length;i++){
            this.notas[i]=notas[i];
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }

    public void imprimirInformacoes(){
        System.out.println("nome: "+this.nome);
        for(int i=0;i<this.notas.length;i++){
            System.out.println("Nota: " +this.notas[i]);
        }
    }
    public double calcularMedia(){
        double resposta=0;
        for(int i=0;i<this.notas.length;i++){
            resposta=(this.notas[i]/4)+resposta;
        }
        return resposta;
    }

    public boolean verificarNotaAprovacao(double media){
        boolean resposta=true;
        for(int i=0;i<this.notas.length;i++){
            if(this.notas[i]<media){
                resposta=false;
                break;
            }
        }
        return resposta;
    }

}
