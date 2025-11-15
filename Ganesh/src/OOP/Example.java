package OOP;

public class Example 
{
static int max(int a, int b)
{
	return a>b?a:b;
	}
static double max(double a, double b)
{
	return a>b?a:b;
	}
static char max(char a, char b)
{
	return a>b?a:b;
	}
int length,height,widhth;
Example()
{
	length=5;
	height=6;
	widhth=7;
	}
Example(int a,int b,int c)
{
	length=a;
	height=b;
	widhth=c;
	}
Example(int a)
{
	length=height=widhth=a;
	}
boolean isEqual(Example a) // reference object no new object created
{
	a.length++;
	if(length==a.length && height==a.height && widhth==a.widhth)
		return true;
	return false;

	}
Example(Example e2) 
{
	length=e2.length;
	height=e2.length;
	widhth=e2.widhth;
	}
static void increment(int a) // new memory allocated under same datatype
{
	a++;
	System.out.println(a);
	
}
Example doubleBox()
{
	Example temp=new Example(2*length,2*widhth,2*height);
	return temp;
	
	}
static int fact(int a) // find the factorial value
{
	if(a==0)  //10*fact(a-1) repeat calling the same method until a value 0 
		return 1; // this return used to stop the function otherwise infinite function
	return a*fact(a-1); // calling the same function from the function
	}

	public static void main(String[] args) 
	{
		
	System.out.println(max(7,5));
	System.out.println(max(7.5,8.2));
	System.out.println(max('p','P')); // it is used to compare integer ascii coe
	System.out.println(Math.abs(12.7)); //inbuilt absolute method
	Example E=new Example(); // constructor overloading
	Example E1=new Example(4,5,6);
	Example E2=new Example(12);
	System.out.println("E1==E2 "+E1.isEqual(E2)); // call by reference heap
	System.out.println("Call by reference"+E2.length); // 
	Example E3=new Example(E1); // dynamic memory allocation heap storage
		int a=10; // stack memory allocation
	increment(a); //memory allocation call by value
	System.out.println(a); // it just passing the assigned values
	Example E4=E1.doubleBox();
	System.out.println(E4.widhth);
	System.out.println(fact(a)); //recursion method  
	}

}
