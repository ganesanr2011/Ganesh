package newString;

public class Wrapper {

	public static void main(String[] args) {
		String s1="124";
		String s2="4568";
		System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2));
		String s3="10.95";
		String s4="897.6845";
		System.out.println(Double.parseDouble(s3)+Double.parseDouble(s4));
		String s5="true";
		System.out.println(Boolean.parseBoolean(s5));
		String s6="false"; // other than true it will return false output
		System.out.println(Boolean.parseBoolean(s6));
		int a=10;
		double b=10.9;
		char c= 'A';
		boolean d=true;
		String s=String.valueOf(a);
		String s7=String.valueOf(b);
		String s8=String.valueOf(c);
		String s9=String.valueOf(d);
		System.out.println(s);
		System.out.println(s7);
		System.out.println(s8);
		System.out.println(s9);
	}
	}


