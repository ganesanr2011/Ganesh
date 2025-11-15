package Paclage;

import java.util.Scanner;

public class Loops {

	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the list of numbers to print odd");
		int j= scan.nextInt();
		for(int i=1;i<=j;i++) 
		{
			//if(i%2!=0) // find odd numbers from user input
				//System.out.print(i+" ");
				System.out.print(2*i-1+" ");// find first odd numbers 
		}
int num=100, i=1, sum=0;
while(i<=num) //find sum of n numbers
{
	sum+=i;//sum=sum+i;
	i++;
	}
System.out.println(sum);
int a,fac=5,fact=1;
if (fac<0)
	System.out.println("Factorial number is not valid");
else if(fac==0)
	System.out.println("Factorial number of zero is 1 ");
else for(a=1;a<=fac;a++)
{
	fact*=a;//fact=fact*a;
}
System.out.println(fact);
int n=10;
for(int k=1;k<=n;k++)
{
	for(int s=1;s<=k;s++)
{
	System.out.print(s);
	}
System.out.println();
}
System.out.println("Enter the number");
int z=scan.nextInt();
for(;z>=0;z--)
	if(z%10==0)
	{	System.out.println(z);
break;
}
double b;double su=0.0;
System.out.println("Enter the list of numbers until negative");
while(true) {
	b=scan.nextDouble();
	if(b<0)
	break;
	su=su+b; 
	}
System.out.println(su);
int m=5;
for(int o=1;o<=m;o++)
{
	for(int p=1;p<=o;p++)
{
		if(o==4&&p==4)
		break;
	System.out.print(p);
	}
System.out.println();
}
}
}