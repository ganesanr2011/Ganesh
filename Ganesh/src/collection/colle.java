package collection;

import java.util.ArrayList;
import java.util.Iterator;

public class colle {

	public static void main(String[] args) {
		//ArrayList<Integer> AN=new ArrayList<Integer>();
		ArrayList AN=new ArrayList();
		AN.add(100);
		AN.add(10.25);
		AN.add('A');
		AN.add("Welcome");
		AN.add(true);
		AN.add("Ganesan");
		AN.add("for Automation");
		System.out.println("Size of an Array "+AN.size());
		System.out.println("Print Array "+AN);
		AN.remove(5);
		System.out.println("New list after remove Print Array "+AN);
		AN.add(4,"Null");
		System.out.println("New list after add Print Array "+AN);
		AN.set(4,"java");
		System.out.println("New list after add Print Array "+AN);
		System.out.println(AN.get(3));
		/*for(int i=0;i<AN.size();i++)
		{
			System.out.println(AN.get(i));
		}
		for(Object x:AN)
		{
			System.err.println(x);
		}*/
 Iterator it=AN.iterator();	
 while(it.hasNext()) {
	 System.out.println(it.next());
	 System.out.println("Is Array list empty "+AN.isEmpty());
	 //AN.remove(2);// remove single element from arraylist
	 //AN.clear(); //clear the entire array list
	 ArrayList AN2= new ArrayList();
	 AN2.add('A');
	 AN2.add("Welcome");
	 AN2.add(true);
	 AN.removeAll(AN2);
	 System.out.println(AN);
 }
	}

}
