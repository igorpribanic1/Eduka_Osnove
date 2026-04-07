import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class EvidencijaVozila {

    public static void main(String[] args) {
        ArrayList<Vozilo> vozila = new ArrayList<>();
        boolean krajRada = false;
        String odabirKorisnika;
        String datoteka = "Evidencija.txt";

        System.out.println("Dobrodošli u aplikaciju za Evidenciju vozila!");

        try(Scanner sc = new Scanner(System.in);) {
            while(!krajRada) {
                prikaziIzbornik();
                odabirKorisnika = sc.nextLine();

                switch(odabirKorisnika) {
                    case "1":
                        ispisiEvidencijuVozila(vozila);
                        break;
                    case "2":
                        ucitajPodatkeIzDatoteke(datoteka, vozila);
                        break;
                    case "3":
                        vozila.add(noviAuto(sc));
                        break;
                    case "4":
                        vozila.add(noviMotor(sc));
                        break;
                    case "5":
                        spremiPodatkeUDatoteku(datoteka, vozila);
                        break;
                    case "6":
                        System.out.println("Kraj rada. Izlaz iz aplikacije!");
                        krajRada = true;
                        break;
                    default:
                        System.err.println("Neispravan odabir!");
                }

            }
        } catch (Exception e) {
            System.err.print(e.getMessage());
        }
    }

    public static void spremiPodatkeUDatoteku(String datoteka, ArrayList vozila) {
        File f = new File(datoteka);

        if (f.exists()) {
            try (FileWriter fw = new FileWriter(f);
                 BufferedWriter bw = new BufferedWriter(fw)) {

                for(Object v : vozila) {
                    if(v instanceof Automobil) {
                        bw.write("A-" + ((Automobil) v).getRegistarskiBroj() + "," +
                                ((Automobil) v).getMarka() + "," + ((Automobil) v).getGodinaProizvodnje() + "," + ((Automobil) v).getBrojVrata());
                        bw.newLine();
                    } else  if(v instanceof Motocikl) {
                        bw.write("M-" + ((Motocikl) v).getRegistarskiBroj() + "," +
                                ((Motocikl) v).getMarka() + "," + ((Motocikl) v).getGodinaProizvodnje() + "," + ((Motocikl) v).getTipMotora());
                        bw.newLine();
                    }
                }

                bw.flush();
                System.out.println("Podaci vozila uspješno upisani iz Evidencije vozila u datoteku!");

            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        } else {
            System.err.println("Datoteka ne postoji.");
        }
    }

    public static void ucitajPodatkeIzDatoteke(String datoteka, ArrayList vozila) {
        File f = new File(datoteka);

        if (f.exists()) {
            try (FileReader fr = new FileReader(f);
                 BufferedReader br = new BufferedReader(fr)) {

                String linija;

                while ((linija = br.readLine()) != null) {
                    if (linija.substring(0, 2).equals("A-")) {
                        Automobil auto;
                        String[] podaci = linija.substring(2).split(",");
                        vozila.add(new Automobil(podaci[0], podaci[1], Integer.parseInt(podaci[2]), Integer.parseInt(podaci[3])));
                    } else if (linija.substring(0, 2).equals("M-")) {
                        Motocikl motor;
                        String[] podaci = linija.substring(2).split(",");
                        vozila.add(new Motocikl(podaci[0], podaci[1], Integer.parseInt(podaci[2]), podaci[3]));
                    }
                }

                System.out.println("Podaci vozila uspješno učitani iz datoteke u Evidenciju vozila!");

            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        } else {
            System.err.println("Datoteka ne postoji.");
        }
    }

    public static void ispisiEvidencijuVozila(ArrayList vozila) {
        if(vozila.size() == 0) {
            System.err.println("Nema niti jedno vozilo u evidenciji!");
        } else {
            System.out.print("Ispis Evidencije vozila:");
            for (Object o : vozila) {
                if (o instanceof Automobil) {
                    ((Automobil) o).prikaziPodatke();
                } else if (o instanceof Motocikl) {
                    ((Motocikl) o).prikaziPodatke();
                }
            }
            System.out.println("\nKraj ispisa!");
        }
    }

    public static Automobil noviAuto(Scanner sc) {
        String registarskiBroj = "";
        String marka = "";
        int godinaProizvodnje = 0;
        int brojVrata = 0;

        try {
            System.out.print("Upišite registartski broj automobila: ");
            registarskiBroj = sc.nextLine();
            System.out.print("Upišite marku automobila: ");
            marka = sc.nextLine();
            try {
                System.out.print("Upišite godinu proizvodnje automobila: ");
                godinaProizvodnje = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                throw new NeispravniPodaciException("Godina proizvodnje automobila mora biti cijeli broj!");
            }
            try {
                System.out.print("Upišite broj vrata automobila: ");
                brojVrata = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                throw new NeispravniPodaciException("Broj vrata automobila mora biti cijeli broj!");
            }

            System.out.println("Novi automobil uspješno je dodan u Evidenciju vozila");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return new Automobil(registarskiBroj, marka, godinaProizvodnje, brojVrata);
    }

    public static Motocikl noviMotor(Scanner sc) {
        String registarskiBroj = "";
        String marka = "";
        int godinaProizvodnje = 0;
        String tipMotora = "";

        try {
            System.out.print("Upišite registartski broj motocikla: ");
            registarskiBroj = sc.nextLine();
            System.out.print("Upišite marku motocikla: ");
            marka = sc.nextLine();
            try {
                System.out.print("Upišite godinu proizvodnje motocikla: ");
                godinaProizvodnje = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                throw new NeispravniPodaciException("Godina proizvodnje motocikla mora biti cijeli broj!");
            }
            System.out.print("Upišite tip motora motocikla: ");
            tipMotora = sc.nextLine();

            System.out.println("Novi motocikl uspješno je dodan u Evidenciju vozila");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return new Motocikl(registarskiBroj, marka, godinaProizvodnje, tipMotora);
    }

    public static void prikaziIzbornik() {
        System.out.println("Odaberite jednu od ponuđenih opcija:" +
                "\n\t1 - Ispišite podatke iz Evidencije vozila" +
                "\n\t2 - Učitajte podatke iz datoteke u Evidenciju vozila" +
                "\n\t3 - Upišite novi automobil u Evidenciju vozila" +
                "\n\t4 - Upišite novi motor u Evidenciju vozila" +
                "\n\t5 - Spremite podatke iz Evidencije u datoteku" +
                "\n\t6 - Izlaz iz aplikacije");
    }
}
