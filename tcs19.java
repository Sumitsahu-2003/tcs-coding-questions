import java.util.*;
class tcs19{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        String input = sc.nextLine();
        String[] parts = input.split("");

        HashMap<String , Integer> map = new HashMap<>();
        for(int i =2;i<parts.length;i++){
            String name = parts[i];
            int score = Integer.parseInt(parts[i+1]);
            map.put(name,score);
        }
        List<Map.Entry<String,Integer>> list = new ArrayList<>(map.entrySet());
        list.sort((a,b) -> b.getValue()-a.getValue());
         for (Map.Entry<String, Integer> entry : list) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}