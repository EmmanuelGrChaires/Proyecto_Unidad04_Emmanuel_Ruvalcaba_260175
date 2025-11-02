/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

/**
 *
 * @author Emma
 */

/**
 * Clase que realiza operaciones de regresión polinomial y lineal múltiple
 * usando el método de los mínimos cuadrados.
 */
public class RegresionMinCuad {

    /**
     * Despliega los puntos dados (x, y)
     */
    public void despliegaPuntos(double puntos[][]) {
        System.out.println("Puntos (x, y):");
        System.out.println("---------------------");
        for (double[] p : puntos) {
            System.out.printf("x = %8.4f   y = %8.4f%n", p[0], p[1]);
        }
        System.out.println();
    }

    /**
     * Calcula la regresión polinomial de grado n para los puntos dados.
     * Llama internamente a creaSumatorias(), creaMatrizSumatorias() y gaussJordan().
     * 
     * @param puntos matriz de coordenadas (x, y)
     * @param n grado del polinomio
     * @return arreglo con los coeficientes del polinomio
     */
    public double[] regresionPolinomial(double puntos[][], int n) {
        double[] sx = new double[2 * n + 1];
        double[] sxy = new double[n + 1];

     
        creaSumatorias(puntos, sx, sxy, n);

        double[][] matriz = creaMatrizSumatorias(sx, sxy, n);

        SolucionEcuaciones solver = new SolucionEcuaciones();
        double[] x = new double[matriz.length];
        double[] coef = solver.gaussJordan(matriz, x);
        System.out.println("PASOS DEL METODO GAUSS-JORDAN");
        for (String paso : solver.obtenerPasos()) {
            System.out.println(paso);
        }

        return coef;
    }

    /**
     * Calcula sumatorias de potencias de x y productos con y.
     * 
     * @param puntos coordenadas (x, y)
     * @param sx arreglo donde se almacenarán Σx^i hasta Σx^(2n)
     * @param sxy arreglo donde se almacenarán Σ(x^i*y)
     * @param n grado del polinomio
     */
    public void creaSumatorias(double puntos[][], double sx[], double sxy[], int n) {
        for (int i = 0; i < sx.length; i++) sx[i] = 0;
        for (int i = 0; i < sxy.length; i++) sxy[i] = 0;

        for (double[] p : puntos) {
            double x = p[0], y = p[1];
            for (int i = 0; i < sx.length; i++) {
                sx[i] += Math.pow(x, i);
            }
            for (int i = 0; i < sxy.length; i++) {
                sxy[i] += Math.pow(x, i) * y;
            }
        }
    }

    /**
     * Crea la matriz ampliada de sumatorias para resolver con Gauss-Jordan.
     * 
     * @param sx sumatorias de potencias de x
     * @param sxy sumatorias de x^i*y
     * @param n grado del polinomio
     * @return matriz ampliada (n+1)x(n+2)
     */
    public double[][] creaMatrizSumatorias(double sx[], double sxy[], int n) {
        int grado = n + 1;
        double[][] A = new double[grado][grado + 1];

        for (int i = 0; i < grado; i++) {
            for (int j = 0; j < grado; j++) {
                A[i][j] = sx[i + j];
            }
            A[i][grado] = sxy[i];
        }
        return A;
    }

    /**
     * Despliega el polinomio ajustado.
     * 
     * @param a arreglo con los coeficientes del polinomio
     */
    public void despliegaPolinomio(double a[]) {
        System.out.println("Polinomio ajustado:");
        StringBuilder sb = new StringBuilder("y = ");
        for (int i = 0; i < a.length; i++) {
            if (i > 0 && a[i] >= 0) sb.append("+");
            sb.append(String.format("%.6f*x^%d ", a[i], i));
        }
        System.out.println(sb.toString());
    }

    /**
     * Despliega los puntos usados en una regresión lineal múltiple (x1, x2, y)
     */
    public void despliegaPuntosRLM(double puntos[][]) {
        System.out.println("Puntos para regresion lineal multiple:");
        System.out.println("   x1\t    x2\t     y");
        for (double[] p : puntos) {
            System.out.printf("%8.4f\t%8.4f\t%8.4f%n", p[0], p[1], p[2]);
        }
        System.out.println();
    }

    /**
     * Calcula la regresión lineal múltiple y = a0 + a1*x1 + a2*x2
     * 
     * @param puntos matriz de datos (x1, x2, y)
     * @return arreglo de coeficientes [a0, a1, a2]
     */
    public double[] regresionLinealMultiple(double puntos[][]) {
        double[][] A = creaMatrizSumatoriasRLM(puntos);

        
        SolucionEcuaciones solver = new SolucionEcuaciones();
        double[] x = new double[A.length];
        double[] coef = solver.gaussJordan(A, x);

        System.out.println("PASOS DEL METODO GAUSS-JORDAN (RLM)");
        for (String paso : solver.obtenerPasos()) {
            System.out.println(paso);
        }

        return coef;
    }

    /**
     * Genera la matriz ampliada de sumatorias para regresión lineal múltiple.
     * 
     * @param puntos matriz con m puntos (x1, x2, y)
     * @return matriz ampliada (3x4)
     */
    public double[][] creaMatrizSumatoriasRLM(double puntos[][]) {
        int n = puntos.length;
        double[][] A = new double[3][4];

        for (int i = 0; i < n; i++) {
            double x1 = puntos[i][0];
            double x2 = puntos[i][1];
            double y = puntos[i][2];

            A[0][0] += 1;
            A[0][1] += x1;
            A[0][2] += x2;
            A[0][3] += y;

            A[1][0] += x1;
            A[1][1] += x1 * x1;
            A[1][2] += x1 * x2;
            A[1][3] += x1 * y;

            A[2][0] += x2;
            A[2][1] += x1 * x2;
            A[2][2] += x2 * x2;
            A[2][3] += x2 * y;
        }
        return A;
    }

    /**
     * Despliega la función lineal múltiple ajustada.
     * 
     * @param a arreglo con los coeficientes [a0, a1, a2]
     */
    public void despliegaFuncionLineal(double a[]) {
        System.out.printf("y = %.6f + %.6f*x1 + %.6f*x2%n", a[0], a[1], a[2]);
    }
}
