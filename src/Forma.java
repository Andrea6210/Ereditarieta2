public class Forma {
    int lato1;
    int lato2;

    public Forma(int lato1,int lato2){
        this.lato1=lato1;
        this.lato2=lato2;
    }

    public Forma() {
    }

    public void setLato1(int lato1) {
        this.lato1 = lato1;
    }

    public void setLato2(int lato2) {
        this.lato2 = lato2;
    }

    public int getLato1() {
        return lato1;
    }

    public int getLato2() {
        return lato2;
    }

    public void calcolaArea(int lato1, int lato2){
        int area;
        area=lato1*lato2;
       System.out.println(""+area);
    }
}
