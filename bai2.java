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
public class bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine().trim();

        if (s.isEmpty()) {
            System.out.println("Number of words: 0");
        } else {
            String[] words = s.split("\\s+");
            System.out.println("Number of words: " + words.length);
        }
    }
    
}
