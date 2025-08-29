package listinterface.listiterator;

import java.util.Arrays;
import java.util.List;
import java.util.*;

//if you name your class ListIterator only then you will run into problem
//please check this.
//shadow effect -> It will search for listIterator() defined in your ListIterator class.
public class ListIteratorDemo {

	
	public static void main(String[] args) {
		
		List<String> numbers= Arrays.asList("one", "two", "three");
		
		ListIterator<String> listIterator= numbers.listIterator();
		
		for(;listIterator.hasNext();) {
			String nextElement= listIterator.next();
			if(Objects.equals(nextElement, "two")) {
				listIterator.set("2");
			}
		}
		System.out.println("numbers= "+numbers);
		
	}
}
