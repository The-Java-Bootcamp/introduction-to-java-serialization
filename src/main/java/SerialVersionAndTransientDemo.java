import java.io.*;

class UserAccount implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final String username;
    private final String email;
    private final transient String password;   // excluded from serialization
    private final transient String sessionToken; // excluded from serialization

    UserAccount(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.sessionToken = "tok-" + System.currentTimeMillis();
    }

    @Override
    public String toString() {
        return "UserAccount{username='" + username + "', email='" + email +
                "', password='" + password + "', sessionToken='" + sessionToken + "'}";
    }
}

public class SerialVersionAndTransientDemo {
    public static void main(String[] args) throws Exception {
        UserAccount original = new UserAccount("alice", "alice@example.com", "secret");
        System.out.println("Before: " + original);

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(buffer)) {
            oos.writeObject(original);
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new ByteArrayInputStream(buffer.toByteArray()))) {
            UserAccount restored = (UserAccount) ois.readObject();
            System.out.println("After: " + restored);
            // password and sessionToken will be null after deserialization
        }
    }
}