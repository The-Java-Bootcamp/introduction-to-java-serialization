import java.io.*;

class Person implements Serializable {
    private final String name;
    private final int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

public class SerializationBasicsDemo {
    public static void main(String[] args) throws Exception {
        Person original = new Person("Alice", 25);
        System.out.println("Before: " + original);

        // Serialize to a byte array (simulates writing to disk or network)
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(buffer)) {
            oos.writeObject(original);
        }

        // Deserialize from the same byte array
        try (ObjectInputStream ois = new ObjectInputStream(
                new ByteArrayInputStream(buffer.toByteArray()))) {
            Person deserialized = (Person) ois.readObject();
            System.out.println("After: " + deserialized);
            System.out.println("Same object? " + (original == deserialized));
        }
    }
}