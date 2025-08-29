package collectioninterface;

import java.util.ArrayList;
import java.util.Collection;

public class ContainsAll {

	
	public static void main(String[] args) {
		
		Collection<String> strings= new ArrayList<>();
		strings.add("one");
		strings.add("two");
		strings.add("three");
		
		
		Collection<String> first= new ArrayList<>();
		first.add("one");
		first.add("two");
		
		Collection<String> second= new ArrayList<>();
		second.add("one");
		second.add("four");
		
//		first passed as argument
		System.out.println("Is first collection contains all the elements of strings collection? "+strings.containsAll(first));
		
//		second pass as argument
		System.out.println("Is second collection contains all the elements of strings collection? "+strings.containsAll(second));
	}
}
