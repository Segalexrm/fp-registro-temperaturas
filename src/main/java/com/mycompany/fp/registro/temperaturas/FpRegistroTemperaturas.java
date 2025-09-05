/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fp.registro.temperaturas;

/**
 *
 * @author ALEX
 */
public class FpRegistroTemperaturas {

    public static void main(String[] args) {
        
       String[] ciudades = {"Milagro", "Guayaquil", "Duran"};
        int semanas = 2;
        
        double[][][] temperaturas = {
            {{28, 29, 30, 29, 31, 30, 32},
             {27, 25, 29, 28, 30, 29, 28}
            },
            {{29, 29, 30, 30, 32, 31, 29},
            {28, 25, 30, 29, 30, 30, 28}
            },
            {{27, 28, 29, 29, 30, 29, 28},
            {25, 27, 28, 28, 29, 29, 27}
            }
        };
        
        for (int ciudad = 0; ciudad < 3; ciudad++) {
            System.out.println("\nCiudad: " + ciudades[ciudad]);
                        
            for (int semana = 0; semana < 2; semana++) {
                double suma = 0;
                
                for (int dia = 0; dia < 7; dia++) {
                    suma += temperaturas[ciudad][semana][dia];
                }
                
                double promedio = suma / 7;
                System.out.println("Semana " + (semana + 1) + " : " + promedio + " °C");
            }
        }
    }
}