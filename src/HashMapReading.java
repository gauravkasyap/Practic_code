import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;
import java.util.Set;

public class HashMapReading {
    public void displaycount(){
        int[] nums = {1, 2, 2, 3, 3, 3};

        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int num : nums) {
            // If key already exists, increment value
            if (freq.containsKey(num)) {
                freq.put(num, freq.get(num) + 1);
            } else {
                // Else, start count at 1
                freq.put(num, 1);
            }
        }

        for (int key : freq.keySet()) {
            System.out.println(key + " appears " + freq.get(key) + " times");
        }
    }
    public void displayCountWord(){
        Scanner cs = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String hii = cs.nextLine();

        String[] words = hii.split(" ");

        HashMap<String,Integer> wordCount = new HashMap<>();
        for (String word : words){
            if (wordCount.containsKey(word)) {
                wordCount.put(word,wordCount.get(word)+1);
            }else {
                wordCount.put(word,1);
            }
        }
        System.out.println("\nWord Frequency:");
        for (String key : wordCount.keySet()){
            System.out.println(key+"->"+wordCount.get(key));
        }
    }
    public void displayCountyPop(){
        HashMap<String,Integer> map = new HashMap<>();
        map.put("IND",120);
        map.put("US",100);
        map.put("China",500);
        System.out.println(map);
        map.put("China",120);
        System.out.println(map);
        if (map.containsKey("holi")){
            System.out.println("this key is present in map");
        }else {
            System.out.println("this key is not present in map");
        }
        System.out.println(map.get("China"));
        System.out.println(map.get("holi"));

        for (Map.Entry<String,Integer> e :map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }
        Set<String> keys = map.keySet();
        for (String key : keys){
            System.out.println(key+" "+map.get(key));
        }
        map.remove("China");
        System.out.println(map);
    }
    public static void main(String[] args) {
        HashMapReading hashMapReading = new HashMapReading();

       // hashMapReading.displaycount();
        hashMapReading.displayCountyPop();
        //hashMapReading.displayCountWord();
    }
}
