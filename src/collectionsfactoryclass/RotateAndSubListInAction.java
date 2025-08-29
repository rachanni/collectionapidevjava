package collectionsfactoryclass;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class RotateAndSubListInAction {

	public static void main(String[] args) {
		
		List<String> strings= Arrays.asList("0", "1", "2", "3", "4");
		System.out.println("strings before rotation= "+strings);
		int fromIndex=1, toIndex=4;
		
//		subStrings is view of strings -> 
		List<String> subStrings= strings.subList(fromIndex, toIndex);
		System.out.println("subStrings= "+subStrings);
		
//		k = -1 -> left shift by 1
//		k = +1 -> right shift by 1
		Collections.rotate(subStrings, -1);
		
		System.out.println("strings after rotation= "+strings);
	}
}
