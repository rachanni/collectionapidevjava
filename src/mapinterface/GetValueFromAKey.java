package mapinterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GetValueFromAKey {

	
	public static void main(String[] args) {
		
		Map<Integer, String> map= new HashMap<>();
		
		map.put(1, "one");
		map.put(2, "two");
		map.put(3, "three");
		
		System.out.println("map = "+map);
		
		List<String> values= new ArrayList<>();
		
		for(int key=0; key<5; key++) {
			String value= map.getOrDefault(key, "UNDEFINED");
			values.add(value);
			
		}
		
		System.out.println("values= "+values);
		
		System.out.println("map = "+map);
		
	}
}
