import java.util.Scanner ;
import java.util.HashMap;
   
class KeyvsValue {
    private String input ;
    private HashMap<Integer, Integer> List ;

    public KeyvsValue(String input) {
        this.input = input ;
        this.List=new HashMap<>() ;
    }
    public void Split() {
        String[] tokens = input.trim().split("\\s+") ;
        for(int i=1 ; i<tokens.length; i+=2) {
            int value =Integer.parseInt(tokens[i]) ;
            List.put(value,List.getOrDefault(value, 0)+1) ;//ko có key thì trả về giá trị mặc định
        }
    }
    public int getResult() {
        int minFreq = Integer.MAX_VALUE ;
        int result = Integer.MAX_VALUE ;
        for(HashMap.Entry<Integer, Integer> entry: List.entrySet()) {
            int currentValue = entry.getKey() ;
            int currentFreq = entry.getValue() ;
            if(currentFreq<minFreq) {
                minFreq=currentFreq ;
                result = currentValue ;
            }

            else if(currentFreq==minFreq) {
                if(currentValue<result) {
                    result = currentValue ;
                }
            }

        }
        return result ;
        
    }
}
public class COLLECTION006 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int n = sc.nextInt() ;
        sc.nextLine() ;
        for(int i=0 ; i<n ; i++) {
          String input = sc.nextLine() ;
          KeyvsValue kv = new KeyvsValue(input) ;
          kv.Split();
          System.out.println(kv.getResult()) ;

        }

    }
    
}
