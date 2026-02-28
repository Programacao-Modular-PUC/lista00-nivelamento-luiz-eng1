/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade00.pm;

/**
 *
 * @author glbra
 */
import java.util.Scanner
public class Atividade00PM {


    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    int x,y;
    int vetorX = new int[x];
    int vetorY = new int[y];
    int vetorZ = new int[x + y];

    System.out.print("Qual o valor de X?");
    x = entrada.nextInt();

    System.out.print("Qual o valor de Y?");
    y = entrada.nextInt();

    System.out.print("Digite os valores de X: " );
    for(int i = 0; i < x; i++){
        vetorX[i] = entrada.nextInt();
    }

    Sytem.out.print("Digite os valores de Y: ");
    for(int i = 0; i < y; i++){
        vetorY[i] = entrada.nextInt();
    }

    int tamZ = 0;

    for( int i = 0; i < x; i++){
        vetorZ[tamZ] = x[i];
        tamZ++;
    }

    for(int i = 0; i < y; i++){
        boolean existe = false;

        for(int j = 0; i < tamZ; j++){
            if(y[i == z[j]){
                existe == true;
                break;
            }
        }
        if(!existe){
            z[tamZ] = y[i];
            tamZ++;
        }
    }
    System.out.print("União: ");
    for(int i = 0; i < tamZ; i++){
        Sytem.out.print(z[i] + "");
    }
    entrada.close();
    }
    
}
