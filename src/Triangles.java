import java.util.Scanner;

public class Triangles {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Length of the first leg: ");
        double firstLeg = Double.parseDouble(scanner.nextLine());

        System.out.print("Length of the second leg: ");
        double secondLeg = Double.parseDouble(scanner.nextLine());

        double hypotenuse = Math.sqrt(firstLeg * firstLeg + secondLeg * secondLeg);

        System.out.println("The length of the hypotenuse is " + hypotenuse);
    }
}