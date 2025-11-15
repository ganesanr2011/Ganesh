package Paclage;
import java.util.Scanner;
public class loopdemo 
{
	public static void main(String[] args) 
	{
		int i;
for(i=1;i<=5;i++) //i- iterator
{
	System.out.print(i);
	}
System.out.println("   outside loop value  "+i);
	
int j=1;
while(j<=5)  // using while loop instead of for loop
{
System.out.print(j);
j++;
}
int a=1;
int b,c;
Scanner scan = new Scanner(System.in);
System.out.println("How many times you want to count");
b=scan.nextInt();
//for(a=1;a<=b;a++)
//System.out.print(a);
while(a<=b) // while loop
{
 System.out.print(a); a++;
}
do     // do while loop
{
 System.out.print(a); a++;
}while(a<=b);


}}
