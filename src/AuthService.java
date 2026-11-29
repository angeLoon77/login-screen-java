import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class AuthService {
    private final UserRepository repository;

    public AuthService(UserRepository repository) {
        this.repository = repository;
    }

    public void register(String email, String password) {
        if (repository.findByEmail(email) != null) {
            throw new IllegalArgumentException("This email is already being used");
        }
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("Password is less than 6 characters");
        }
        var user = new User(email, hashPassword(password));
        repository.save(user);
    }

    public User login(String email, String password) {
        var hashedPassword = hashPassword(password);
        var user = repository.findByEmail(email);
        if (user == null) {
            throw new IllegalArgumentException("User does not exist");
        }
        if (hashedPassword == null) {
            throw new IllegalArgumentException("Invalid password");
        }
        if (!hashedPassword.equals(user.password())) {
            throw new IllegalArgumentException("Wrong password");
        }
        return user;
    }

    private String hashPassword(String password) {
        try {
            var digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
