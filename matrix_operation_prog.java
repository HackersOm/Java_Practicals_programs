// This is 2 practical to create a program to implement matrix operations.


package com.ompkg;

import java.util.Scanner;

class Matrix {
    int rows, cols;
    int[][] data;

     
    Matrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        data = new int[rows][cols];
    }

     
    void inputMatrix(Scanner sc) {
        System.out.println("Enter elements of matrix (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                data[i][j] = sc.nextInt();
    }

     
    void displayMatrix() {
        for (int[] row : data) {
            for (int val : row)
                System.out.print(val + "\t");
            System.out.println();
        }
    }

     
    Matrix add(Matrix m) {
        Matrix result = new Matrix(rows, cols);
        if (rows != m.rows || cols != m.cols) {
            System.out.println("Addition not possible. Dimensions must match.");
            return null;
        }
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result.data[i][j] = this.data[i][j] + m.data[i][j];
        return result;
    }

     
    Matrix subtract(Matrix m) {
        Matrix result = new Matrix(rows, cols);
        if (rows != m.rows || cols != m.cols) {
            System.out.println("Subtraction not possible. Dimensions must match.");
            return null;
        }
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result.data[i][j] = this.data[i][j] - m.data[i][j];
        return result;
    }

     
    Matrix multiply(Matrix m) {
        if (this.cols != m.rows) {
            System.out.println("Multiplication not possible. Cols of A must match rows of B.");
            return null;
        }

        Matrix result = new Matrix(this.rows, m.cols);

        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < m.cols; j++) {
                result.data[i][j] = 0;
                for (int k = 0; k < this.cols; k++) {
                    result.data[i][j] += this.data[i][k] * m.data[k][j];
                }
            }
        }
        return result;
    }

     
    Matrix scalarMultiply(int scalar) {
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result.data[i][j] = this.data[i][j] * scalar;
        return result;
    }

     
    Matrix transpose() {
        Matrix result = new Matrix(cols, rows);
        for (int i = 0; i < cols; i++)
            for (int j = 0; j < rows; j++)
                result.data[i][j] = this.data[j][i];
        return result;
    }
}

public class matrix_operation_prog {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         
        System.out.print("Enter rows and columns of Matrix A: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        Matrix A = new Matrix(r1, c1);
        A.inputMatrix(sc);

         
        System.out.print("Enter rows and columns of Matrix B: ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        Matrix B = new Matrix(r2, c2);
        B.inputMatrix(sc);

        System.out.println("\nMatrix A:");
        A.displayMatrix();

        System.out.println("\nMatrix B:");
        B.displayMatrix();

         
        System.out.println("\nAddition (A + B):");
        Matrix add = A.add(B);
        if (add != null) add.displayMatrix();

         
        System.out.println("\nSubtraction (A - B):");
        Matrix sub = A.subtract(B);
        if (sub != null) sub.displayMatrix();

         
        System.out.println("\nMultiplication (A x B):");
        Matrix mul = A.multiply(B);
        if (mul != null) mul.displayMatrix();

         
        System.out.print("\nEnter scalar value for multiplication: ");
        int scalar = sc.nextInt();
        System.out.println("A x " + scalar + ":");
        Matrix scalarMul = A.scalarMultiply(scalar);
        scalarMul.displayMatrix();

         
        System.out.println("\nTranspose of Matrix A:");
        Matrix transA = A.transpose();
        transA.displayMatrix();

        System.out.println("\nTranspose of Matrix B:");
        Matrix transB = B.transpose();
        transB.displayMatrix();

        sc.close();
    }
}
