public class Automobil extends Vozilo{
    private int brojVrata;

    public Automobil(String registarskiBroj, String marka, int godinaProizvodnje, int brojVrata) {
        super(registarskiBroj, marka, godinaProizvodnje);
        super.setTipVozila("A");
        try {
            setBrojVrata(brojVrata);
        } catch (NeispravniPodaciException e) {
            System.err.println(e.getMessage());
        }
    }

    public int getBrojVrata() {
        return brojVrata;
    }

    public void setBrojVrata(int brojVrata) throws NeispravniPodaciException {
        if(brojVrata < 0) {
            throw new NeispravniPodaciException("Unesen neispravni broj vrata za automobil! Broj vrata mora biti veći ili jednak 0!");
        } else {
            this.brojVrata = brojVrata;
        }
    }

    @Override
    public void prikaziPodatke() {
        super.prikaziPodatke();
        System.out.printf(", Broj vrata: %d", brojVrata);
    }
}
