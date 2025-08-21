package shitposting.ever.algorithm;

import java.util.ArrayList;
import java.util.List;

public class Sum {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        DoSum s = new DoSum();
        System.out.println(s.sum(list));
    }
}
class DoSum{
    public int sum(List<Integer> list){
        if(list.size()<=0) return 0;
        return list.remove(0) + sum(list);
    }
}