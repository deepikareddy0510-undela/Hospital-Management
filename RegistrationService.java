
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.SecureRandom;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;
import java.util.List;
import javax.crypto.SecretKeyFactory;

public class RegistrationService {

    private static final Path USERS_FILE = Path.of("users.txt");

    public static synchronized String register(
            String name, String email, String phone, String password)
            throws Exception {

        name = clean(name);
        email = clean(email).toLowerCase(java.util.Locale.ROOT);
        phone = clean(phone);

        if (name.isBlank() || email.isBlank() || password == null
                || password.isBlank()) {
            throw new IllegalArgumentException(
                "Name, email and password are required.");
        }

        if (Files.exists(USERS_FILE)) {
            List<String> lines = Files.readAllLines(
                USERS_FILE, StandardCharsets.UTF_8);

            for (String line : lines) {
                String[] parts = line.split("\\|", -1);

                if (parts.length >= 2 && parts[1].equalsIgnoreCase(email)) {
                    throw new IllegalArgumentException(
                        "An account with this email already exists.");
                }
            }
        }

        String passwordHash = hashPassword(password);
        String record = name + "|" + email + "|" + phone + "|"
                + passwordHash + System.lineSeparator();

        Files.writeString(
            USERS_FILE,
            record,
            StandardCharsets.UTF_8,
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
        );

        return "Registration successful! You can now sign in.";
    }

    private static String clean(String value) {
        if (value == null) return "";
        return value.replace("|", "/")
                    .replace("\r", " ")
                    .replace("\n", " ").trim();
    }

    private static String hashPassword(String password) throws Exception {
        int iterations = 210000;
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        PBEKeySpec spec = new PBEKeySpec(
            password.toCharArray(), salt, iterations, 256);

        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance(
                "PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return "PBKDF2$" + iterations + "$"
                + Base64.getEncoder().encodeToString(salt) + "$"
                + Base64.getEncoder().encodeToString(hash);
        } finally {
            spec.clearPassword();
        }
    }
}
