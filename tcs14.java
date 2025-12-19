import java.util.*;
class tcs14{
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    //String str = new String;
    //for(int i =0 ; i < str.length() ;i++){
        String str = sc.nextLine();
        str = str.toLowerCase();
    HashMap<Character,Integer> map = new HashMap<>();

    for(char c :str.toCharArray()){
        if(c == ' ' ) continue;
            map.put(c , map.getOrDefault(c,0)+1);
        
    }
    System.out.println(map);
}
}