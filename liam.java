import java.util.Scanner;

public class liam {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        
        System.out.print("Enter name: ");
        String name = input.nextLine();
        
       
        System.out.print("Enter your address: ");
        String address = input.nextLine();
        
       
        System.out.print("Enter your age: ");
        int age = input.nextInt(); 
       
        input.nextLine();
        
        
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Age: " + age);
        
        input.close(); 
    }
}
