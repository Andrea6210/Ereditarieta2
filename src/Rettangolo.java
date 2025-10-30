public class Rettangolo extends Forma{

    int base;
    int altezza;



    @Override
    public void calcolaArea(int base, int altezza) {
        int area;
        area = base*altezza;
        System.out.println(""+area);
    }
}
