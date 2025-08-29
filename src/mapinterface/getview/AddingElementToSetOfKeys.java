package mapinterface.getview;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class AddingElementToSetOfKeys {

	public static void main(String[] args) {
		
		Map<Integer, String> map= new HashMap<>();
		map.put(1, "one");
		map.put(2, "two");
		map.put(3, "thrre");
		map.put(4, "four");
		map.put(5, "five");
		map.put(6, "six");
		
		Set<Integer> keys= map.keySet();
		
//		adding element to key set
//		 java.lang.UnsupportedOperationException
		keys.add(7);
		
	}
}
