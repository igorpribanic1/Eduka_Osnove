public class ArmstrongoviBrojevi {
    public static void main(String[] args) {
        int suma = 0;
        int znamenka = 0;
        int tmpBroj = 0;

        System.out.println("Ispis Armstrongovih brojeva manjih od 10.000");

        for (int i = 0; i < 10000; i++) {
            tmpBroj = i;
            suma = 0 ;
            do{
                znamenka = tmpBroj % 10;
                suma += Math.pow(znamenka, 3);
                tmpBroj = tmpBroj / 10;
            } while (tmpBroj > 9);
            suma += Math.pow(tmpBroj, 3);

            if (i == suma) System.out.printf("\nBroj %d je Armstrongov broj!", i);
        }

    }
}
