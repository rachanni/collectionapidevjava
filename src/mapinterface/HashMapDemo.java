package mapinterface;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

	
	public static void main(String[] args) {
		
		Map<String, Integer> map= new HashMap<>();
		
		map.put("one", 1);
		map.put("two", null);
		map.put("three", 3);
		map.put("four", null);
		map.put("five", 5);
		
		System.out.println(map);
		
//		java.lang.NullPointerException
//		how to fix this code is given in PutIfAbsentDemo.java
		for(int value: map.values()) {
			System.out.println("value= "+value);
		}
		
		
	}
}
