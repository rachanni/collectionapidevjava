package mapinterface.immutablekey;

import java.util.HashMap;
import java.util.Map;

public class TestMutableKey {

	
	public static void main(String[] args) {
		
		Key one= new Key("1");
		
		Key two = new Key("2");
		
		Map<Key, String> map= new HashMap<>();
		
		map.put(one, "one");
		map.put(two, "two");
		
		/*
		 * System.out.println("map.get(one) = " + map.get(one));
		 * System.out.println("map.get(two) = " + map.get(two));
		 */
		
//		System.out.println("mutation start");
//		now mutate your key intentionally
//		one is the key bound to value "one" -> map.put(one, "one") -> (1,one)
//		now value of one change to "5" and it bounds to null 
		
		one.setKey("5"); // (5,null)
		
		/*
		 * System.out.println("map.get(one) = " + map.get(one));
		 * System.out.println("map.get(two) = " + map.get(two));
		 * System.out.println("map.get( new Key(1)) = " + map.get(new Key("1"))); // new
		 * keyword create new object System.out.println("map.get(new Key(2)) = " +
		 * map.get(new Key("2"))); System.out.println("map.get(new Key(5)) = " +
		 * map.get(new Key("5")));
		 */
		
		
//		If you mutate your key with a value that is used for another, existing key, the result is different.
		
		
		one.setKey("2");
		
		System.out.println("map.get(one) = " + map.get(one));
		System.out.println("map.get(two) = " + map.get(two));
		System.out.println("map.get(new Key(1)) = " + map.get(new Key("1")));
		System.out.println("map.get(new Key(2)) = " + map.get(new Key("2")));
			
		
	}
}
