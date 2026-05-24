import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== QUIZ WIEDZY ===\n");

        PytanieZamkniete[] pytania = {
            new PytanieZamkniete(
                "Jakie jest największe jezioro w Polsce?",
                "jezioro.png",
                "Jezioro Śniardwy",
                "Jezioro Mamry",
                "Jezioro Niegocin",
                'A'
            ),
            new PytanieZamkniete(
                "W którym roku Polska wstąpiła do Unii Europejskiej?",
                "ue.png",
                "2002",
                "2004",
                "2006",
                'B'
            ),
            new PytanieZamkniete(
                "Który pierwiastek oznaczany jest symbolem 'O'?",
                "chemia.png",
                "Złoto",
                "Osmium",
                "Tlen",
                'C'
            )
        };

        int liczbaPoprawnych = 0;

        for (int i = 0; i < pytania.length; i++) {
            System.out.println("Pytanie " + (i + 1) + ":");
            System.out.println(pytania[i].pobierzTrescZOdpowiedziami());
            System.out.print("Twoja odpowiedź (A/B/C): ");

            char odpowiedzUzytkownika = pobierzOdpowiedz(scanner);

            boolean wynik = pytania[i].sprawdzOdpowiedz(odpowiedzUzytkownika);

            if (wynik) {
                System.out.println("✔ Poprawna odpowiedź!\n");
                liczbaPoprawnych++;
            } else {
                System.out.println("✘ Niepoprawna odpowiedź.\n");
            }
        }

        System.out.println("=== WYNIK KOŃCOWY ===");
        System.out.println("Poprawnych odpowiedzi: " + liczbaPoprawnych + " / " + pytania.length);
        System.out.printf("Wynik: %.0f%%%n", (double) liczbaPoprawnych / pytania.length * 100);

        scanner.close();
    }

    private static char pobierzOdpowiedz(Scanner scanner) {
        while (true) {
            String wejscie = scanner.nextLine().trim().toUpperCase();
            if (wejscie.length() == 1 && (wejscie.charAt(0) == 'A' ||
                                           wejscie.charAt(0) == 'B' ||
                                           wejscie.charAt(0) == 'C')) {
                return wejscie.charAt(0);
            }
            System.out.print("Nieprawidłowe dane. Wpisz A, B lub C: ");
        }
    }
}
