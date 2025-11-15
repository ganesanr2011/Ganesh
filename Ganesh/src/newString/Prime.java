package newString;
public class Prime {
public static boolean isPrime(int n) {
	if(n<=1)
		return false;
	if(n==2)
		return true;
	if(n%2==0)
		return false;
	for(int i=3;i*i<=n;i+=2)
	{
		if(n%i==0)
			return false;
		}return true;
}
	public static void main(String[] args) {
		int num1=56;
		int num2=41;
		int num3=2;
		int num4=1;
		int num5=5;
		System.out.println(num1+" is prime "+isPrime(num1));
		System.out.println(num2+" is prime "+isPrime(num2));
		System.out.println(num3+" is prime "+isPrime(num3));
		System.out.println(num4+" is prime "+isPrime(num4));
		System.out.println(num5+" is prime "+isPrime(num5));
	}

}
