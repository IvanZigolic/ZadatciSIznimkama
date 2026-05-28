import java.util.Scanner;

public class KlubJava {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Dobrodosao u klub Java");
        System.out.println("Unesite svoje godine: ");
        int brojGodina = Integer.parseInt(input.nextLine());
        try {
            provjeriDob(brojGodina);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    public static void provjeriDob(int dob) {
        if (dob < 18) {
            throw new IllegalArgumentException("Ulaz zabranjen: Premlad za ulazak!");
        } else if (dob > 100) {
            throw new IllegalArgumentException("Osobna iskaznica izgleda lazno!");
        } else {
            System.out.println("Dobrodosao u klub!");
        }
    }
}