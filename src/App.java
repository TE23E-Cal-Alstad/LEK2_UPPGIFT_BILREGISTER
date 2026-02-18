public class App {
     public static void main(String[] args) {

        Bilregister register = new Bilregister();

        // Lägg till bilar
        register.laggTillBil(new Bil("Volvo", "XC90", "ABC123", 2019));
        register.laggTillBil(new Bil("Saab", "9-5", "XYZ789", 2010));
        register.laggTillBil(new Bil("Tesla", "Model Y", "DEF456", 2023));

        // Visa alla bilar
        System.out.println("Alla bilar i registret:");
        System.out.println(register);

        // Ta bort en bil
        register.taBortBil("XYZ789");
        System.out.println("\nEfter att ha tagit bort en bil:");
        System.out.println(register);

        // Testa hitta bil
        Bil bil = register.hittaBil("DEF456");
        System.out.println("\nHittad bil: " + bil);

        // Testa lägga till dublett
        try {
            register.laggTillBil(new Bil("BMW", "M3", "ABC123", 1989));
        } catch (IllegalArgumentException e) {
            System.out.println("\nFel: " + e.getMessage());
        }
    }
}
