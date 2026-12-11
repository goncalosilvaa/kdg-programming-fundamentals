import java.time.LocalDate;

public class DemoWines {
    public static void main(String[] args) {

        /*
         * Check after Part 1:
         * Create some test wines:
         */
        Wine w1 = new Wine("Gelso Nero", "Puglia",
                LocalDate.of(2013, 8, 10), 9.95);
        Wine w2 = new Wine("Barbera di Alba", "Piemonte",
                LocalDate.of(2015, 9, 25), 10.50);
        Wine w3 = new Wine("Gelso di Oro", "Puglia",
                LocalDate.of(2014, 9, 5), 22);
        Wine w4 = new Wine("Toscana Rosso", "Toscana",
                LocalDate.of(2013, 10, 1), 6.95);
        Wine w5 = new Wine("Montefreddo", "Emilia Romagna",
                LocalDate.of(2001, 8, 4), 8.95);

        System.out.println("=== CHECK AFTER BASIC ASSIGNMENT 1 ===");

        // Call and print toString():
        System.out.println(w1.toString());
        System.out.println(w2.toString());
        System.out.println(w3.toString());
        System.out.println(w4.toString());
        System.out.println(w5.toString());


        /*
         * Check after Part 2:
         */
        System.out.println("\n=== CHECK AFTER BASIC ASSIGNMENT 2 ===");

        Wine w6 = new Liqueur("Amaretto", "Verona",
                LocalDate.of(2007, 3, 30), 42.50, 0.29);
        Wine w7 = new Liqueur("Elixir d'Anvers", "Wilrijk",
                LocalDate.of(2013, 5, 21), 32, 0.52);

        // Call and print toString():
        System.out.println(w6.toString());
        System.out.println(w7.toString());

        /*
         * Check after Parts 3 and 4:

        System.out.println("\n=== CHECK AFTER BASIC ASSIGNMENTS 3 AND 4 ===");

        Wine w8 = new Champagne("Lancelot Reserve", "Cramant",
                LocalDate.of(2015, 10, 10), 18.20, Flavor.EXTRA_BRUT);
        Wine w9 = new Champagne("Lancelot Chevalier", "Cramant",
                LocalDate.of(2014, 9, 26), 17.60, Flavor.BRUT);
        Wine w10 = new Champagne("Bandock Des Lys", "Reims",
                LocalDate.of(2014, 10, 2), 17, Flavor.DOUX);

        // Call and print toString():
        System.out.println(w8.toString());
        System.out.println(w9.toString());
        System.out.println(w10.toString());
        */

        /*
         * Check after Assignments 5.1, 5.2 and 5.3:


        System.out.println("\n=== CHECK AFTER ASSIGNMENTS 5.1, 5.2 AND 5.3 ===");

        // Create a winery:
        Winery winery = new Winery("Legras & Haas");

        // Add wines to the winery:
        winery.addWine(w1);
        winery.addWine(w2);
        winery.addWine(w3);
        winery.addWine(w4);
        winery.addWine(w5);
        winery.addWine(w6);
        winery.addWine(w7);
        winery.addWine(w8);
        winery.addWine(w9);
        winery.addWine(w10);

        Wine w11 = new Wine("Zuidflank", "Limburg",
                LocalDate.of(2012, 7, 15), 12.50);

        // Search for wines:
        System.out.println("Searching for wines:");
        System.out.println("Lancelot Chevalier: " + winery.findWine(w9));
        System.out.println("Zuidflank: " + winery.findWine(w11));

        Wine oldestWine = winery.getOldestWine();
        System.out.printf("Oldest wine: %s = %d\n",
                oldestWine.getName(),
                oldestWine.getHarvestDate().getYear());
        */

        /*
         * Check after Part 5.4:


        // Print the winery:
        System.out.println("\n=== CHECK AFTER ASSIGNMENT 5.4 ===");
        System.out.println(winery);
         */
    }
}