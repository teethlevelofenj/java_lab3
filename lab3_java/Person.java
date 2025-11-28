public class Person {
    private String name;
    private int age;

    public Person(String name, int age) throws InvalidDataException {
        if (name == null || name.isBlank()) {
            throw new InvalidDataException("Name cannot be empty");
        }
        if (age < 0 || age > 120) {
            throw new InvalidDataException("Invalid age: " + age);
        }
        this.name = name;
        this.age = age;
        System.out.println("[INFO] Person created: " + name + ", age " + age);
    }

    public String info() {
        return name + " (" + age + ")";
    }
}
