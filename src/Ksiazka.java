public class Ksiazka {
    private String tytul;  //przechowywuje tytuł
    private String autor;
    private int liczbaStron; //liczba całkowita
    private boolean dostempna; //true=książka jest dostępna, false= wypożyczona

public Ksiazka(String tytul, String autor, int liczaStron, boolean dostempna){
    this.tytul = tytul;
    this.autor = autor;
    this.liczbaStron = liczbaStron;
    this.dostempna = dostempna;
}
//Będzie wypisywać info o książce do kontroli
    public void wypiszInfo(){
    System.out.println("Tytuł: " + tytul+ ", Autor: " + autor +
            ", Stron: " + liczbaStron + ", Dostępna: " + (dostempna ? "Tak" : "Nie"));
    }
    //Wypisuje info o książce
    public void wypozycz(){
    this.dostempna = false;
    }
    //zmieni status na dostępny
    public void zwroc(){
        this.dostempna = true;
    }

    // Zadanie 3: metoda sprawdzająca dostępnośc książki
    public boolean isDostepna() {
        return dostempna;
    }
    public String getTytul(){
    return this.tytul;
    }

}



