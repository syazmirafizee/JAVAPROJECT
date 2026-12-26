// Creator: Muhammad Shamsul Arif bin Arman (99980) | Tester: Evan Arnold Juinis (97397)
import java.awt.*;
import javax.swing.*;

/** Ten lessons, each with text and an image. */
public class LearningPanel extends ScreenPanel implements Navigable {
    private static final String[][] LESSONS = {
        {"What is Java", "Java is an object-oriented language. javac compiles .java source into bytecode (.class). The JVM runs that bytecode on any operating system."},
        {"Variables", "A variable is a named box for a value. Declare it with a type:\n\nint age = 20;\n\nUse final to make it constant."},
        {"Data Types", "Primitive types include int (whole numbers), double (decimals), char (one character) and boolean (true or false). String is a class, not a primitive."},
        {"Operators", "Arithmetic: + - * / %\n% gives the remainder: 7 % 3 is 1.\n\nDividing two ints drops the decimal: 7 / 2 is 3."},
        {"If Statements", "if (mark >= 40) {\n  pass();\n} else {\n  retry();\n}\n\nThe first block runs only when the condition is true."},
        {"Loops", "for (int i = 0; i < 3; i++)\n\nA for loop suits a known count. A while loop repeats while a condition holds. do-while runs at least once."},
        {"Arrays", "int[] a = new int[3];\n\nAn array has a fixed length (a.length). Indexes start at 0, so the last one is length - 1."},
        {"Methods", "A method is a reusable block:\n\nint add(int a, int b) {\n  return a + b;\n}\n\nvoid means nothing is returned. Overloading: same name, different parameters."},
        {"Classes and Objects", "A class is a blueprint. An object is made from it with new:\n\nCar c = new Car();\n\nA constructor sets up the new object."},
        {"Inheritance", "class Dog extends Animal\n\nThe child inherits the parent's members. It can override a method to change behaviour. An interface is added with implements."}
    };
    private int page;
    private JLabel picture, progress;
    private JTextArea text;
    private JComboBox<String> topics;

    public LearningPanel(App app) {
        super(app);
        topics = new JComboBox<>();
        for (String[] l : LESSONS) topics.addItem(l[0]);
        picture = new JLabel();
        text = new JTextArea();
        text.setEditable(false);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        text.setFont(new Font("SansSerif", Font.PLAIN, 15));
        progress = new JLabel("", SwingConstants.CENTER);
        JPanel top = new JPanel(new BorderLayout(0, 8));
        top.add(topics, BorderLayout.NORTH);
        top.add(picture);
        JPanel nav = new JPanel(new GridLayout(1, 3, 6, 0));
        nav.add(button("Back", this::previous));
        nav.add(button("Menu", () -> app.open("menu")));
        nav.add(button("Next", this::next));
        body.add(top, BorderLayout.NORTH);
        body.add(new JScrollPane(text));
        body.add(column(progress, nav), BorderLayout.SOUTH);
        topics.addActionListener(e -> goTo((String) topics.getSelectedItem()));
        goTo(0);
    }

    @Override public String title() { return "Learn Java"; }
    @Override public void next() { goTo(page + 1); }
    @Override public void previous() { goTo(page - 1); }

    @Override public void goTo(int p) {
        if (p < 0 || p >= LESSONS.length) return;
        page = p;
        picture.setIcon(new ImageIcon("images/" + (p + 1) + ".png"));
        text.setText(LESSONS[p][1]);
        text.setCaretPosition(0);
        progress.setText("Lesson " + (p + 1) + " of " + LESSONS.length);
        topics.setSelectedIndex(p);
    }

    @Override public void goTo(String topic) {
        for (int i = 0; i < LESSONS.length; i++)
            if (LESSONS[i][0].equals(topic) && i != page) goTo(i);
    }
}
