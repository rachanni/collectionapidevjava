package collectioninterface;

import java.util.ArrayList;
import java.util.Collection;

public class IsEmpty {

	
	public static void main(String[] args) {
		
		Collection<String> strings= new ArrayList<>();
		strings.add("one");
		strings.add("two");
		
//		isEmpty() -> return true if Collection is empty.
		if(!strings.isEmpty()) {
			System.out.println("Indeed strings is not empty");
		}
		
		System.out.println("The numbers of element in strings is: "+strings.size());
	}
}
