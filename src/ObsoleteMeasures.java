import java.util.Scanner;

public class ObsoleteMeasures {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final double GRAMS_PER_LUOTI = 13.28;
        final int LUOTI_PER_NAULA = 32;
        final int NAULA_PER_LEIVISKA = 20;

        System.out.print("Weight (g): ");
        int grams = Integer.parseInt(scanner.nextLine());

        double totalLuoti = grams / GRAMS_PER_LUOTI;

        int leiviska = (int) totalLuoti / (LUOTI_PER_NAULA * NAULA_PER_LEIVISKA);
        int remainingLuotiAfterLeiviska = (int) totalLuoti % (LUOTI_PER_NAULA * NAULA_PER_LEIVISKA);

        int naula = remainingLuotiAfterLeiviska / LUOTI_PER_NAULA;
        double luoti = totalLuoti % LUOTI_PER_NAULA;

        System.out.printf("%d grams is %d leiviskä, %d naula, and %.2f luoti.\n", grams, leiviska, naula, luoti);
    }
}