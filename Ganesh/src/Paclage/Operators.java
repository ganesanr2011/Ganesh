package Paclage;

public class Operators {

	public static void main(String[] args) 
	{
      // Arithmetic operators +-*/%	
     int a=16, b=3,c,d;
     c=a-5;
     //a=a+b;
     a +=84;// compound assignment
     a++;// post increment 
     System.out.println(a);
     ++a;// pre increment a++ and ++a both are same
     d=a+b+++c+b+++a+b;
     System.out.println(a);
     System.out.println(d);
     // Relational operator < <= > >= == !=
     
     char e='s', f='j';
     System.out.println(e<=f);
     // bitwise operator & and | OR ^ exclusive or ~ NOT or complement
     // << left shift, >> right shift, >>> right shift zero fill
     int g=9,j=12;
     int i=g&j;
     System.out.println("a&b is"+i);
     i=g|j;
     System.out.println("a|b is"+i);
     i=g^j;
     System.out.println("a^b is"+i);
     i=~g;
     System.out.println("~a"+i);
     System.out.println("left shift operation in int  " +(g<<1));
     System.out.println("left shift operation in int  " +(g<<24));
     Byte h=2;
     System.out.println("left shift operation in Byte  " +(h<<4));
     // byte promoted to int while using the operator in expression
     System.out.println("left shift operation in Byte  " +((byte)h<<4));
     // byte casting 
     int k=-5;
     System.out.println("Right shift operation   " +(k>>5));
     System.out.println("Right shift with zero fill    " +(k>>>5));
      a+=3; //compound assignment a=a+3;
      k&=1;// bitwise compound assignment a=a&1
     System.out.println(k);
     boolean l=true, m=false;// bitwise used in boolean operator
     System.out.println(l&m);
     System.out.println(l|m);
     System.out.println(l^m);
     // short circuit logical operator
     int o=20;
     System.out.println((o>10)&& (o<25));
     System.out.println((o<10)||(o>25));
     int p=12, q=10;
     int r=p*q-p%q+74/60; // operator precedence
     System.out.println(r);
     r=(p*q-p%q+74)/60;
     System.out.println(r);
     int s=15;
     s=s++ + ++s;// tricky interview question
     System.out.println(s);
     s=++s + ++s; // tricky interview question
     System.out.println(s);
     s=++s + s++;// tricky interview question
     System.out.println(s);
     int y=10,x=20;
     int z=y+++x++;
     System.out.println(y+" "+" "+x+" "+" "+z);
     z=++y + ++x;
     System.out.println(y+x);
    int a1=3, a2=4;
    System.out.println(a1&5);
    int a3=(a1^a2)^a1;
    int a4=(a1^a2)^a2;
    System.out.println(a3);
    System.out.println(a4);

     
	}

}
