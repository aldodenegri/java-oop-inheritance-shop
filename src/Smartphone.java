public class Smartphone extends Prodotto {
    private int codiceIMEI;
    private int memoria;

    public Smartphone(int codice, String nome, String marca, double prezzo, int codiceIMEI, int memoria) {
        super(codice, nome, marca, prezzo);
        this.codiceIMEI = codiceIMEI;
        this.memoria = memoria;
    }

    public int getCodiceIMEI() {
        return codiceIMEI;
    }
    public int getMemoria() {
        return memoria;
    }
    public int setMemoria(int memoria) {
        this.memoria = memoria;
        return memoria;
    }
    @Override
    public String toString() {
        return super.toString() + ", codiceIMEI=" + codiceIMEI + ", memoria=" + memoria;   
    }
}
