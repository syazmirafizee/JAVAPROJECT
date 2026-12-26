// Creator: Muhammad Shamsul Arif bin Arman (99980), Muhamad Syazmi Rafizee bin Rasid (84630), Evan Arnold Juinis (97397) | Tester: All Members
import java.awt.*;
import javax.swing.*;

/** Main window, phone sized (360 x 640). */
public class App extends JFrame {
    private final CardLayout cards = new CardLayout();
    private final JPanel root = new JPanel(cards);
    final ScoreManager scores = new ScoreManager("scores.txt");

    public App() {
        super("JavaQuest");
        add("menu", new ScreenPanel(this) {
            { body.add(column(button("Learn", () -> app.open("learn")),
                    button("Quiz", () -> app.open("quiz")),
                    button("Leaderboard", () -> app.open("board"))), BorderLayout.NORTH); }
            @Override public String title() { return "JavaQuest"; }
        });
        add("learn", new LearningPanel(this));
        add("quiz", new QuizPanel(this));
        add("board", new ScreenPanel(this) {
            @Override public String title() { return "Leaderboard"; }
            @Override public void onShow() {
                body.removeAll();
                JTextArea list = new JTextArea(String.join("\n\n", app.scores.top(5)));
                list.setEditable(false);
                body.add(list);
                body.add(button("Menu", () -> app.open("menu")), BorderLayout.SOUTH);
            }
        });
        add(root);
        setSize(360, 640);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void add(String name, ScreenPanel p) {
        p.setName(name);
        root.add(p, name);
    }

    void open(String name) {
        for (Component c : root.getComponents())
            if (name.equals(c.getName())) ((ScreenPanel) c).onShow();
        cards.show(root, name);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App().setVisible(true));
    }
}
