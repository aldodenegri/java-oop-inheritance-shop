public class Televisori extends Prodotto {
    private int pollici;
    private boolean smartTv;

    public Televisori(int codice, String nome, String marca, double prezzo, int iva, int pollici, boolean smartTv) {
        super(codice, nome, marca, prezzo, iva);
        this.pollici = pollici;
        this.smartTv = smartTv;
    }
    public int getPollici() {
        return pollici;
    }
    public boolean getSmartTv() {
        return smartTv;
    }

}
