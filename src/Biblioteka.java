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
}