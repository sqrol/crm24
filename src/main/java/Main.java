import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ui.CustomersPage;
import ui.Login;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;


public class Main{

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {

        LOGGER.info("Starting app");

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            JFrame loginFrame = new Login();
            loginFrame.setResizable(false);
            new CustomersPage();
        } catch (Exception e) {
            LOGGER.error("----------------Fatal error occurred!----------------");
            LOGGER.info(Arrays.toString(e.getStackTrace()));
        }
    }
}