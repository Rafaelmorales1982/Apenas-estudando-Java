package edu.rafael.operadores;

public class OperadorUnario {
    public static void main(String[] args) {
        // convertendo número negativo para positivo
        // -- ++ -= +=

        // incrementando  e decremento

        int numero = 5;
        numero = - numero;
        System.out.println("Número ficou negativo: "+ numero);
        numero = numero * -1;
        System.out.println("Número positivo: " + numero);


        //  negando variável tipo boolean
        boolean variavel = true;
        System.out.println("Variável convertida: "+ !variavel);

    }
}
