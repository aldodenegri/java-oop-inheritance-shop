public class Cuffie extends Prodotto {
    private String colore;
    private boolean wireless;
    public Cuffie(int codice, String nome, String marca, double prezzo, String colore, boolean wireless) {
        super(codice, nome, marca, prezzo);
        this.colore = colore;
        this.wireless = wireless;
    }
    public String getColore() {
        return colore;
    }
    public boolean getWireless() {
        return wireless;
    }
    @Override
    public String toString() {
        return super.toString() + ", colore=" + colore + ", wireless=" + wireless;
    }
}
