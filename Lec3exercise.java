
package Lec3scanner;

import java.util.Scanner;

public class Lec3exercise {
    public static void main(String[] args) {
           Scanner keyboard = new Scanner (System.in);
           
           System.out.println("enter a sentence:");
           String sentence = keyboard.nextLine();
           System.out.println("enter a int:");
           int i=keyboard.nextInt();
           System.out.println("Sentence after: "+sentence+i);

    }
    
}
