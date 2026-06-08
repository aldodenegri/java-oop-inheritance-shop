import java.util.Scanner;

public class Carrello {
    public static void main(String[] args) throws Exception {
        // Smartphone smartphone1 = new Smartphone(1, "iPhone 13", "Apple", 999.99, 22, 123456789, 128);
        // Televisori televisore1 = new Televisori(2, "Smart TV 55\"", "Samsung", 799.99, 22, 55, true);
        // Cuffie cuffie1 = new Cuffie(3, "Cuffie Bluetooth", "Sony", 199.99, 22, "Nero", true);   
        // System.out.println("Smartphone: " + smartphone1.getNome() + " - Prezzo con IVA: " + smartphone1.getPrezzoIva());
        // System.out.println("Televisore: " + televisore1.getNome() + " - Prezzo con IVA: " + televisore1.getPrezzoIva());
        // System.out.println("Cuffie: " + cuffie1.getNome() + " - Prezzo con IVA: " + cuffie1.getPrezzoIva());

        Prodotto[] carrello = new Prodotto[3];
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < carrello.length; i++) {
            System.out.println("Inserisci il codice del prodotto:");
            int codice = input.nextInt();
            input.nextLine(); // Consuma il carattere di nuova riga
            System.out.println("Inserisci il nome del prodotto da aggiungere al carrello:");
            String nome = input.nextLine();
            System.out.println("Inserisci la marca del prodotto:");
            String marca = input.next();
            System.out.println("Inserisci il prezzo del prodotto:");
            double prezzo = input.nextDouble();
            input.nextLine(); // Consuma il carattere di nuova riga

            System.out.println("Digita un numero per scegliere il prodotto da aggiungere al carrello: 1) Smartphone, 2) Televisore, 3) Cuffie");
            int scelta = input.nextInt();
            switch (scelta) { 
                case 1:
                    System.out.println("Inserisci il codice IMEI dello smartphone:");
                    int codiceImei = input.nextInt(); // Codice IMEI di esempio
                    int memoria = 128; // Memoria di esempio
                    carrello[i]= new Smartphone(codice, nome, marca, prezzo, codiceImei, memoria);
                    break;
                case 2:
                    System.out.println("Inserisci il numero di pollici del televisore:");
                    int pollici = input.nextInt(); // Numero di pollici di esempio
                    System.out.println("Il televisore è una Smart TV?");
                    boolean smartTv = input.nextBoolean(); // Valore booleano di esempio
                    carrello[i] = new Televisori(codice, nome, marca, prezzo, pollici, smartTv);
                    break;
                case 3:
                    System.out.println("Inserisci il colore delle cuffie:");
                    String colore = input.next(); // Colore di esempio
                    System.out.println("Le cuffie sono wireless?");
                    boolean wireless = input.nextBoolean(); // Valore booleano di esempio
                    carrello[i] = new Cuffie(codice, nome, marca, prezzo, colore, wireless);
                    break;
                default:
                    System.out.println("Scelta non valida. Prodotto non aggiunto al carrello.");
            }
        }
        input.close();
        System.out.println("Prodotti nel carrello:");
        for (Prodotto prodotto : carrello) {
            System.out.println(prodotto);
        }
    }
}
