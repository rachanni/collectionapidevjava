package mapinterface;

import java.util.HashMap;
import java.util.Map;

public class PutIfAbsentDemo {

	
	public static void main(String[] args) {
		
		Map<String, Integer> map= new HashMap<>();
		
		map.put("one", 1);
		map.put("two", null);
		map.put("three", 3);
		map.put("four", null);
		map.put("five", 5);
		
		System.out.println(map);
		
//		how it fixes?
//		for each key putIfAbsent() will be called
//		if the value is null then it will be replaced by -1
		for(String key: map.keySet()) {
			map.putIfAbsent(key, -1);
		}
		
//		java.lang.NullPointerException
//		how to fix this code is given in PutIfAbsentDemo.java
		for(int value: map.values()) {
			System.out.println("value= "+value);
		}
		
		System.out.println(map);
		
		
	}
}
