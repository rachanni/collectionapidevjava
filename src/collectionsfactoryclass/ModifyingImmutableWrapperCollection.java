package collectionsfactoryclass;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ModifyingImmutableWrapperCollection {

	public static void main(String[] args) {
		
		List<String> strings= new ArrayList<>(Arrays.asList("0", "1", "2", "3", "4"));
		
//		getting immutable wrapper for strings
		List<String> immutableStrings= Collections.unmodifiableList(strings);
		System.out.println(immutableStrings);
		
//		modifying strings directly
//		changes will be reflected in immutableStrings
		strings.add("5");
		System.out.println(immutableStrings);
		
//		modifying immutableStrings directly
//		java.lang.UnsupportedOperationException
//		immutableStrings.add("6");
	}
}
