public class PersonTest {
    public static void main(String[] args) {
        try {
            Person p = new Person("Test", 20);
            System.out.println("[TEST] OK: Person created");
        } catch (Exception e) {
            System.out.println("[TEST] FAIL");
        }

        try {
            new Person("", 10);
            System.out.println("[TEST] FAIL");
        } catch (InvalidDataException e) {
            System.out.println("[TEST] OK: Invalid name detected");
        }

        try {
            new Person("Bob", -5);
            System.out.println("[TEST] FAIL");
        } catch (InvalidDataException e) {
            System.out.println("[TEST] OK: Invalid age detected");
        }
    }
}
