package collectioninterface;

import java.util.ArrayList;
import java.util.Collection;

public class RetainAll {

	
	public static void main(String[] args) {
		
		Collection<String> strings= new ArrayList<>();
		strings.add("one");
		strings.add("two");
		strings.add("three");
		
		Collection<String> toBeRetained= new ArrayList<>();
		toBeRetained.add("one");
		toBeRetained.add("four");
		
//		only common elements b/w strings and toBeRetained will be retained
		boolean hasChanged= strings.retainAll(toBeRetained);
		System.out.println("Has strings changed? "+hasChanged);
		System.out.println("strings= "+strings);
		
	}
}
