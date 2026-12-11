
package Banking.utils;

import java.util.UUID;

public class TestDataGenerator {

    public static String generateUsername() {

        return "qauser_" +
                UUID.randomUUID().toString().substring(0, 8);
    }

    public static String generateSsn() {

        return String.valueOf(
                System.currentTimeMillis()).substring(3);
    }
}
