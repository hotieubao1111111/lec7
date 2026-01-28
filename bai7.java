/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec7_2;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class bai7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        String numbers = s.replaceAll("[^0-9]", " ");
        String[] result = numbers.trim().split("\\s+");

        System.out.print("Numbers: ");
        for (String num : result) {
            System.out.print(num + " ");
        }
    }

}
