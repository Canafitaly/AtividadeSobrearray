package org.models;

public class Empresa {
    private String nome;
    private String[] funcionarios;

    public Empresa(){
        this.nome="Empresa desconhecida";
        this.funcionarios=new String[8];
    }
    public Empresa(String nome, String funcionarios[]){
        this.funcionarios=new String[funcionarios.length];
        this.nome=nome;
        for(int i=0;i<funcionarios.length;i++){
            this.funcionarios[i]=funcionarios[i];
        }
    }
    public void imprimirFuncionario(){
        System.out.println("Empresa: "+this.nome);
        for(int i=0;i<this.funcionarios.length;i ++){
            System.out.println("Funcionario: "+this.funcionarios[i]);
        }
    }
    public int contarFuncionarios(){
        int resposta=0;
        for(int i=0;i<this.funcionarios.length;i ++){
            if(this.funcionarios[i]!=null){
                resposta++;
            }
        }
        return resposta;
    }
    public boolean verificarFuncionario(String nome){
        boolean resposta=false;
        for(int i=0;i<this.funcionarios.length;i ++){
            if(this.funcionarios[i]==nome){
                resposta= true;
                break;
            }
        }
        return  resposta;
    }
}
