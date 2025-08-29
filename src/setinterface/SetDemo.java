package setinterface;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetDemo {

	
	public static void main(String[] args) {
		
		List<String> strings= List.of("one", "two", "three", "four", "five", "six");
		
		Set<String> set= new HashSet<>();
		
//		adding all element of strings to set
		set.addAll(strings);
		
//		printing each element of set
//		using forEach() method
		set.forEach(s -> System.out.println(s));
	}
}
