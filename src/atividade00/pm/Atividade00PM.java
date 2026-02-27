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

    int quantidade;

    System.out.print("Quantas matriculas vai cadastrar? ");
    quantidade = entrada.nextInt();


    int matriculaProg[] = new int[quantidade];
    int matriculaMod[] = new int[quantidade];

    for(int i = 0; i < quantidade; i++){
        System.out.print("Digite a matricula de Programação ");
        matriculaProg[i] = entrada.nextInt();
    }

    for(int i = 0; i < quantidade; i++){
        System.out.print("Digite a matricula de Modelagem: ");
        matriculaMod[i] = entrada.nextInt();
    }

    System.out.println("Alunos matriculados nas duas matérias: ");

    for(int i = 0; i < quantidade; i++){
        for(int j = 0; j < quantidade; j++){
            if(matriculaProg[i] == matriculaMod[j]){
                System.out.println("Alunos: " + matriculaProg[i]);
            }
        }
    }

    entrada.close();
    }
    
}
