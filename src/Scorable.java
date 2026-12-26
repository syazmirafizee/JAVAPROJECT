// Creator: Muhamad Syazmi Rafizee bin Rasid (84630) | Tester: Muhammad Shamsul Arif bin Arman (99980)
public interface Scorable {
    int getPercentage();

    default String getMessage() {
        int p = getPercentage();
        if (p >= 80) return "Outstanding!";
        if (p >= 60) return "That's good!";
        if (p >= 40) return "Good try!";
        if (p >= 20) return "You can do better!";
        return "Don't give up!";
    }
}
