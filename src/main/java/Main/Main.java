/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package Main;

import java.util.Scanner;

/**
 *
 * @author 1072616331
 */
public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double x = scan.nextDouble();
        double y = scan.nextDouble();

        if (x == 0 && y == 0) {
            System.out.println("Origem");

        } else {
            if (y > 0 && x > 0) {
                System.out.println("Q1");

            } else {
                if (y > 0 && x < 0) {
                    System.out.println("Q2");
                } else {
                    if (y < 0 && x < 0) {
                        System.out.println("Q3");
                    } else {
                        if (y < 0 && x > 0) {
                            System.out.println("Q4");
                        } else {
                            if (y != 0 && x == 0) {
                                System.out.println("Eixo Y");
                            } else {
                                if (x != 0 && y == 0);
                                System.out.println("Eixo X");
                            }
                        }
                    }
                }
            }
        }
    }
}
