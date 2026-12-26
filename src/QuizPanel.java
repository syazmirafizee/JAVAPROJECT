// Creator: Muhamad Syazmi Rafizee bin Rasid (84630) | Tester: Muhammad Shamsul Arif bin Arman (99980)
import java.awt.*;
import java.util.*;
import javax.swing.*;

/** 20 timed questions in three types. */
public class QuizPanel extends ScreenPanel implements Scorable {
    private static final int LIMIT = 30;
    private final java.util.List<Question> list = new ArrayList<>();
    private final JLabel status = new JLabel();
    private final javax.swing.Timer timer = new javax.swing.Timer(1000, e -> tick());
    private int index, correct, points, left, used;

    public QuizPanel(App app) {
        super(app);
        mc("Which command compiles Java?", "javac", "java", "run", "jar");
        mc("Which type holds 3.14?", "double", "int", "char", "boolean");
        mc("What is 7 % 3?", "1", "2", "0", "3");
        mc("Which keyword creates an object?", "new", "class", "this", "make");
        mc("Which keyword inherits a class?", "extends", "implements", "inherits", "super");
        mc("First index of an array?", "0", "1", "-1", "2");
        mc("Which loop runs at least once?", "do-while", "for", "while", "none");
        mc("Bytecode is run by the", "JVM", "javac", "editor", "BIOS");
        tf("String is a primitive type.", false);
        tf("7 / 2 with two ints gives 3.", true);
        tf("An array can change its length.", false);
        tf("A void method returns no value.", true);
        tf("A class can implement an interface.", true);
        tf("Java ignores upper and lower case.", false);
        fill("A constant is declared with the keyword ___", "final");
        fill("A boolean is either true or ___", "false");
        fill("A method sends back a value using ___", "return");
        fill("A class is a ___ for objects.", "blueprint");
        fill("To use an interface, a class writes ___", "implements");
        fill("The number of items in array a is a.___", "length");
    }

    private void mc(String q, String a, String... w) { list.add(new ChoiceQuestion(q, a, w)); }
    private void tf(String q, boolean a) { list.add(new TrueFalseQuestion(q, a)); }
    private void fill(String q, String a) { list.add(new FillQuestion(q, a)); }

    @Override public String title() { return "Quiz"; }
    @Override public int getPercentage() { return correct * 100 / list.size(); }

    @Override public void onShow() {
        Collections.shuffle(list);
        index = correct = points = used = 0;
        ask();
    }

    private void ask() {
        Question q = list.get(index);
        left = LIMIT;
        body.removeAll();
        body.add(column(status, new JLabel("<html><body style='width:220px'>" + q.text())), BorderLayout.NORTH);
        JPanel answers = column();
        if (q.options() == null) {
            JTextField field = new JTextField();
            field.addActionListener(e -> submit(field.getText()));
            answers.add(field);
            answers.add(button("Submit", () -> submit(field.getText())));
        } else {
            for (String o : q.options()) answers.add(button(o, () -> submit(o)));
        }
        JPanel holder = new JPanel(new BorderLayout());
        holder.add(answers, BorderLayout.NORTH);
        body.add(holder);
        body.add(button("Quit", Color.GRAY, () -> { timer.stop(); app.open("menu"); }), BorderLayout.SOUTH);
        showStatus();
        body.revalidate();
        body.repaint();
        timer.restart();
    }

    private void showStatus() {
        status.setText("Q" + (index + 1) + "/" + list.size() + "   Points: " + points + "   Time: " + left + "s");
    }

    private void tick() {
        left--;
        showStatus();
        if (left <= 0) submit(null);
    }

    private void submit(String reply) {
        timer.stop();
        Question q = list.get(index);
        used += LIMIT - left;
        boolean ok = q.check(reply);
        if (ok) { correct++; points += 10 + left / 3; }   // speed bonus
        JOptionPane.showMessageDialog(this, ok ? "Correct!" : "Not quite. Answer: " + q.answer);
        if (++index < list.size()) ask(); else finish();
    }

    private void finish() {
        int pct = getPercentage();
        String name = JOptionPane.showInputDialog(this, "Your name for the leaderboard:");
        app.scores.save(name, points, pct);
        JOptionPane.showMessageDialog(this, "Score: " + pct + "%  " + getMessage()
                + "\nPoints: " + points + "\nStars: " + app.scores.getStars(pct) + " of 3"
                + "\nBadge: " + app.scores.getBadge(pct, used));
        app.open("board");
    }
}
