package collectioninterface;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class ToArrayWithCtorMethReference {

	
	public static void main(String[] args) {
		
		Collection<String> strings= List.of("one","two");
		
//		best way 
//		no need to create larger or shorter array
		String[] result= strings.toArray(String[] :: new);
		
		System.out.println("result="+Arrays.toString(result));
	}
}
