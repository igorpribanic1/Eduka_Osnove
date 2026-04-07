public class Vozilo {
    private String tipVozila;
    private String registarskiBroj;
    private String marka;
    private int godinaProizvodnje;

    public Vozilo(String registarskiBroj, String marka, int godinaProizvodnje) {
        try {
            this.registarskiBroj = registarskiBroj;
            this.marka = marka;
            setGodinaProizvodnje(godinaProizvodnje);
        } catch (NeispravniPodaciException e) {
            System.err.println(e.getMessage());
        }
    }

    public String getRegistarskiBroj() {
        return registarskiBroj;
    }

    public void setRegistarskiBroj(String registarskiBroj) {
        this.registarskiBroj = registarskiBroj;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public int getGodinaProizvodnje() {
        return godinaProizvodnje;
    }

    public void setGodinaProizvodnje(int godinaProizvodnje) throws NeispravniPodaciException{
        if (godinaProizvodnje > 0) {
            this.godinaProizvodnje = godinaProizvodnje;
        } else {
            throw new NeispravniPodaciException("Godina proizvodnje vozila nije ispravno definirana! Godina proizvodnje mora biti veća ili jednaka 0!");
        }
    }

    public String getTipVozila() {
        return tipVozila;
    }

    public void setTipVozila(String tipVozila) {
        this.tipVozila = tipVozila;
    }

    public void prikaziPodatke() {
        System.out.printf("\nRegistarski broj: %s, Marka: %s, Godina proizvodnje: %d", registarskiBroj, marka, godinaProizvodnje);
    }
}
