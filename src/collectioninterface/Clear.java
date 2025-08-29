package collectioninterface;

import java.util.ArrayList;
import java.util.Collection;

public class Clear {

	
	public static void main(String[] args) {
		
		Collection<String> strings= new ArrayList<>();
		strings.add("one");
		strings.add("two");
		
		System.out.println("size of strings: "+strings.size());
		
		strings.clear();
		
		System.out.println("size of strings: "+strings.size());
	}
}
