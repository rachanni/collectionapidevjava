package collectioninterface;

import java.util.ArrayList;
import java.util.Collection;

public class CheckingPresenceOfElement {

	
	public static void main(String[] args) {
		
		Collection<String> strings= new ArrayList<>();
		strings.add("one");
		strings.add("two");
		
		
//		checking presence of element 
		if(strings.contains("one")) {
			System.out.println("one is here");
		}
		
		if(!strings.contains("three")) {
			
			System.out.println("three is not here.");
		}
		
		User rebecca = new User("Rebecca");
		if(!strings.contains(rebecca)) {
			System.out.println("Rebecca is not here.");
		}
	}
}
