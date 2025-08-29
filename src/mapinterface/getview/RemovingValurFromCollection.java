package mapinterface.getview;

import java.util.HashMap;
import java.util.Map;

public class RemovingValurFromCollection {

	
	public static void main(String[] args) {
		
		Map<Integer, String> map= Map.ofEntries(
				
				
					Map.entry(1, "one"),
					Map.entry(2, "two"),
					Map.entry(3, "three"),
					Map.entry(4, "three")
				
				);
		
		System.out.println("map before= " +map );
		
		map= new HashMap<>(map);
		
//		removing value through collection
		map.values().remove("three");
		System.out.println("map after= " +map);
		
	}
}
