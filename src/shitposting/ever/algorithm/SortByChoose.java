package shitposting.ever.algorithm;

import java.util.ArrayList;
import java.util.List;

public class SortByChoose {
    public static void main(String[] args) {
        List<Integer> data = new ArrayList<>();
        data.add(8);
        data.add(9);
        data.add(7);
        data.add(4);
        System.out.println(findSmallest(data));
        System.out.println(sort(data));
    }

    private static int findSmallest(List<Integer> input){
        int smallest = input.get(0);
        int index_of_smallest = 0;
        for (int i = 0; i < input.size(); i++){
            if(input.get(i) < smallest){
                smallest = input.get(i);
                index_of_smallest = i;
            }
        }
        return index_of_smallest;
    }
    private static ArrayList<Integer> sort (List<Integer> input){
        int smallest;
        ArrayList<Integer> answer = new ArrayList<>();
        int iterations = input.size();
        for (int i = 0; i < iterations; i++){
            smallest = findSmallest(input);
            answer.add(input.get(smallest));
            input.remove(findSmallest(input));
        }
        return answer;
    }
}
