import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LongestSubstringWithoutRepeatChar {

    static int check(String s){
        Map<Character,Integer> map = new HashMap<>();
        int count=0;
        int start=0;
        for(int end=0;end<s.length();end++){
            char current=s.charAt(end);
            if(map.containsKey(current)){
                start=Math.max(map.get(current)+1, start);
            }
            map.put(current, end);
            count=Math.max(count, end-start+1);
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s=sc.nextLine();
        int ans=check(s);
        System.out.println(ans);
        sc.close();
    }
}
