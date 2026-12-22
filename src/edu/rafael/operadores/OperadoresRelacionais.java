package edu.rafael.operadores;

public class OperadoresRelacionais {
    public static void main(String[] args) {
        // == != > < >= <= 

        int numero1 = 1;
        int numero2 = 2;

        String nome1 = "Rafael";
        String nome2 = "Rafael";
        
        System.out.println(numero1 == numero2);//false
        System.out.println(numero1 != numero2);//true
        System.out.println(numero1 > numero2);//false
        System.out.println(numero1 < numero2);//true
        System.out.println(numero1 >= numero2);//false
        System.out.println(numero1 <= numero2);//true

        if(numero1 <= numero2){
            System.out.println("Sim número 1 é menor que o número 2");
        } else {
            System.out.println("Não");
        }


        if(nome1.equals(nome2)){
            System.out.println("Sim são iguais");
        }else {
            System.out.println("Não são iguais");
        }
    }

}
