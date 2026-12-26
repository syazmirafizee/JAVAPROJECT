// Creator: Muhamad Syazmi Rafizee bin Rasid (84630) | Tester: Muhammad Shamsul Arif bin Arman (99980)
import java.util.*;

/** Abstract question; each type decides how it is answered. */
public abstract class Question {
    protected final String text, answer;
    Question(String text, String answer) { this.text = text; this.answer = answer; }
    public String text() { return text; }
    public abstract String[] options();   // null means the user types
    public boolean check(String reply) {
        return reply != null && reply.trim().equalsIgnoreCase(answer);
    }
}

class ChoiceQuestion extends Question {
    private final String[] all;
    ChoiceQuestion(String text, String answer, String... wrong) {
        super(text, answer);
        all = Arrays.copyOf(wrong, wrong.length + 1);
        all[wrong.length] = answer;
        Collections.shuffle(Arrays.asList(all));
    }
    @Override public String[] options() { return all; }
}

class TrueFalseQuestion extends ChoiceQuestion {
    TrueFalseQuestion(String text, boolean yes) {
        super(text, yes ? "True" : "False", yes ? "False" : "True");
    }
    @Override public String text() { return "True or False: " + text; }
    @Override public String[] options() { return new String[] {"True", "False"}; }
}

class FillQuestion extends Question {
    FillQuestion(String text, String answer) { super(text, answer); }
    @Override public String text() { return "Fill in the blank: " + text; }
    @Override public String[] options() { return null; }
    @Override public boolean check(String reply) {
        return reply != null && super.check(reply.replace(";", ""));
    }
}
