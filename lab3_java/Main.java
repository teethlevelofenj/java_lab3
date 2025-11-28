import java.util.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("[INFO] Program started");

        List<Person> persons = FileReaderUtil.readPersons("data.txt");

        System.out.println("[INFO] Loaded persons:");
        for (Person p : persons) {
            System.out.println(" - " + p.info());
        }

        System.out.println("[INFO] Program finished successfully");
    }
}
