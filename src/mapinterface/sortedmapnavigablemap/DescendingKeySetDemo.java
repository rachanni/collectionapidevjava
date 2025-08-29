package mapinterface.sortedmapnavigablemap;

import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.TreeMap;

public class DescendingKeySetDemo {

	public static void main(String[] args) {
		
		NavigableMap<Integer, String> map= new TreeMap<>();
		map.put(1, "one");
		map.put(2,  "two");
		map.put(3, "three");
		map.put(4, "four");
		map.put(5, "five");
		
		
		map.keySet().forEach(key -> System.out.print(key + " "));
		System.out.println();
		
//		fetch key in descending order
		NavigableSet<Integer> descendingKeys= map.descendingKeySet();
		descendingKeys.forEach(key -> System.out.print(key + " "));
	}
}
