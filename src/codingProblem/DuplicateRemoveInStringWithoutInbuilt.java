package codingProblem;

public class DuplicateRemoveInStringWithoutInbuilt {
	public static void main(String[] args) {
		
		String name = "guruprasad";
		String result = "";
		
		for(int i = 0; i < name.length(); i++) {
			char c = name.charAt(i);
			
			boolean found = false;
			
			for(int j=0; j<result.length(); j++) {
				if(result.charAt(j) == c ) {
					found = true;
					break;
				}	
			}
			if(!found) {
				result += c;	
			}
		}
		System.out.println(result);
		
	}
}
