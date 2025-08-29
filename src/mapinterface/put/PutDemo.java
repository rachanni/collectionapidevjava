package mapinterface.put;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//Suppose you have the following list of strings: [one two three four five six seven]. 
//You need to create a map, where the keys are the length of the words of that list, and 
//the values are the lists of these words. 


public class PutDemo {

	
	public static void main(String[] args) {
		
		List<String> strings= List.of("one", "two", "three", "four", "five", "six", "seven");
		
//		Map<Integer, String> map= new HashMap<>();
//		value can be more than one so created a List<String>
		Map<Integer, List<String>> map= new HashMap<>();
		
//		reading each word of list and computing its length
//		then putting that key in map
//		once we put the length as key then get its and adding its corresponding value
//		same thing repeat for each word
		for(String word: strings) {
			
			int length= word.length();
			
			if(!map.containsKey(length)) {
				
				map.put(length, new ArrayList<>());
			}
			
			map.get(length).add(word);
		}
		
		map.forEach((key, value) -> System.out.println(key + " :: "+ value));
		
	}
}
