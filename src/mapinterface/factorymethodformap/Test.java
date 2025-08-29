package mapinterface.factorymethodformap;

import java.util.Map;

public class Test {

	public static void main(String[] args) {
		
		Map<Integer, String> map= Map.ofEntries(
				
				Map.entry(1, "one"),
				Map.entry(2, "two"),
				Map.entry(3, "three")
				
//				java.lang.IllegalArgumentException: duplicate key: 3
//				Map.entry(3, "four")
				
				);
		
		System.out.println(map);
				
	}
}
