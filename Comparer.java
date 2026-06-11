package code;

public class Comparer {
    public static String compareFrequencies(double fw1, double fw2) {
        if (fw1 == fw2) return "Frequencies are equal.";
        return fw1 > fw2 ? "First frequency is higher." : "Second frequency is higher.";
    }
}
