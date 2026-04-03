public static void main(String[] args) {
    // 1.Biblioteka na 5 książek
    Biblioteka biblioteka = new Biblioteka(5);

    // 2.książki i czytelnik
    Ksiazka k1 = new Ksiazka("Wiedźmin", "Andrzej Sapkowski", 300, true);
    Ksiazka k2 = new Ksiazka("Hobbit", "J.R.R. Tolkien", 310, true);
    Ksiazka k3 = new Ksiazka("Harry Potter", "J.K. Rowling", 400, true);

    Czytelnik c1 = new Czytelnik("Jan", "Kowalski", 12345);

    // 3. Dodajemy książki do biblioteki
    biblioteka.dodajKsiazke(k1);
    biblioteka.dodajKsiazke(k2);
    biblioteka.dodajKsiazke(k3);

    // 4. Scenariusz testowy
    System.out.println(" Dostępne książki na początku ");
    biblioteka.wypiszDostepneKsiazki();

    System.out.println("\n Wypożyczanie ");
    biblioteka.wypozyczKsiazke("Wiedźmin", c1);

    System.out.println("\n  Dostępne po wypożyczeniu ");
    biblioteka.wypiszDostepneKsiazki();
    c1.wypiszDane();

    System.out.println("\n  Zwrot książki ");
    biblioteka.zwrocKsiazke("Wiedźmin", c1);

    System.out.println("\n  Stan końcowy ");
    biblioteka.wypiszDostepneKsiazki();
    c1.wypiszDane();
}