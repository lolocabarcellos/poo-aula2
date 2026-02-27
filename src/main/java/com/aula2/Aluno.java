package com.aula2;

public class Aluno {

    // String nome, ra;
    NomeAluno nome;
    RAAluno ra;
    Curso curso;

    // esse é o construtor da classe
    public Aluno(NomeAluno nome, RAAluno ra, Curso curso) {
        // o construtor posssui var locais que são enxergadas apenas
        // dentro dele, diferente da var global
        this.nome = nome; //this na frente do nome indica atributo
        this.ra = ra;
        this.curso = curso;

    }

    // método mostrar
    public void mostrar(){
        System.out.println("NOME: " + nome);
        System.out.println("RA: " + ra);
    }

    // método opinar
    public void opinar(){
        switch (curso) {
            case ADS:
                System.out.println("CURSO DO COBOL");
                break;
            case SI:
                System.out.println("CURSO DO DESIGN");
                break;
            case CD: 
                System.out.println("CURSO DE NERD");
                break;
            case RH:
                System.out.println("CURSO DE SOFT SKILL");
                break;
            default:
                System.out.println("ALGO AÍ");
        }
    }
}