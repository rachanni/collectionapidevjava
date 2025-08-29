package setinterface.navigablesetinterface;

import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

public class ReversingASet {

	
	public static void main(String[] args) {
		
		NavigableSet<String> strings= new TreeSet<>(Set.of("a", "b", "c", "d", "e", "f"));
		System.out.println("strings= "+strings);
		
//		reverse the given set
		NavigableSet<String> reversedStrings= strings.descendingSet();
		System.out.println("reversed strings= "+reversedStrings);
	}
}
