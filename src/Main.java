//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Pair<String, Integer> pair1 = new Pair<>("Age", 25);
        Pair<Integer, String> pair2 = new Pair<>(404, "Not Found");

        System.out.println("Pair 1: " + pair1);
        System.out.println("Pair 2: " + pair2);

        // Bonus: using factory method
        Pair<String, Double> pair3 = Pair.create("Price", 19.90);
        System.out.println("Pair 3: " + pair3);

        // Bonus: equals test
        Pair<String, Integer> pair4 = new Pair<>("Age", 25);
        System.out.println("pair1 equals pair4? " + pair1.equals(pair4));

    }
}