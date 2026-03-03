/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.mycompany.tareasemana12;

import java.util.Scanner;

/**
 *
 * @author Nayely
 */
public class TareaSemana12 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        int[][] asientos = new int[3][4];
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese fila (0 a 2): ");
        int f = sc.nextInt();
        
        System.out.print("Ingrese columna (0 a 3): ");
        int c = sc.nextInt();
        
        if (f >= 0 && f <= 2 && c >= 0 && c <= 3){
            
            if (asientos[f][c] == 0){
                asientos[f][c] = 1;
                System.out.println("Asiento reservado correctamente.");
            } else {
                System.out.println("El asiento ya está reservado.");
            }
            
        } else {
            System.out.println("Fila o columna fuera de rango.");
        }
        
        System.out.println("\nEstado de la sala:");
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(asientos[i][j] + " ");
            }
            System.out.println();
        }
        
        sc.close();
    }
}