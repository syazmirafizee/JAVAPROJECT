// Creator: Muhammad Shamsul Arif bin Arman (99980), Muhamad Syazmi Rafizee bin Rasid (84630), Evan Arnold Juinis (97397) | Tester: All Members
import java.awt.*;
import javax.swing.*;

/** Abstract parent of every screen: shared header, body and buttons. */
public abstract class ScreenPanel extends JPanel {
    protected final App app;
    protected final JPanel body = new JPanel(new BorderLayout(0, 10));

    protected ScreenPanel(App app) {
        super(new BorderLayout());
        this.app = app;
        JLabel head = new JLabel(title(), SwingConstants.CENTER);
        head.setFont(new Font("SansSerif", Font.BOLD, 22));
        head.setBorder(BorderFactory.createEmptyBorder(16, 0, 8, 0));
        add(head, BorderLayout.NORTH);
        body.setBorder(BorderFactory.createEmptyBorder(8, 16, 16, 16));
        add(body);
    }

    public abstract String title();
    public void onShow() { }

    protected JButton button(String text, Runnable action) {          // overloaded
        return button(text, new Color(40, 90, 200), action);
    }

    protected JButton button(String text, Color colour, Runnable action) {
        JButton b = new JButton(text);
        b.setBackground(colour);
        b.setForeground(Color.WHITE);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.addActionListener(e -> action.run());
        return b;
    }

    protected static JPanel column(JComponent... items) {
        JPanel p = new JPanel(new GridLayout(0, 1, 0, 8));
        for (JComponent c : items) p.add(c);
        return p;
    }
}
