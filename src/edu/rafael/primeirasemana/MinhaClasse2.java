package edu.rafael.primeirasemana;

public class MinhaClasse2 {
    public static void main(String[] args) {
        // Declaração de variáveis

        String MeuNome = "Rafael";
        int anoFabricacao = 2022;
        boolean verdadeira = false;
        anoFabricacao = 2026;

        String nome = "Rafael";
        String sobrenome = "Morales";

        // Imprimi no console
        System.out.println("Nome: " + MeuNome);
        System.out.println("Ano Fabricação: " + anoFabricacao);
        System.out.println("É verdadeiro: " + verdadeira);

        //Declaração de  Metodos
        String nomecompleto = nomeCompleto(nome, sobrenome);
        System.out.println(nomecompleto);


    }

    public static String nomeCompleto(String nome, String sobrenome){
        return "Nome completo: " + nome + " " + sobrenome;
    }

}
