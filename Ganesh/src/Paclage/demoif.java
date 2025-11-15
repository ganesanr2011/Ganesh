package Paclage;
import java.util.Scanner;
public class demoif {

	public static void main(String[] args) 
	{
			int num;
	Scanner scan =new Scanner(System.in);
	System.out.println("Enter your value");
    num=scan.nextInt();
    if(num>0)
    	System.out.println("Entered value valid "+num);
    else if(num==0) // else if ladder
    	{
    		System.out.println("Entered value neutral  -5"+ num);    	  			
    	}
    	else
    	System.out.println("Entered value invalid "+num);
    
   int mark;
   System.out.println("Enter your mark");
   mark=scan.nextInt();
   if (mark>=90)
	   System.out.println("Grade A");
   else if(mark>=80)
	   System.out.println("Grade B");
   else if(mark>=70)
	   System.out.println("Grade C");
   else System.out.println("Grade X");
	   
   int a=20, b=30;
   int max;
   max=(a>b)?a:b; // conditional operator
   System.out.println(max);
  int d1, e1;
  Scanner swift= new Scanner(System.in);
  System.out.println("Enter first number");
  d1=swift.nextInt();
  System.out.println("Enter Second number");
  e1=swift.nextInt();
  char operator;
  System.out.println("Enter your operator + - * / %");
  operator= swift.next().charAt(0);
  // switch & if else selection statement
  switch(operator)
  {
  	  case '+':
		  System.out.println(d1+"+"+e1+"="+(d1+e1));
		  break;
  	case '-':
		  System.out.println(d1+"-"+e1+"="+(d1-e1));
		  break;
  	case '*':
		  System.out.println(d1+"*"+e1+"="+(d1*e1));
		  break;
  	case '/':
		  System.out.println(d1+"/"+e1+"="+(d1/e1));
		  break;
  	case '%':
		  System.out.println(d1+"%"+e1+"="+(d1%e1));
		  break;
		  default:
		  System.out.println("Please enter valid operator");
  }   
  int a3;
  System.out.println(" Enter day value");
  a3=swift.nextInt();
  switch(a3)
  {
  	  case 1:
		  System.out.println(a3+"- Sunday");
		  break;
  	case 2:
		  System.out.println(a3+"- Monday");
		  break;
  	case 3:
		  System.out.println(a3+"- Wednesday");
		  break;
  	case 4:
		  System.out.println(a3+"- Thursday");
		  break;
   	case 5:
		  System.out.println(a3+"- Friday");
		  break;
   	case 6:
		  System.out.println(a3+"- Saturday");
		  break;
     case 7:
	  System.out.println(a3+"- Tuesday");
	  break;
	  default:
		  System.out.println("please enter days frin 1 to 7");
}
  System.out.println("Enter any letter from a to z");
  char ab= swift.next().charAt(0);
  switch (ab) {
  case 'a':
  case 'e':
  case 'i':
  case 'o':
  case 'u':
	System.out.println("You have entered "+ab+ " which is a vowel");
	break;
default:
    System.out.println("You have entered"+ab+ " which is not a vowel");
  }
	}
}
