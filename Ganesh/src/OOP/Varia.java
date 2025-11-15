package OOP;
import java.util.*;

public class Varia {

	public static void main(String[] args) {
		int a=11;
		System.out.println(a);
		a=11+16;
		System.out.println(a);
		a=a-7;
		System.out.println(a);
		if(a%2==0)
			System.out.println("Even number");
		else
			System.out.println("Odd mumber");
		int a1=40,a2=80,a3=120;
		if(a1>a2&&a1>a3)
			System.out.println("a1 is larger number");
		else if(a2>a3)
			System.out.println("a2 is larger number");
		else
			System.out.println("a3 is larger number");
		int a4=2;
		while(a4<=10)
		{
			System.out.println(a4);
			a4+=2;
		}
		int a5=1;
		while(true) {
			System.out.println("Ganesan");
			a5++;
			if(a5==10)
			{
				break;
			}}
		// print two dimensional array
			int b[][]= {{10,20,30,100},
					{40,50,60,200},
					{70,80,90,300}
					};
			System.out.println(b.length);
			System.out.println(b[0].length);
			
			for(int r=0;r<=b.length-1;r++)
			{
				for(int c=0;c<=b[0].length-1;c++)
				{
					System.out.print(b[r][c]+"  ");
				}
					System.out.println();
				}
			System.out.println();
		for(int b1[]:b)
		{
			for(int b3:b1)
			{
				System.out.print(b3+"  ");
			}
			System.out.println();
		}
		// search an element in an array
		int a6[]= {54,87,94,35,97,34,100};
		int ele=11;
		boolean status=false ;
		//for(int r1=0;r1<a6.length;r1++)
		for(int x:a6)
		{
			//if(a6[r1]==ele)
			if(x==ele)
			{
				System.out.println("Element found");
				status=true;
				break;
			}	
		}
		if(status==false)
		System.out.println("Element not found");
		// find duplicate element in an array
		int a7[]= {10,82,79,63,62,82,79,82,97,10};
		int num=82;
		int count=0;
		for(int value:a7)
		{
			if(value==num)
			{
				count++;
			}
		}
		System.out.println(count);
		//sorting an array
		int a8[]= {10,82,79,63,62,82,79,82,97,10};
		System.out.println("before sorting");
		for(int x:a8)
	    {
			System.out.print(x+" ");
				}
		Arrays.sort(a8);
		System.out.println("after sorting");
		System.out.println(Arrays.toString(a8));
		char a9[]= {'a','z','y','e','o'};
		System.out.println("before sorting");
		System.out.println(Arrays.toString(a9));
		Arrays.sort(a9);
		System.out.println("after sorting");
		System.out.println(Arrays.toString(a9));
		//print an array in reverse order
		char a10[]= {'a','z','y','e','o'};
		for(int a11=a10.length-1;a11>=0;a11--)
		{
			System.out.print(a10[a11]+" ");
		}
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int sc1=sc.nextInt();
		System.out.println("Entered value is "+sc1);
		System.out.println("Enter statement");
		sc.nextLine();
		String sc2=sc.nextLine();
		System.out.println("Entered value is "+sc2);
		System.out.println("Enter character value");
		char sc3=sc.next().charAt(0);
		System.out.println("Entered value is "+sc3);
	}}


