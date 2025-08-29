package collectioninterface.iteratingovercollection;

import java.util.Collection;
import java.util.List;

public class UsingForEach {

	
	public static void main(String[] args) {
		
		Collection<String> strings= List.of("one", "two", "three");
		
		for(String element: strings) {
			System.out.println(element);
		}
	}
}
