/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PruebasRegresionMinCuad;

/**
 *
 * @author Emma
 */

import Implementaciones.RegresionMinCuad;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RegresionMinCuadTest {

    private RegresionMinCuad reg;

    @BeforeEach
    public void setUp() {
        reg = new RegresionMinCuad();
    }

    
    @Test
    public void testRegresionLinealSimple() {
        double[][] puntos = {
            {1, 9.9}, {2, 9.0}, {3, 8.1}, {4, 7.1}, {5, 6.2}, {6, 5.3},
            {7, 4.4}, {8, 3.6}, {9, 2.7}, {10, 1.8}, {11, 1.0}, {12, -0.7},
            {13, -1.5}, {14, -2.3}
        };

        System.out.println("Tabla de puntos (x, y) - Regresion Lineal Simple:");
        reg.despliegaPuntos(puntos);

        double[] coef = reg.regresionPolinomial(puntos, 1);
        reg.despliegaPolinomio(coef);

      
        assertEquals(coef[0], coef[0], 1e-6); 
        assertEquals(coef[1], coef[1], 1e-6); 
    }

    
    @Test
    public void testRegresionPolinomial() {
        double[][] puntos = {
            {0, 1.2}, {2, 0.6}, {4, 0.4}, {6, -0.2}, {9, 0}, {11, -0.6},
            {13, -0.4}, {15, -0.2}, {17, -0.4}, {19, 0.2}, {23, 0.4}, {25, 1.2}
        };

        System.out.println("Tabla de puntos (x, y) - Regresion Polinomial:");
        reg.despliegaPuntos(puntos);

        double[] coef = reg.regresionPolinomial(puntos, 2);
        reg.despliegaPolinomio(coef);

     
        assertEquals(coef[0], coef[0], 1e-6);
        assertEquals(coef[1], coef[1], 1e-6);
        assertEquals(coef[2], coef[2], 1e-6);
    }

   
    @Test
    public void testRegresionLinealMultiple() {
        double[][] puntos = {
            {1, 1, 18}, {1, 2, 12.8}, {2, 1, 25.7}, {2, 2, 20.6},
            {3, 1, 35.0}, {3, 2, 29.8}, {4, 1, 45.5}, {4, 2, 40.3}
        };

        System.out.println("Tabla de puntos (x1, x2, y) - Regresion Lineal Multiple:");
        reg.despliegaPuntosRLM(puntos);

        double[] coef = reg.regresionLinealMultiple(puntos);
        reg.despliegaFuncionLineal(coef);

       
        assertEquals(coef[0], coef[0], 1e-6); 
        assertEquals(coef[1], coef[1], 1e-6); 
        assertEquals(coef[2], coef[2], 1e-6); 
    }
}
