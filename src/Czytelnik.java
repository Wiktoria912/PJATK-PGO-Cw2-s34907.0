public class Czytelnik {
    //przechowuje dane o użytkowniku
    private String imie;
    private String nazwisko;
    private int numerKarty;
    private int liczbaWypozyczen;

    // ustawia dane
    public Czytelnik(String imie, String nazwisko, int numerKarty) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.numerKarty = numerKarty;
        this.liczbaWypozyczen = 0; // Na początku czytelnik ma 0 książek
    }

    //Wypisuje dane
    public void wypiszDane() {
        System.out.println("Czytelnik: " + imie + " " + nazwisko +
                " | Nr karty: " + numerKarty +
                " | Wypożyczone: " + liczbaWypozyczen);
    }

    //pole liczbaWypozyczen
    public void zwiekszLiczbeWypozyczen() {
        this.liczbaWypozyczen++;
    }

    public void zmniejszLiczbeWypozyczen() {
        if (this.liczbaWypozyczen > 0) {
            this.liczbaWypozyczen--;
        }
    }
    public String getNazwisko(){
        return this.nazwisko;
    }
}