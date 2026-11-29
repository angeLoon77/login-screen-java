import javax.swing.*;
import java.awt.*;

public class LoginScreen {
    private final AuthService authService;
    public LoginScreen(AuthService authService){
        this.authService = authService;
        initUI();
    }
private void initUI(){
    var frame = new JFrame("Login");
    var panel = new JPanel(new GridLayout(0, 1, 5, 5));
    panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    var emailField = new JTextField();
    var passField = new JPasswordField();
    var loginButton = new JButton("Sign-in");
    var statusLabel = new JLabel("");
    panel.add(new JLabel("Email: "));
    panel.add(emailField);
    panel.add(new JLabel("Password: "));
    panel.add(passField);
    panel.add(loginButton);
    panel.add(statusLabel);
    frame.add(panel);
    frame.setSize(350, 300);
    frame.setLocationRelativeTo(null);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);
}

}
