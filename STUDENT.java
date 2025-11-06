public class STUDENT {
    String imie;
    String nazwisko;
    double ocena;
    char plec;
    String kierunek;

    public STUDENT(String imie, String nazwisko, double ocena, char plec, String kierunek) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.ocena = ocena;
        this.plec = plec;
        this.kierunek = kierunek;
        WyswietlInformacje();
    }

    public void WyswietlInformacje() {
        System.out.println("------------------------------");
        System.out.println("Imię: " + imie);
        System.out.println("Nazwisko: " + nazwisko);
        System.out.println("Ocena: " + ocena);
        System.out.println("Płeć: " + plec);
        System.out.println("Kierunek: " + kierunek);
        System.out.println("------------------------------");
    }

    public void ZmienKierunek(String nowyKierunek) {
        this.kierunek = nowyKierunek;
        WyswietlInformacje();
    }

    public void ZmienOcene(double nowaOcena) {
        this.ocena = nowaOcena;
        WyswietlInformacje();
    }

    public double ObliczSredniaOcen() {
        return ocena;
    }

    public void ZmienImie(String noweImie) {
        this.imie = noweImie;
    }

    public void ZmienNazwisko(String noweNazwisko) {
        this.nazwisko = noweNazwisko;
    }

    public boolean SprawdzZaliczenie() {
        if (ocena >= 3.0) {
            System.out.println("Student " + imie + " " + nazwisko + " zaliczył przedmiot.");
            return true;
        } else {
            System.out.println("Student " + imie + " " + nazwisko + " nie zaliczył przedmiotu.");
            return false;
        }
    }

    public void UstawPlec(char nowaPlec) {
        this.plec = nowaPlec;
        WyswietlInformacje();
    }

    public static void WyswietlSredniaOcenaKierunku(STUDENT s1, STUDENT s2, STUDENT s3, String kierunek) {
        double suma = 0;
        int licznik = 0;

        if (s1.kierunek.equals(kierunek)) {
            suma += s1.ocena;
            licznik++;
        }
        if (s2.kierunek.equals(kierunek)) {
            suma += s2.ocena;
            licznik++;
        }
        if (s3.kierunek.equals(kierunek)) {
            suma += s3.ocena;
            licznik++;
        }

        if (licznik > 0) {
            double srednia = suma / licznik;
            System.out.println("Średnia ocen dla kierunku " + kierunek + ": " + srednia);
        } else {
            System.out.println("Brak studentów na kierunku: " + kierunek);
        }
    }
}
