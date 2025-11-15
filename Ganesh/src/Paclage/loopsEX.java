package Paclage;
import java.util.Scanner;
public class loopsEX
{
public static void main(String[] args) 
{
	Scanner scan=new Scanner(System.in);
	System.out.print("Odd numbers from zero to 100  ");
int c=scan.nextInt();
	for(int i=1; i<=c;i++)//print odd numbers
	  if(i%2!=0)
  		System.out.print(i+" ");
		System.out.print("\n");
	//outerLoop:
for(int a=1;a<=7;a++)
{
	innerLoop:
	for(int b=1;b<=a;b++) // nested for loop
	{
	//f(a==3 && b==3)
	//break outerLoop; labeled break/ continue
System.out.print(b); // printed triangle using nested loop
}
System.out.print("\n");
}
Scanner sca=new Scanner(System.in);
System.out.println("Enter the value");
int d=sca.nextInt();
while(true)// instead of while(d>=0)
{
if(d%10==0)// get number which is divided by 10
{
System.out.println(d);
break;
}
d--;
}
int a1[]= {21,85,63,75,94,87,14,76,28};
for(int a2=0;a2<a1.length;a2++) //loop used in arrays
	System.out.println(a1[a2]);
	
int a3[]=new int[5];
Scanner sc=new Scanner(System.in);
System.out.println("Enter 5 integer number");
for(int a4=0;a4<a3.length;a4++)
a3[a4]= sc.nextInt();
for(int a4=0;a4<a3.length;a4++) //loop used in arrays
	System.out.println(a3[a4]);

}}