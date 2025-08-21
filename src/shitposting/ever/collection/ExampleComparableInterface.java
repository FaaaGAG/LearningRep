package shitposting.ever.collection;

import java.util.Objects;

public class ExampleComparableInterface {
    public static void main(String[] args) {

    }
}
class Person implements Comparable<Person>{
    int id;
    String name;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return id == person.id && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public int compareTo(Person o) {
        if (this.id > o.id) {return 1;
        } else if (this.id < o.id) {
            return -1;
        } else return 0;
    }
}