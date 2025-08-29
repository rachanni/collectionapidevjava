package mapinterface.getview;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class GettingViewOfMap {

	public static void main(String[] args) {
		
		Map<Integer, String> map= new HashMap<>();
		map.put(1, "one");
		map.put(2, "two");
		map.put(3, "thrre");
		map.put(4, "four");
		map.put(5, "five");
		map.put(6, "six");
		
//		set of keys
		Set<Integer> keys= map.keySet();
		System.out.println("keys= "+keys);
		
//		collection of values
		Collection<String> values= map.values();
		System.out.println("values= "+ values);
		
//		set of entries
		Set<Map.Entry<Integer, String>> entries= map.entrySet();
		System.out.println("entries= "+entries);
		
	}
}
