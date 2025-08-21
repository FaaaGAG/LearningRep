package shitposting.ever.annotationandlambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NewLambdaExample {
    public static void main(String[] args) {
        int [] arr = new int[10];
        List<Integer> list = new ArrayList<>();

        fillArray(arr);
        fillList(list);
        System.out.println(list);
        System.out.println(Arrays.toString(arr));

        arr = Arrays.stream(arr).map(a->a*2).toArray();  //lambda не может оперировать с массивами, только со специальными потоками
        list = list.stream().map(b->b*2).toList();
        System.out.println(list);
        System.out.println(Arrays.toString(arr));
    }
    private static void fillList(List<Integer> list){
        for(int i = 0; i < 10; i++){
            list.add(i + 1);
        }
    }
    private static void fillArray (int[] arr){
        for(int i =0; i<10; i++){
            arr[i] = i+1;
        }
    }
}
