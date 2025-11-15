package Paclage;

public class First {

	public static void main(String[] args)
	{
		double ticket_Price= 128.796; // variable declaration and assigning
		boolean $paid =false; // variable declaration we can use _ $ only
		String _s="98721235nh!@#$"; // Literals giving values to the variables
		char $_='Q';
		System.out.println(ticket_Price);
		System.out.println($paid);
		/*Sakthisasthik
		 * Ganesan
		 * Murugeshsri
		 */
		System.out.println(_s);
		System.out.println($_);
		System.out.println(ticket_Price+" "+$paid +" " + _s +"  "+$_);
		System.out.println(" Hello world");
		System.out.println(" Hello\n world"); //escape sequence new line
		System.out.println("\" Hello world\"");// with double quotation
		System.out.println("\\ Hello world");// with backslash
		System.out.println("\t Hello world");// insert a tab
		System.out.println("\f Hello world");// f indicate
		int a=0xA;  // zero x Hexadecimal number
		long b=7l; // long literal
		int c=010;// optal number
		int d=0b1010101; // we can assign binary value literals
		int e=123_456_7890;// can use underscore instead of cama
		double f=3.14159;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(e);
		System.out.println(f);
		byte g=124; // type casting
		int h;
		h=g;// automatic/implicit type conversion
		g=(byte)h;// explicit type conversion
		System.out.println(h);
		System.out.println(g);
	}
}
