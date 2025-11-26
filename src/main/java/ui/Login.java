package ui;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame {

    private static final Logger LOGGER = LoggerFactory.getLogger(Login.class);

    private JPanel loginPanel;
    private JTextField loginTextField;
    private JButton loginButton;
    private JButton registerButton;
    private JPasswordField passwordField;

    public Login() {

        setContentPane(loginPanel);
        setTitle("Вход в CRM24");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(350, 482);
        setLocationRelativeTo(null);
        setVisible(true);
        LOGGER.info("Login window created");

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LOGGER.info("Login button pressed");
                new CustomersPage();
            }
        });
    }


}
