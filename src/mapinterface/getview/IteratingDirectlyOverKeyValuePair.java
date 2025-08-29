package mapinterface.getview;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class IteratingDirectlyOverKeyValuePair {

	public static void main(String[] args) {
		
		Map<Integer, String> map= new HashMap<>();
		map.put(1, "one");
		map.put(2, "two");
		map.put(3, "thrre");
		map.put(4, "four");
		map.put(5, "five");
		map.put(6, "six");
		
//		iterating directly over key-value pair
		
//		Entry<Integer, String> entries= 
		
		Set<Map.Entry<Integer, String>> entries= map.entrySet();
		
		for(Map.Entry<Integer, String> x: entries) {
			System.out.println("entry= "+ x);
		}
	}
}
