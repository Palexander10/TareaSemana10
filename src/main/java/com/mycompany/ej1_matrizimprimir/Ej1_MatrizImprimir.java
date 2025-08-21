/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ej1_matrizimprimir;

/**
 *
 * @author Pablo Alexander
 */
public class Ej1_MatrizImprimir {

    public static void main(String[] args) {
        int [][] m = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + (j == m[i].length - 1 ? "" : ""));
            }
            System.out.println();
        } 
    }
}
