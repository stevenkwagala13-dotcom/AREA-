/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package area.mavenproject6;

import java.util.Scanner;
public class Mavenproject6 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Scanner s = new Scanner(System.in);

        System.out.println("Enter the Length:");
        int length = s.nextInt();

        System.out.println("Enter the Width:");
        int width = s.nextInt();

        int area = length * width;

        System.out.println("Area of Rectangle: " + area);
    }
}
