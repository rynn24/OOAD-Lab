package boundary;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class UIStyle {
    public static final Font TITLE_FONT = new Font("SansSerif", Font.BOLD, 16);
    public static final Font SUBTITLE_FONT = new Font("SansSerif", Font.BOLD, 14);
    public static final Border TITLE_BORDER = BorderFactory.createEmptyBorder(15, 10, 5, 10);
    public static final Border PANEL_BORDER = BorderFactory.createEmptyBorder(15, 40, 20, 40);
    public static final Border FORM_BORDER = BorderFactory.createEmptyBorder(15, 20, 10, 20);

    public static void setupDashboard(JFrame frame, String title) {
        frame.setTitle(title);
        frame.setSize(450, 280);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));
    }

    public static void setupForm(JFrame frame, String title) {
        frame.setTitle(title);
        frame.setSize(420, 340);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));
    }
}
