import java.util.Scanner;

public class PovratNovcanica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double iznosZaPovrat = 0.0d;

        try {
            System.out.println("Upišite iznos koji je potrebno vratiti kupcu: ");
            iznosZaPovrat = Double.parseDouble(sc.nextLine());
            izracunajPovratNovca(iznosZaPovrat);
        } catch (NumberFormatException e) {
            System.err.println("Format iznosa za povrat kupcu nije ispravan");
        }


    }

    public static void izracunajPovratNovca(double iznosZaPovrat){
        double[] apoeni = {500, 200, 100, 50, 20, 10, 5, 2, 1, 0.5, 0.2, 0.1, 0.05, 0.02, 0.01};
        int[] kolicina = new int[15];
        int kolicinaApoena = 0;
        double ostatak = iznosZaPovrat;

        for (int i = 0; i < apoeni.length; i++) {
            kolicinaApoena = 0;
            while(ostatak >= apoeni[i]){
                ostatak -= apoeni[i];
                kolicinaApoena += 1;
            }
            if(ostatak > 0 && ostatak < 0.01) kolicinaApoena +=1;
            kolicina[i] = kolicinaApoena;
        }

        System.out.print("Kupcu je potrebno uzvratiti slijedeće apoene:");
        for (int i = 0; i < kolicina.length; i++) {
            if(kolicina[i] > 0) System.out.printf("\nApoen od %s - broj apoena %s", apoeni[i], kolicina[i]);
        }
    }
}
