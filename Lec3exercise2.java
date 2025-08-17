
package Lec3scanner;
import java.util.Scanner;


public class Lec3exercise2 {
    public static void main(String[] args) {
        
    
            Scanner keyboard = new Scanner (System.in);
           
            System.out.println("enter your name:");
            String sentence = keyboard.nextLine();
            System.out.println("enter your age:");
            int age=keyboard.nextInt();
            System.out.println("Hello "+sentence+" you are "+age+" years old.");
}
}