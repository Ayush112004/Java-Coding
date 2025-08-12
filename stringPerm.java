import java.util.*;
public class stringPerm{

    static void permute(String str,String result){
        if(str.length()==0){
            System.out.println(result);
            return;
        }
        for(int i=0;i<str.length();i++){
            char curr=str.charAt(i);
            String remaining = str.substring(0,i)+str.substring(i+1);
            permute(remaining,result+curr);
        }
    }
    public static void main(String[]args){
        String input="abc";
        permute(input,"");
    }
}