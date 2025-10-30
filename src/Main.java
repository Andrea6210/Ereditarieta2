public class Main{
    public static void main(String[]args) {
        Forma forma = new Forma(3,3);
        Rettangolo rettangolo = new Rettangolo();
        rettangolo.base=5;
        rettangolo.altezza=4;
        forma.calcolaArea(forma.getLato1(),forma.getLato2());
        rettangolo.calcolaArea(rettangolo.base, rettangolo.altezza);

    }
}