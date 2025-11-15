package Paclage;
import java.util.Scanner;
public class ArrayNew 
{
	public static void main(String[] args) 
	{
		int mark[]=new int[5]; // Array declaration and initialization
		mark[0]=50;    // array should be initialized at the time of creation
		mark[1]=50;
		mark[2]=40;
		mark[3]=30;
		mark[4]=20;
		System.out.println(mark[4]);
int mar[]= {10,20,30,40,50};		
		System.out.println(mar[4]);
		int ma[][]=new int[3][4];// two dimensional array
		ma[0][3]=24;
		ma[1][2]=27;
		ma[2][2]=24;
	    ma[0][2]=24;
	    System.out.println(ma[1][2]);
	    int ma1[][]= {{10,20,30,40},{1,2,3,4},{5,6,7,8},{21,22,23,4}};
	    System.out.println(ma1[2][3]);
	    int[] a = new int[6];
	    int sum=0;
	    Scanner scan= new Scanner(System.in);
	    System.out.println("Enter the numbers");
	    for(int i=0;i<a.length;i++)
	    	a[i]=scan.nextInt();
	    for(int i=0;i<a.length;i++)
	    	System.out.println(a[i]);
	    for(int x:a) // for each loop used to take the array values one by one
	    	{
	    	System.out.println(x);
	  	    sum+= x;
	}System.out.println(sum);
	    }
}
