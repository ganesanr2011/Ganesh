package Paclage;
import java.util.Scanner;
public class Scan {

	public static void main(String args[]) 
	{
      Scanner sc1=new Scanner(System.in);
      System.out.println("What is your name?");
      String name= sc1.nextLine();
      System.out.println("What is your rating from 1 to 5");
      int rating=sc1.nextInt();
      System.out.println("Hello  "+name+" You rated us "+rating);
      System.out.println("Enter your Email ");
      sc1.nextLine();
      String name1= sc1.nextLine();
      System.out.println(name+" your email "+name1);
      System.out.println("True or False?");
      boolean status=sc1.nextBoolean();
      System.out.println("Ganesan wife is Murugeshsri "+status);
      System.out.println("Enter your desired number to form pyramid");
      int name2=sc1.nextInt();
      System.out.println("    "+name2);
      System.out.println("  "+name2+" "+name2+" "+name2);
      System.out.println(name2+" "+name2+" "+name2+" "+name2+" "+name2+" ");

      	}

}
