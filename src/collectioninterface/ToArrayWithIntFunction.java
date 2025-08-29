package collectioninterface;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class ToArrayWithIntFunction {

	
	public static void main(String[] args) {
		
		Collection<String> strings= List.of("one", "two");
		
//		IntFunction is passed as argument
//		i.e. input type is int
		String[] result= strings.toArray(size -> new String[size] );
		System.out.println("result= "+Arrays.toString(result));
		
	}
}
