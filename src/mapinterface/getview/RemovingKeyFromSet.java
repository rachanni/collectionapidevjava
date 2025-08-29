	package mapinterface.getview;
	
	import java.util.Collection;
	import java.util.HashMap;
	import java.util.Map;
	import java.util.Set;
	
	public class RemovingKeyFromSet {
	
	public static void main(String[] args) {
			
			Map<Integer, String> map= new HashMap<>();
			map.put(1, "one");
			map.put(2, "two");
			map.put(3, "thrre");
			map.put(4, "four");
			map.put(5, "five");
			map.put(6, "six");
			
	//		set of keys
			Set<Integer> keys= map.keySet();
			System.out.println("keys= "+keys);
			
			Set<Map.Entry<Integer, String>> entries= map.entrySet();
			
//			entry corresponding to 3 will be removed from entries
			keys.remove(3);
			
			entries.forEach(entry -> System.out.println(entry));
			
		}
	}
