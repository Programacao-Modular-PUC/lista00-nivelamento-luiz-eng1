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

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int resultadoFatorial = 1;
        Scanner entrada = new Scanner (System.in);

        System.out.println("Digite um numero: ");
        int num = entrada.nextInt();

        for(int i = 1; i <= num; i++){
            resultadoFatorial *= i;
        }

        System.out.println("O resultado da fatorial é: " + resultadoFatorial);

        entrada.close();
    }
    
}
