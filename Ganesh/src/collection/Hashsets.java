package collection;

import java.util.ArrayList;
import java.util.HashSet;

public class Hashsets {

	public static void main(String[] args) {
	HashSet hs=new HashSet();
	hs.add(100);
	hs.add(10.7);
	hs.add("Welcome");
	hs.add(100);
	hs.add('A');
	hs.add(true);
	hs.add("Welcome");
	hs.add(null);
	hs.add(null);
	ArrayList AL1=new ArrayList(hs);
	System.out.println(AL1);
	System.out.println(hs);
	hs.remove(10.7);
	System.out.println("After remove one element"+hs);
	ArrayList AL=new ArrayList(hs);
	System.out.println(AL);
	System.out.println(AL.get(3));
	
	}

}
