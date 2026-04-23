package main;

public class Termek {
    private String kod;
    private int ar;

    public Termek(String kod, int ar ){
        this.ar = ar;
        this.kod = kod;
    }
    public String getKod() {
        return kod;
    }

    public int getAr() {
        return ar;
    }

}
