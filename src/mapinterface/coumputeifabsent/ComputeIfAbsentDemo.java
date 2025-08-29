package mapinterface.coumputeifabsent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ComputeIfAbsentDemo {

	
	public static void main(String[] args) {
		
		List<String> strings= List.of("one", "two", "three", "four", "five", "six", "seven");
		
		Map<Integer, List<String>> map= new HashMap<>();
		
		
		for(String word: strings) {
			
			int length= word.length();
			
//			map.computeIfAbsent(length, new ArrayList<>()).add
			
//			computeIfAbsent(key, Function )
			
//			to implement a multi-value map, Map<K,Collection<V>>, supporting multiple values per key:

//			 map.computeIfAbsent(key, k -> new HashSet<V>()).add(v);
			
			map.computeIfAbsent(length, key -> new ArrayList<>()).add(word);
			
			
		}
		
		map.forEach((key, word) -> System.out.println(key + " :: " + word));
	}
}
