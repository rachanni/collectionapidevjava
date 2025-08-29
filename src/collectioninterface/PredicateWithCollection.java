package collectioninterface;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Predicate;

//Suppose you have a List<String> and you need to remove all the null strings, 
//the empty strings and the strings longer than 5 characters.


public class PredicateWithCollection {

	
	public static void main(String[] args) {
		
			
		
		Predicate<String> isNull= s -> s==null;
		Predicate<String> isEmpty= s -> s.isEmpty();
		
		Collection<String> strings = new ArrayList<>();
		strings.add(null);
		strings.add("");
		strings.add("one");
		strings.add("two");
		strings.add("");
		strings.add("three");
		strings.add(null);
		
		System.out.println("strings= "+ strings);
		strings.removeIf(isNull.or(isEmpty));
		System.out.println("filtered strings= "+strings);

		
	}
}
