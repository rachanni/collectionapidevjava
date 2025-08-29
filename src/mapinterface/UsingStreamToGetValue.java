package mapinterface;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class UsingStreamToGetValue {

	public static void main(String[] args) {
		
		
Map<Integer, String> map= new HashMap<>();
		
		map.put(1, "one");
		map.put(2, "two");
		map.put(3, "three");
		
		List<String> values= IntStream.range(0,5)
				 .mapToObj(key -> map.getOrDefault(key, "UNDEFINED"))
				 .collect(Collectors.toList());
		
		System.out.println(values);
	}
}
