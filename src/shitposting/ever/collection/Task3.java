package shitposting.ever.collection;

import java.util.*;

public class Task3 {
    public static void main(String[] args) {
        List<String> animal = new ArrayList<>();
        animal.add("DOG");
        animal.add("CAT");
        animal.add("PARROT");
        Collections.sort(animal, new CompareString());
        System.out.println(animal);
    }
}
class CompareString implements Comparator<String>{
    @Override
    public int compare(String o1, String o2) {
        if (o1.length() > o2.length()) {
            return 1;
        } else if (o1.length()<o2.length()) {
            return -1;
        } else return 0;
    }
}