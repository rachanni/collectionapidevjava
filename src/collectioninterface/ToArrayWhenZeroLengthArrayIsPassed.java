package collectioninterface;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class ToArrayWhenZeroLengthArrayIsPassed {

	
	public static void main(String[] args) {
		
//		size -> 2
		Collection<String> strings= List.of("one", "two");
		
//		size -> 0
		String[] emptyArray= {};
		
		
		String[] result= strings.toArray(emptyArray);
		
		System.out.println("emptyArray= "+ Arrays.toString(emptyArray));
		System.out.println("result= "+Arrays.toString(result));
		System.out.println("Same arrays: "+(result==emptyArray));
	}
}
