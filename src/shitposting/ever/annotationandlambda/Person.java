package shitposting.ever.annotationandlambda;
@Author(name = "sdfjf", dateOfCreation = 2025)
public class Person {
    private int id;
    private String name;

    public Person() {
        this.id = -1;
        this.name = "no name";
    }

    public void sayHello(){
        System.out.println("id: "+id+" name: "+ name);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
