import java.io.*;
import java.util.*;

public class FileReaderUtil {

    public static List<Person> readPersons(String filename) {
        List<Person> persons = new ArrayList<>();
        System.out.println("[INFO] Reading file: " + filename);

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {

            String line;
            while ((line = br.readLine()) != null) {
                try {
                    String[] parts = line.split(",");
                    String name = parts[0].trim();
                    int age = Integer.parseInt(parts[1].trim());

                    persons.add(new Person(name, age));

                } catch (InvalidDataException | NumberFormatException e) {
                    System.out.println("[ERROR] Invalid data: " + e.getMessage());
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("[CRITICAL] File not found: " + filename);
        } catch (IOException e) {
            System.out.println("[CRITICAL] IO Error: " + e.getMessage());
        } finally {
            System.out.println("[INFO] File read operation completed.");
        }

        return persons;
    }
}
