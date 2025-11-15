package stringss;

public class mani {

	public static void main(String[] args) {
		String s="Welcome",s2="Java",s1="  Automation  ";
		System.out.println(s.length());
		System.out.println("Murugeshsri".length());
		System.out.println(s+s2);
		System.out.println(s.concat(s2).concat(s1));
		System.out.println(s1.trim().length());
		String a="Ganesan ";
		System.out.println(a.charAt(6));
		System.out.println(" Murugeshsri".charAt(5));
		System.out.println(a.contains("se"));
		System.out.println(a.contains("an"));
		System.out.println(a.equals("Ganesan "));
		System.out.println(a.equals("ganesan"));
		System.out.println(a.equalsIgnoreCase("GANESAN "));
		String a1="Ganesan is a very good man he is living with his family";
		System.out.println(a1.replace("s","X"));
		System.out.println(a1.replace("an","WW"));
		int age =10;
		String k=(age>=25)?"eligible":"not eligible";
		System.out.println(k);
		int i=1;
		while(i<=10) {
			if(i%2==0)
				System.out.println(i+". Even Number");
			else
				System.out.println(i+". Odd Number");
			i++;
		}
			for(int i1=1;i1<=10;i1++)
			{
				if(i1==8||i1==3||i1==6) 
				continue;// break it will stop the program once con met
				System.out.println(i1);
			}
	}

}
