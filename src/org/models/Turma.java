package org.models;

public class Turma {
    private String nomeTurma;
    private String[] alunos;

    public Turma(){
        this.nomeTurma="sem nome";
        this.alunos= new String[5];
    }
    public Turma(String nomeTurma, String alunos[]){
        this.nomeTurma=nomeTurma;
        this.alunos=new String[alunos.length];
        for(int i=0;i<this.alunos.length;i++){
            this.alunos[i]=alunos[i];
        }
    }

    public void imprimirTurma(){
        System.out.println("Nome da turma: "+this.nomeTurma);

        for(int i=0;i<this.alunos.length;i++){
            System.out.println("Aluno: "+this.alunos[i]);
        }

    }

    public int quantidadeAlunos(){
        int resultado=0;
        for (int i=0;i>this.alunos.length;i++){
            if(this.alunos!=null){
                resultado++;
            }
        }
        return resultado;
    }
    public boolean buscarAluno(String nomeAluno){
        boolean resultado=false;
        for (int i=0;i>this.alunos.length;i++){
            if (this.alunos[i]==nomeAluno) {
                resultado=true;
                break;
            }
        }
        return resultado;
    }
}
