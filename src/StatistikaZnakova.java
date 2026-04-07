import java.util.Scanner;

public class StatistikaZnakova {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String korisnickiUnos = "";

        System.out.println("Upišite tekst za kojeg želite ispisati statistiku korištenja znakova:");

        try{
            korisnickiUnos = sc.nextLine();
            ispisiStatistiku(korisnickiUnos);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public static void ispisiStatistiku(String tekst){
        char[] znakovi = tekst.toCharArray();
        int slova = 0;
        int brojevi = 0;
        int ostalo = 0;

        for(char c : znakovi){
           if(Character.isDigit(c)) {
               brojevi += 1;
           } else if(Character.isLetter(c)) {
               slova += 1;
           } else {
               ostalo += 1;
           }
        }

        System.out.println("Statistika unesenog teksta je:");
        System.out.printf("Slova %s: ", slova);
        System.out.printf("\nBrojevi %s: ", brojevi);
        System.out.printf("\nOstali znakovi %s: ", ostalo);
    }

}
