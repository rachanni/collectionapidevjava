package collectionsfactoryclass;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class WrappingACollection {


	public static void main(String[] args) {
		
//		This is not truly immutable b/c we are allowed to perform replace operation
//		why?
//		b/c this list is backed by array and in array we can perform replace operation.
		List<String> strings= Arrays.asList("a", "b", "c", "d");
		
//		We want immutable wrapper of strings.
//		When we have List.of() to create immutable list then why one more method?
//		b/c List.of() is used to create new immutable list while
//		Collections.unmodifiableList(existing list)
//		is used to create immutable wrapper of existing list
//		existing list passed as an argument.
		
//		You can modify immutableStrings through strings b/c it is backed by strings
//		but if you try to modify immutableStrings directly then you will get
//		exception.
		List<String> immutableStrings= Collections.unmodifiableList(strings);
	}
}
