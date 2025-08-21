package shitposting.ever.algorithm;

import java.util.*;

public class HashMapEx {
    public static Map<String, Boolean> isVote;
    public static void main(String[] args) {
        Map<String, ArrayList<String>> hashMap = new HashMap<>();
        hashMap.put("Alice", new ArrayList<>(List.of(new String[]{"Mike", "Oleg"})));
        hashMap.put("Oleg", new ArrayList<>(List.of(new String[]{"Alice", "Jhon"})));
        System.out.println(hashMap.get("Alice"));
        System.out.println(hashMap.get("Oleg"));
    }

    public static void isThisPersonVote(String name){

    }
}
