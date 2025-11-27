package codingProblem;

import java.util.LinkedHashSet;

public class DuplicateRemoveInStringInbuilt {

	public static void main(String[] args) {

		String name = "guruprasad";
		
		StringBuffer result = new StringBuffer();
		LinkedHashSet<Character> set = new LinkedHashSet<>();
		
		for(char c : name.toCharArray()) {
			set.add(c); 
		} 
		
		System.out.println(set);  
		
		for(char c : set) {
			result.append(c);
		}
		
		System.out.println(result);
	}

}
