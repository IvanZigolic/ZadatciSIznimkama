import java.util.InputMismatchException;
import java.util.Scanner;

public class PizzaParty {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(System.in);
            System.out.println("Koliko pizza je naruceno? ");
            int brojPizza = Integer.parseInt(input.nextLine());

            System.out.println("Koliko ljudi ce biti na zabavi? ");
            String unos = input.nextLine();
            int brojLjudi;

            try {
                brojLjudi = Integer.parseInt(unos);
            } catch (NumberFormatException e) {
                throw new InputMismatchException("Greska: unesite cijele brojeve!");
            }

            if (brojLjudi == 0) {
                throw new ArithmeticException("Ne mozemo podijeliti pizzu na 0 ljudi!");
            }
            System.out.println("Svatko ce dobiti: " + izracunajSnite(brojPizza, brojLjudi) + " snita");

        } catch (ArithmeticException e) {
            System.err.println(e.getMessage());
        }
    }
    public static int izracunajSnite(int brojPizza, int brojLjudi){
        int snite = brojPizza * 8;
        return snite / brojLjudi;
    }
}