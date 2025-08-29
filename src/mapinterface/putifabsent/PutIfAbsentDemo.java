package mapinterface.putifabsent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PutIfAbsentDemo {

	public static void main(String[] args) {
		
		List<String> strings= List.of("one", "two", "three", "four", "five", "six", "seven");
		
		Map<Integer, List<String>> map= new HashMap<>();
		
		for(String word: strings) {
			
			int length= word.length();
			
			map.putIfAbsent(length, new ArrayList<>());
			
//			check if you comment below line
			map.get(length).add(word);
		}
		
		map.forEach((key, word) -> System.out.println(key + " :: " + word));
	}
}
