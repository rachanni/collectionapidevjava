package collectioninterface.iteratingovercollection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class ConcurrentModificationException {

	public static void main(String[] args) {
		
		Collection<String> strings= new ArrayList<>();
		strings.add("one");
		strings.add("two");
		strings.add("three");
		
		Iterator<String> iterator= strings.iterator();
		
		while(iterator.hasNext()) {
			String element= iterator.next();
			
			iterator.remove(); // safe
			
			
			strings.remove(element); // Not safe 
			
			
		}
	}
}
