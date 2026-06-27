package OO2_PKLK;

import java.util.ArrayList;
import java.util.List;

class Artikl {
    private String naziv;
    private int kolicina;

    public Artikl(String naziv, int kolicina){
        this.naziv = naziv;
        this.kolicina = kolicina;
    }


    public String getNaziv(){
        return naziv;
    }

    public int getKolicina(){
        return kolicina;
    }

    public void dodajKolicinu(int kolicina){
        this.kolicina += kolicina;
    }

    @Override
    public String toString(){
        return naziv + " " + kolicina;
    }

}

class MagacinA {
    private static MagacinA instance = null;

    private List<Artikl> artikli;

    private MagacinA(){
        artikli = new ArrayList<>();
    }

    public static MagacinA getInstance(){
        if(instance == null){
            instance = new MagacinA();
        }
        return instance;
    }

    public void dodajArtikl(Artikl artikl){
        for(Artikl a : artikli){
            if(a.getNaziv().equals(artikl.getNaziv())){
                a.dodajKolicinu(artikl.getKolicina());
                return;
            }
        }

        artikli.add(artikl);
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();

        for(Artikl a :artikli){
            sb.append(a.toString());
            sb.append("\n");
        }
        return sb.toString();
    }

}

public class ZadatakA1 {
    public static void main(String[] args) {
        MagacinA magacin = MagacinA.getInstance();

        magacin.dodajArtikl(new Artikl("Mleko", 10));
        magacin.dodajArtikl(new Artikl("Hleb", 5));
        magacin.dodajArtikl(new Artikl("Mleko", 7));
        magacin.dodajArtikl(new Artikl("Sok", 3));

        System.out.println(magacin);
    }
}
