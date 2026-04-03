public class Main {
    public static void main(String[] args) {
// wypisane książki
        Ksiazka k1 = new Ksiazka("Wiedźmin", "Andrzej Sapkowski", 300, true);
        Ksiazka k2 = new Ksiazka("Hobbit", "J.R.R. Tolkien", 310, true);
        Ksiazka k3 = new Ksiazka("Harry Potter", "J.K. Rowling", 400, false);

        // 2. Wypisujemy informacje o książkach przed zmianami
        System.out.println("--- Stan początkowy ---");
        k1.wypiszInfo(); // Wywołuje metodę wyświetlającą dane k1
        k2.wypiszInfo(); //dane k2
        k3.wypiszInfo(); //dane k3

        // 3. Testujemy metody zmieniające stan obiektu
        System.out.println("\n--- Testowanie wypożyczenia i zwrotu ---");
        k1.wypozycz(); // Zmieniamy stan k1 na niedostępna (false)
        k3.zwroc();    // Zmieniamy stan k3 na dostępna (true)

        // 4. Ponowne wypisanie informacji, aby sprawdzić czy zmiany zadziałały
        k1.wypiszInfo();
        k3.wypiszInfo();
    }
}