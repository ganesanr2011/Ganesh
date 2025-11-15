package newString;
import java.util.*;
public class Newstring1 {
//public static void revDigit(int n) {
	
	public static void main(String[] args) {
		String os="Sakthisasthik";
		String ns="";
		char s[]=os.toCharArray();
		for(int i=os.length()-1;i>=0;i--)
		{
			//ns+=os.charAt(i);
			ns=ns+s[i];
			
			}
		System.out.println("Original String "+os);
		System.out.println("New String "+ns);
		System.out.println(os.length());
		System.out.println("Sakthisasthik".length());
		String os1="Ganesan Murugeshsri";
		StringBuilder ns1=new StringBuilder(os1);
		//String final1 =ns1.toString();
		ns1=ns1.reverse();
		System.out.println("Original string "+os1);
		//System.out.println("New string "+final1);
		System.out.println("Reversed string "+ns1);
		//int num=123456789;
		//System.out.println(revDigit(num));
		System.out.println(os.concat(ns).concat(os1).concat(os1));
		int ornum=123456789;
		int oo=ornum;
		int rv=0;
		while(ornum>0) {
			int digit=ornum%10;
			 rv=rv*10+digit;
			ornum=ornum/10;
			} 
		System.out.println(+rv);
		if(oo==rv)
			{	System.out.println("Given number is paldrome");}
			else
				{System.out.println("Given number not paldrone");}
		int count=0;
	if(oo==0)
		count=1;
	else
		while(oo>0) {
			oo/=10;
			count++;
		}
	System.out.println(+count);
	int a1=1234567891;
	int odd=0;
	int even=0;
	int sum=0;
	if(a1==0)
		System.out.println("value is one");
	else
		while(a1>0) {
		
			int dig=a1%10;
			sum+=dig;
	if(dig%2==0)
	 even++;
	else
		odd++;
	a1/=10;
	}
	System.out.println(even);
	System.out.println(odd);
	System.out.println(sum);
	String a="  Welcome Java Automation  ";
	System.out.println(a.trim());
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter character value");
	char ac =sc.next().charAt(0);
	System.out.println(ac);
	System.out.println(a.replace('a','k'));
	String a2=" Selenium";
	System.out.println(a2.substring(4,8));
	System.out.println(a2.toUpperCase());
	System.out.println(a2.toLowerCase());
	String a4[]=a2.split("n");
	System.out.println(a4[0]);
	System.out.println(a4[1]);
	System.out.println(a2.replace("S",""));
	String aa= "ajdo@njhbgffj45631#!~7897";
	aa=aa.replace("{a-zA-Z0-9}", "");
	System.out.println(aa);
	
	}
}

