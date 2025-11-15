package newString;

public class Array1 {

	public static void main(String[] args) {
		int a[][]= {
				{10,20,41,37},
				{100,200,300,400},
				{11,21,31,56},
				{2,5,9,47}};
		int sum=0;
		int sum1=0;
		System.out.println(a.length);
		System.out.println(a[3].length);
for(int r=0;r<=3;r++)
{
	for(int c=0;c<=3;c++) {
		System.out.print(a[r][c]+" ");
			if(a[r][c]%2==0)
			System.out.println("Even numbers "+a[r][c]);
			else
				System.out.println("Odd numbers "+a[r][c]);
		sum+=a[r][c];
						
	}System.out.println();
	System.out.println(sum);
	}
for(int ar[]:a)
{
	for(int x:ar)
	{
		System.out.print(x+" ");
		sum1+=x;
	}System.out.println();
	System.out.println(sum1);
	}
	}

}
