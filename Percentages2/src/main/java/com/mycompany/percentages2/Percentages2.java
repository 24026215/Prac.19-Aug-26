/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages2;

/**
 *
 * @author ronew
 */
import java.util.Scanner;

public class Percentages2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double a = scanner.nextDouble();

        System.out.print("Enter the second number: ");
        double b = scanner.nextDouble();

        computePercent(a,b);

        computePercent(a,b);
    }

    public static void computePercent(double num1, double num2) {

        double percent = (num1/num2) * 100;

        System.out.println(num1 + " is " + percent
                + " percent of " + num2);
    }
}