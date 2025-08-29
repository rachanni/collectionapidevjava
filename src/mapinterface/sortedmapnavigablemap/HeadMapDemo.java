package mapinterface.sortedmapnavigablemap;

import java.util.HashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

public class HeadMapDemo {

	public static void main(String[] args) {
		
//		Cannot infer type arguments for HashMap<>
//		SortedMap<Integer, String> map= new HashMap<>();
		
		SortedMap<Integer, String> map= new TreeMap<>();
		map.put(1, "one");
		map.put(2, "two");
		map.put(3, "three");
		map.put(4, "four");
		map.put(5, "five");
		map.put(6, "six");
		
		
//		Map reference → only Map methods.
		Map<Integer, String> headMap= map.headMap(3);
//		CE: The method firstKey() is undefined for the type Map<Integer,String>
//		headMap.firstKey();
		
//		SortedMap reference → Map + SortedMap methods.
		SortedMap<Integer, String> headMapUsingSortedMapRef= map.headMap(3);
		int firstKey= headMapUsingSortedMapRef.firstKey();
		System.out.println("first key= "+ firstKey);
		
//		this is OK b/c key is within the range of original map.
		headMapUsingSortedMapRef.put(0, "zero");
		
//		this is RE: java.lang.IllegalArgumentException: key out of range
//		headMapUsingSortedMapRef.put(7, "seven");
	}
}
