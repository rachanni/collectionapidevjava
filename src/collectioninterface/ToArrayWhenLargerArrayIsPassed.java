package collectioninterface;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class ToArrayWhenLargerArrayIsPassed {

	
	public static void main(String[] args) {
		
//		size -> 2
		Collection<String> strings= List.of("one", "two");
		
//		size -> 6
		String[] largeArray= {"three", "three", "three", "I", "was", "there"};
		
//		printing largeArray
		System.out.println("largeArray= "+Arrays.toString(largeArray));
		
		String[] result= strings.toArray(largeArray);
		
		System.out.println("result= "+Arrays.toString(result));
		
		System.out.println("Same array?"+ (largeArray==result));
	}
}
