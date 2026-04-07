import java.util.Scanner;

public class ObrnutiRedoslijedRijeci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String korisnickiUnos = "";

        System.out.println("Upišite tekst kojeg želite ispisati u obrnutom redoslijedu: ");

        try{
            korisnickiUnos = sc.nextLine();
            ispisiObrnuto(korisnickiUnos);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public static void ispisiObrnuto(String textZaIspis){
        String[] rijeci = textZaIspis.split("\\s");

        System.out.println("Ispis teksta obrnutim redoslijedom: ");

        for (int i = rijeci.length-1; i >=0 ; i--) {
            System.out.print(rijeci[i] + " ");
        }
    }
}
