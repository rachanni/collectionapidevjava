package mapinterface.factorymethodformap;

import java.util.Map;

public class FactoryMethodDemo {

	
	public static void main(String[] args) {
		
//		You can't create more than 10 key-value pairs with this approach.
//		You will get complile time error.
		Map<Integer, String> map= Map.of(
				
				1, "one",
				2, "two",
				3, "three",
				4, "four",
				5, "five",
				6, "six",
				7, "seven",
				8, "eight",
				9, "nine",
				10, "ten"
//				11, "eleven"
				
				);
		
		System.out.println(map);
	}
}
