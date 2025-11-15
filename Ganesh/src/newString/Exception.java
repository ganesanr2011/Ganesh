package newString;
import java.util.*;
public class Exception {

	public static void main(String[] args) {
		int a[]=new int[5];
		System.out.println("Program started");
		Scanner sc= new Scanner(System.in);
	    System.out.println("Enter the number from [0-4]");
	    int b=sc.nextInt();
	    System.out.println("Enter value");
	     int c=sc.nextInt();
	    a[b]=c;
	    System.out.println(a[b]);
	    System.out.println("Program completed");
	    String s="8765214";
	    int s1=Integer.parseInt(s);
	    System.out.println(s1);
	    String ss=null;
	    try {
	    System.out.println(ss.length());
	    }
	    catch(NullPointerException e) 
	    {
	        	System.out.println(e.getMessage());
	    }
	    }	}


