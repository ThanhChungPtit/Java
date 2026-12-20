import java.util.*;

public class STRING005 {
	
	public static String longestWord(String s) {
		if(s == null || s.trim().isEmpty()) {
			return "";
		}

		String[] words = s.split(" ");
		String result = "";
		int maxLen = 0;
		
		for(String w : words) { 
			if(w.length() >= maxLen) {
				maxLen = w.length();
				result = w;
			}
		}
		return result;
	}
	
	public static void main(String[] arg) {
		Scanner sc = new Scanner(System.in);

		int t = Integer.parseInt(sc.nextLine());

		while(t-- > 0){
			String s = sc.nextLine();
			System.out.printf("%s\n", longestWord(s));
		}
	}
}