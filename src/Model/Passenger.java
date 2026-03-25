package Model;

public class Passenger {
    private int age;
    private String name;

    public Passenger(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() { return age; }
    public String getName() { return name; }
}