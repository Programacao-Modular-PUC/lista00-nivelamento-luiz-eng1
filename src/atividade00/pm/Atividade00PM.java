/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade00.pm;

/**
 *
 * @author glbra
 */

import java.util.Scanner;
public class Atividade00PM {


    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int maior, menor;
        int[] numeros = new int[3];

        for(int i = 0; i<3; i++){
            System.out.print("Digite 3 numeros: ");
            numeros[i] = entrada.nextInt();
        }

        // calcular o maior dentre os 3 numeros
        maior = numeros[0];
        for(int i = 0; i<3; i++){
            if(numeros[i] > maior){
                maior = numeros[i];
                System.out.println("O maior numero digitado foi: " + maior);
            }
        }

        // calcular o menor dentre os 3 numeros
        menor = numeros[0];
        for(int i = 0; i<3; i++){
            if(numeros[i] < menor){
                menor = numeros[i];
                System.out.println("O menor numero digitado foi: " + menor);
            }
        }

        // verificar se X está dentro do intervalo [ Y,Z ]
        if( numeros[1] < numeros[0] && numeros[0] < numeros[2]){
            System.out.println("O X está dentro do intervalo [Y, Z]");
        }else{
            System.out.println("O X não está dentro do intervalo [Y, Z]");
        }

        // testa se X é divisivel por Y
        if(numeros[0] % numeros[1] == 0){
            System.out.println("X é divisivel por Y");
        }else{
            System.out.println("X não é divisivel por Y");
        }

        // testa se X é divisivel por Z
        if(numeros[0] % numeros[1] == 0){
            System.out.println("X é divisivel por Z");
        }else{
            System.out.println("X não é divisivel por Z");
        }

        entrada.close();
    }
    
}
