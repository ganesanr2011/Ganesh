package collection;
import java.util.*;
import java.util.Map.Entry;
import java.io.*;
public class Hashmaps {

	public static void main(String[] args) {
		HashMap<Integer,String> hm= new HashMap<Integer,String>();
		hm.put(101,"Ganesan");
		hm.put(102,"Sakthisasthik");
		hm.put(103,"Murugeshsri");
		hm.put(104,"Hashwanth");
		hm.put(103,"Sugirthan");
		hm.put(106,"Sakthika");
		hm.put(102,"Keerthana");
		System.out.println(hm);
		System.out.println(hm.size());
		hm.remove(104);
		System.out.println(hm);
		System.out.println(hm.get(106));
		System.out.println(hm.keySet());
		System.out.println(hm.values());
		System.out.println(hm.entrySet());
		for(int x:hm.keySet()) 
		{
			System.out.println(x+"  "+hm.get(x));
		}
Iterator<Entry<Integer, String>> il= hm.entrySet().iterator();
while(il.hasNext()) {
	Entry <Integer,String> entry=il.next();
	System.out.println(entry.getKey()+"   "+entry.getValue());
}

				
	}

}
