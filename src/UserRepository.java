import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class UserRepository {
    private final Map<String, User> users = new HashMap<>();
    private final Path filePath = Path.of("users.csv");

    public UserRepository() {
        loadFromFile();
    }

    private void loadFromFile() {
        if (Files.notExists(filePath)) return;
        try {
            var lines = Files.readAllLines(filePath);
            for (var line : lines) {
                var parts = line.split(",");
                users.put(parts[0], new User(parts[0], parts[1]));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void save(User user) {
        users.put(user.email(), user);
        saveToFile();
    }

    public User findByEmail(String email) {
        return users.get(email);

    }

    private void saveToFile() {
        var lines = new ArrayList<String>();
        for (var user : users.values()) {
            lines.add(user.email() + "," + user.password());
        }
        try {
            Files.write(filePath, lines);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

