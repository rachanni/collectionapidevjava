package collectioninterface;

import java.util.ArrayList;
import java.util.Collection;

public class AddRemoveOperation {

	public static void main(String[] args) {
		
		Collection<String> strings= new ArrayList<>();
		
//		add element to Collection
		strings.add("one");
		strings.add("two");
		System.out.println(strings);
		
//		removing element from Collection
		strings.remove("one");
		System.out.println(strings);
		
		
//		try to remove which is not present in Collection
//		It will fail at runtime.
//		It will not fail but it will return false.
		
		strings.remove("three");
		
	}
}
