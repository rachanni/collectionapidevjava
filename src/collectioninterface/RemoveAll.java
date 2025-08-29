package collectioninterface;

import java.util.ArrayList;
import java.util.Collection;

public class RemoveAll {

	
	public static void main(String[] args) {
		
		Collection<String> strings= new ArrayList<>();
		strings.add("one");
		strings.add("two");
		strings.add("three");
		
		Collection<String> toBeRemoved= new ArrayList<>();
		toBeRemoved.add("one");
		toBeRemoved.add("four");
		
//		all elements present in toBeRemoved will be removed from strings
		boolean hasChanged= strings.removeAll(toBeRemoved);
		System.out.println("Has strings changed? "+hasChanged);
		System.out.println("strings= "+strings);
		
	}
}
