package utils;

import java.util.Scanner;

public class InputHelper 
{
    private final Scanner sc = new Scanner(System.in);

    public String prompt(String label) 
    {
        System.out.print(label + ": ");
        return sc.nextLine();
    }

    public int promptInt(String label) 
    {
        System.out.print(label + ": ");
        
        while (!sc.hasNextInt()) 
        {
            sc.next(); 
            System.out.println("Please enter a number: ");
        }
        
        int v = sc.nextInt();
        sc.nextLine(); 
        return v;
    }
    
    public void close() 
    {
        sc.close();
    }
}
