package listinterface;

import java.util.ArrayList;
import java.util.List;

public class SubListView {

	
	public static void main(String[] args) {
		
		List<String> strings= new ArrayList<>(List.of("0", "1", "2", "3", "4", "5"));
		System.out.println("strings= "+strings);
		
		List<String> subStrings= strings.subList(2, 5);
		System.out.println("subStrings= "+subStrings);
		
//		if we clear the subStrings then it will be reflected in strings
		subStrings.clear();
		
		System.out.println("After clear operation, strings= "+strings);
		System.out.println("After clear opeartion, subStrings= "+subStrings);
	}
}
