public class Bil {

    private String märke;
    private String modell;
    private String reg_nr;
    private int årsmodell;

    public Bil(String märke, String modell, String reg_nr, int årsmodell) {
        this.märke = märke;
        this.modell = modell;
        this.reg_nr = reg_nr;
        this.årsmodell = årsmodell;
    }


    public String getMärke() {
        return märke;
    }

    public String getModell() {
        return modell;
    }

    public String getReg_nr() {
        return reg_nr;
    }

    public int getÅrsmodell() {
        return årsmodell;
    }

    public String toString() {
        return "Bil{" + "märke='" + märke + ", modell='" + modell + ", reg_nr='" + reg_nr + ", årsmodell=" + årsmodell + '}';
    }

}
