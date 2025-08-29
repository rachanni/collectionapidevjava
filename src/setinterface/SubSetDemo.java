package setinterface;

import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class SubSetDemo {

	
	public static void main(String[] args) {
		
		
		
//		The method subSet(String, String) is undefined for the type Set<String>
//		Set<String> strings= new TreeSet<>(Set.of("a","b","c","d","e","f"));
		
		
		SortedSet<String> strings= new TreeSet<>(Set.of("a","b","c","d","e","f"));
		
//		fromElement -> not present in strings
//		toElement -> present in strings
		SortedSet<String> subSet1= strings.subSet("aa", "d");
		
//		fromElement -> not present in strings
//		toElement -> also no present in stringa
//		java.lang.IllegalArgumentException: fromKey > toKey
//		SortedSet<String> subSet2=  strings.subSet("z", "1"); //IllegalArgumentException
		
		SortedSet<String> subSet2=  strings.subSet("1", "z");
		
//		fromElement -> present in strings
//		toElement -> present in strings
		SortedSet<String> subSet3= strings.subSet("c", "e");
		
		System.out.println("strings= "+strings);
		System.out.println("sunSet1= "+subSet1);
		System.out.println("sunSet2= "+subSet2);
		System.out.println("subSet3= "+subSet3);
	}
}
