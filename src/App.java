public class App {
    public static void main(String[] args) throws Exception {
        Smartphone smartphone1 = new Smartphone(1, "iPhone 13", "Apple", 999.99, 22, 123456789, 128);
        Televisori televisore1 = new Televisori(2, "Smart TV 55\"", "Samsung", 799.99, 22, 55, true);
        Cuffie cuffie1 = new Cuffie(3, "Cuffie Bluetooth", "Sony", 199.99, 22, "Nero", true);   
        System.out.println("Smartphone: " + smartphone1.getNome() + " - Prezzo con IVA: " + smartphone1.getPrezzoIva());
        System.out.println("Televisore: " + televisore1.getNome() + " - Prezzo con IVA: " + televisore1.getPrezzoIva());
        System.out.println("Cuffie: " + cuffie1.getNome() + " - Prezzo con IVA: " + cuffie1.getPrezzoIva());
        
        
    }
}
