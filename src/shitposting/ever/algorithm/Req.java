package shitposting.ever.algorithm;

import java.util.Random;

public class Req {
    public static void main(String[] args) {
        DoFactorial doFactorial = new DoFactorial();
        Random random = new Random();
        long start1 = System.currentTimeMillis();
        for (int i = 0; i<3; i++){
            doFactorial.factorial(random.nextInt(10));
        }
        long end1 = System.currentTimeMillis();
        System.out.println((end1-start1));

        long start2 = System.currentTimeMillis();
        for (int i = 0; i<1; i++){
            doFactorial.factorial2(random.nextInt(10));
        }
        long end2 = System.currentTimeMillis();
        System.out.println((end2-start2));
    }

}
class DoFactorial {
    public int factorial(int x){
        if(x==1) return 1;
        return x*(factorial(x-1));
    }
    public int factorial2(int x){
        int answer = 1;
        while (x>0){
            answer = answer * x;
            x = x-1;
        }
        return answer;
    }
}
