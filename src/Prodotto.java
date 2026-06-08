public class Prodotto {
    private int codice;
    private String nome;
    private String marca;
    private double prezzo;
    private int iva;

    public Prodotto(int codice, String nome, String marca, double prezzo) {
        this.codice = codice;
        this.nome = nome;
        this.marca = marca;
        this.prezzo = prezzo;
        this.iva = 22; // IVA di default
    }   
    public int getCodice() {
        return codice;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public double getPrezzo() {
        return prezzo;
    }
    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }
    public int getIva() {
        return iva;
    }
    public double getPrezzoIva() {
        return Math.round((prezzo + (prezzo * iva / 100)) * 100.0) / 100.0;
    }
    @Override
    public String toString() {
        return "codice=" + codice + ", nome=" + nome;
    }
}
