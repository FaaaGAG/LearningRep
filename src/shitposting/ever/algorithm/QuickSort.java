package shitposting.ever.algorithm;

import java.util.ArrayList;
import java.util.List;

public class QuickSort {
    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        a.add(5);
        a.add(2);
        a.add(3);
        a.add(1);
        a.add(6);
        a.add(-1);
        a = sort(a);
        System.out.println(a);
    }
    private static List<Integer> sort(List<Integer> input){
        if (input.size() < 2){
            return input;
        }
        int dot = input.remove(0);
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();
        for(Integer i : input){
            if(i<=dot) {
                left.add(i);
            } else right.add(i);
        }
        left = sort(left);
        left.add(dot);
        left.addAll(sort(right));
        return left;
    }
}
