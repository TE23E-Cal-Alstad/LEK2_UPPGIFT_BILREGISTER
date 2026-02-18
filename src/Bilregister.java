import java.util.ArrayList;

public class Bilregister {

    // privat lista som lagrar bilar
    private ArrayList<Bil> bilar;

    //Konstruktor som skapar en tom lista
    public Bilregister() {
        bilar = new ArrayList<>();
    }
    

    //Skriv ut alla bilar
    public void listaBilar() {
        for (Bil bil : bilar) {
            IO.println(bil);
        }
    }

    //1. Hitta bil via registreringsnummer
    public Bil hittaBil(String registreringsnummer) {
        for (Bil bil : bilar) {
            if (bil.getReg_nr().equals(registreringsnummer)) {
                return bil;
            }
        }
        return null; //Om ingen bil hittades
    }

    //2. Lägg till bil via registreringsnummer
    public void laggTillBil(Bil bil){
        if (hittaBil(bil.getReg_nr()) != null){
            throw new IllegalArgumentException("Bil med detta registreringsnummer finns redan.");
        }
        bilar.add(bil);
    }

    //3. Ta bort bil
    public void taBortBil(String registreringsnummer){
        Bil bil = hittaBil(registreringsnummer);

        if (bil == null){
            throw new IllegalArgumentException("Bilen finns inte i registret!");
        }

        bilar.remove(bil);
    }

    //Skriv ut bilar toString
    @Override
    public String toString(){
        String resultat = "";
        for (Bil bil : bilar){
            resultat += bil + "\n";
        }
        return resultat;
    }
}
