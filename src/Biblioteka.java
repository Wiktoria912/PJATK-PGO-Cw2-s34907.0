public class Biblioteka {
    // Pola klasy
    private Ksiazka[] ksiazki; // Tablica przechowująca
    private int liczbaKsiazek; // Licznik, ile książek aktualnie jest w tablicy

    public Biblioteka(int pojemnosc) {
        this.ksiazki = new Ksiazka[pojemnosc]; // Inicjalizacja tablicy o podanym rozmiarze [cite: 67]
        this.liczbaKsiazek = 0;               //biblioteka pusta
    }

    //dodaje książkę do tablicy
    public void dodajKsiazke(Ksiazka ksiazka) {
        if (liczbaKsiazek < ksiazki.length) { // Sprawdzenie, czy jest jeszcze miejsce w tablicy
            ksiazki[liczbaKsiazek] = ksiazka; // Wstawienie książki na kolejne wolne miejsce
            liczbaKsiazek++;                  // Zwiększenie licznika książek
        } else {
            System.out.println("Błąd: Biblioteka jest pełna!");
        }
    }

    //wypisująca tylko dostępne książki
    public void wypiszDostepneKsiazki() {
        System.out.println("--- Dostępne książki ---");
        for (int i = 0; i < liczbaKsiazek; i++) { // Pętla przechodząca przez dodane książki
            if (ksiazki[i].isDostepna()) {        // Sprawdzenie stanu pola 'dostepna' obiektu
                ksiazki[i].wypiszInfo();          // Wywołanie metody z klasy Ksiazka
            }
        }
    }

    //Zadanie 4: wypożyczenie książki
    public void wypozyczKsiazke(String tytul, Czytelnik czytelnik) {
        Ksiazka ksiazka = znajdzKsiazkePoTytule(tytul); // Szukanie książki po tytule

        if (ksiazka != null && ksiazka.isDostepna()) { // Jeśli książka istnieje i jest dostępna to...
            ksiazka.wypozycz();                       // Zmieniamy stan książki na niedostępna
            czytelnik.zwiekszLiczbeWypozyczen();      // Dodajemy książkę do konta czytelnika
            System.out.println("Pomyślnie wypożyczono: " + tytul + " dla: " + czytelnik.getNazwisko());
        } else {
            System.out.println("Nie można wypożyczyć książki: " + tytul);
        }
    }
// dodatkowa metoda do zad4
public Ksiazka znajdzKsiazkePoTytule(String tytul) {
    for (int i = 0; i < liczbaKsiazek; i++) {
        // Sprawdzamy, czy tytuł książki w tablicy zgadza się z szukanym
        if (ksiazki[i].getTytul().equals(tytul)) {
            return ksiazki[i]; // Zwracamy znalezioną książkę
        }
    }
    return null; // Jeśli pętla się skończy i nic nie znajdzie, zwracamy null
}


    // Metoda realizująca zwrot książki
    public void zwrocKsiazke(String tytul, Czytelnik czytelnik) {
        Ksiazka ksiazka = znajdzKsiazkePoTytule(tytul); // Szuka książki

        if (ksiazka != null && !ksiazka.isDostepna()) { // Jeśli książka istnieje i była wypożyczona to...
            ksiazka.zwroc();                           // Zmieniamy stan na dostępna
            czytelnik.zmniejszLiczbeWypozyczen();      // Odejmujemy z konta czytelnika
            System.out.println("Pomyślnie zwrócono: " + tytul);
        } else {
            System.out.println("Błąd podczas zwrotu książki: " + tytul);
        }
    }

}