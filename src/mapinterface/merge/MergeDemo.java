package mapinterface.merge;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MergeDemo {

	
	public static void main(String[] args) {
		
		List<String> strings = List.of("one", "two", "three", "four", "five", "six", "seven");
		
		Map<Integer, String> map = new HashMap<>();
		
		for(String word: strings) {
			
			int length= word.length();
			
//			merge(key,value,BiFunction)
			map.merge(length, word,
					
					
					(existingValue, newWord) -> existingValue + "," + newWord);
		}
		
		map.forEach((key, value) -> System.out.println(key+ " :: " + value));
	}
}
