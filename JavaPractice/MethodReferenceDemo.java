
class Person {
    private String name;
    private int age;

    public Person() {
        this.name = "Default";
        this.age = 0;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
}

interface PersonFactory {
    Person create();
}

public class MethodReferenceDemo {
    public static void main(String[] args) {
        PersonFactory factory = Person::new;
        Person person = factory.create();
        System.out.println("Name: " + person.getName() + ", Age: " + person.getAge());
    }
}
