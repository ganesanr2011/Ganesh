package newString;

public class PrimeNew {

	public static void main(String[] args) {
		int n=9;
		int count=0;
		if(n>1)
		{
			for(int i=1;i<=n;i++)
			{
				if(n%i==0)
					count++;
			}
			if(count==2)
				System.out.println(n+"is a prime number");
			else
				System.out.println(n+"is not a prime number");
		}else
		{
			System.out.println(n +"is not a prime Number");
		}

	}

}
