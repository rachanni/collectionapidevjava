package mapinterface.factorymethodformap;

import java.util.Map;

public class MapEntryDemo {

	public static void main(String[] args) {
		
		Map.Entry<Integer, String> e1= Map.entry(1, "one");
		Map.Entry<Integer, String> e2= Map.entry(2, "two");
		Map.Entry<Integer, String> e3= Map.entry(3, "three");
		Map.Entry<Integer, String> e4= Map.entry(4, "four");
		Map.Entry<Integer, String> e5= Map.entry(5, "five");
		
		Map<Integer, String> map= Map.ofEntries(e1, e2, e3, e4, e5);
		
		System.out.println(map);
	}
}
