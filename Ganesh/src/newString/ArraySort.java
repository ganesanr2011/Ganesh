package newString;
import java.util.*;
public class ArraySort {
static void sum(int x, double y) {
	System.out.println(x+y);
}
	public static void main(String[] args) {
		int a[]= {10,20,40,60,70,80,18};
		int find=40;
		boolean status=false;
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==find)
			{	
				System.out.println(+find+" Element found");
			status=true;
			break;// for sorting once found the match exit loop
			}
		}
		if(status==false)
		{
		System.out.println(+find+" Element not found");
			}
		char b[]= {'s','b','x','d'};
		System.out.println(Arrays.toString(b));
		Arrays.sort(b);
		System.out.println(Arrays.toString(b));
		char c[]= {'S','b','A','c'};
		System.out.println(Arrays.toString(c));
		Arrays.sort(c);
		System.out.println(Arrays.toString(c));
		String d[]={"Ganesan","murugeshsri","Sakthi","sasthik"};
		System.out.println(Arrays.toString(d));
		Arrays.sort(d);
		System.out.println(Arrays.toString(d));
		for(int i=a.length-1;i>=0;i--)
		{
			System.out.println(a[i]);
		}
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter string");
		String sa=sc.next();
		System.out.println(sa);
		int a3[]=new int[5];
		for(int i=0;i<a3.length;i++)
		{
			System.out.println("Enter data for Array position"+i+" :");
	a3[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(a3));
		sum(5,2);
	}

}
