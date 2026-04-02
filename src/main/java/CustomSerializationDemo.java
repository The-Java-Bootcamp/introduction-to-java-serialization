import java.io.*;

class SensitiveRecord implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final String recordId;
    private transient double sensitiveValue;

    SensitiveRecord(String recordId, double sensitiveValue) {
        this.recordId = recordId;
        this.sensitiveValue = sensitiveValue;
    }

    @Serial
    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        // Store a transformed value instead of the raw one
        out.writeDouble(sensitiveValue + 1000);
    }

    @Serial
    private void readObject(ObjectInputStream in)
            throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        // Reverse the transformation
        sensitiveValue = in.readDouble() - 1000;
    }

    @Override
    public String toString() {
        return "SensitiveRecord{id='" + recordId + "', value=" + sensitiveValue + "}";
    }
}

public class CustomSerializationDemo {
    public static void main(String[] args) throws Exception {
        SensitiveRecord original = new SensitiveRecord("REC-001", 99.5);
        System.out.println("Before: " + original);

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(buffer)) {
            oos.writeObject(original);
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new ByteArrayInputStream(buffer.toByteArray()))) {
            SensitiveRecord restored = (SensitiveRecord) ois.readObject();
            System.out.println("After: " + restored);
        }
    }
}