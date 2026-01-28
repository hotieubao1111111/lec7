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
public class bai6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        System.out.print("Word to replace: ");
        String oldWord = sc.nextLine();

        System.out.print("Replacement word: ");
        String newWord = sc.nextLine();

        String result = s.replace(oldWord, newWord);
        System.out.println("Result: " + result);
    }
}
