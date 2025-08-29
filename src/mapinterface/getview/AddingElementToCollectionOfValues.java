package mapinterface.getview;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class AddingElementToCollectionOfValues {

	
	public static void main(String[] args) {
		
		Map<Integer, String> map= new HashMap<>();
		map.put(1, "one");
		map.put(2, "two");
		map.put(3, "thrre");
		map.put(4, "four");
		map.put(5, "five");
		map.put(6, "six");

		
		Collection<String> values= map.values();
		
//		adding element to values
//		java.lang.UnsupportedOperationException
		values.add("seven");
	}
}
