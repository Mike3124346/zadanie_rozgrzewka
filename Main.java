public class Main {
    public static void main(String[] args) {
        STUDENT s1 = new STUDENT("Jan", "Kowalski", 4.5, 'M', "Informatyka");
        STUDENT s2 = new STUDENT("Anna", "Nowak", 3.0, 'K', "Informatyka");
        STUDENT s3 = new STUDENT("Piotr", "Wiśniewski", 2.5, 'M', "Matematyka");

        s1.ZmienOcene(5.0);
        s2.ZmienKierunek("Matematyka");
        s3.UstawPlec('K');

        s1.SprawdzZaliczenie();
        s3.SprawdzZaliczenie();

        STUDENT.WyswietlSredniaOcenaKierunku(s1, s2, s3, "Informatyka");
        STUDENT.WyswietlSredniaOcenaKierunku(s1, s2, s3, "Matematyka");
    }
}
