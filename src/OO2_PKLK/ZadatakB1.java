package OO2_PKLK;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class Prijava {
    private String nazivPredmeta;
    private int brojStudenata;

    public Prijava(String nazivPredmeta, int brojStudenata){
        this.nazivPredmeta = nazivPredmeta;
        this.brojStudenata = brojStudenata;

        Evidencija.getInstance().dodajPrijavu(this);
    }

    public String getNazivPredmeta(){
        return nazivPredmeta;
    }

    public int getBrojStudenata(){
        return brojStudenata;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;

        if(!(obj instanceof Prijava)) return false;

        Prijava prijava = (Prijava) obj;

        return Objects.equals(this.nazivPredmeta, prijava.nazivPredmeta) && Objects.equals(this.brojStudenata, prijava.brojStudenata);
    }

    @Override
    public int hashCode(){
        return Objects.hash(nazivPredmeta, brojStudenata);
    }

    @Override
    public String toString(){
        return String.format("Prijava predmeta %s sa brojem studenata %d", nazivPredmeta, brojStudenata);
    }

}

class Evidencija {
    private static Evidencija instance = null;

    private List<Prijava> prijave;

    private Evidencija(){
        prijave = new ArrayList<>();
    }

    public static Evidencija getInstance(){
        if(instance == null){
            instance = new Evidencija();
        }
        return instance;
    }

    public void dodajPrijavu(Prijava prijava){
        if(!prijave.contains(prijava)) {
            prijave.add(prijava);
        }
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();

        for(Prijava prijava : prijave){
            sb.append(prijava.toString());
            sb.append("\n");
        }
        return sb.toString();
    }

}



public class ZadatakB1{
    public static void main(String[] args) {
        new Prijava("OOP2", 120);
        new Prijava("Matematika2", 80);
        new Prijava("OOP2", 150);
        new Prijava("OOP2", 90);

        System.out.println(Evidencija.getInstance());
    }
}
