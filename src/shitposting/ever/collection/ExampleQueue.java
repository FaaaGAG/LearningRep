package shitposting.ever.collection;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class ExampleQueue {
    public static void main(String[] args) {
        Queue<Persons> people = new ArrayBlockingQueue<>(10);
        Persons persons1 = new Persons(1);
        Persons persons2 = new Persons(2);
        Persons persons3 = new Persons(3);
        Persons persons4 = new Persons(4);

        people.add(persons3);
        people.add(persons2);
        people.add(persons4);
        people.add(persons1);
        for(Persons p : people){
            System.out.print(p.toString() + ", ");
        } //вывод Person{id=3}, Person{id=2}, Person{id=4}, Person{id=1}
    }
}
class Persons{
    private int id;

    public Persons(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Person{" + "id=" + id + '}';
    }
}