package mapinterface.lambdaexpression;

import java.util.HashMap;
import java.util.Map;

public class ReplaceAllValue {

	public static void main(String[] args) {
		
		
		Map<Integer, String> map = new HashMap<>();

		map.put(1, "one");
		map.put(2, "two");
		map.put(3, "three");
		
//		replacing all values of map through replaceAll() method
//		It takes BiFunction as an argument and returns new value
		
		map.replaceAll( (key, value) -> value.toUpperCase()  );
		map.forEach((key, value) -> System.out.println(key + " :: " + value));
	}
}
