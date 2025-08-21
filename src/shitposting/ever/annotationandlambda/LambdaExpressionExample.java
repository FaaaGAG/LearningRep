package shitposting.ever.annotationandlambda;

public class LambdaExpressionExample {
    public static void main(String[] args) {
        Runner runner = new Runner();
        runner.run((int x)-> {
            System.out.println("sdjsdf");
            return x+5;
        });
    }
}
interface  Executable{
    int execute(int x);
}
class Runner {
    public void run(Executable e){
        int a = e.execute(10);
        System.out.println(a);
    }
}