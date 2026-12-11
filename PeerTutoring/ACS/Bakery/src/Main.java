import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Bakery bakery=new Bakery();
        Product product1=new Product("Bolo de Arroz", 2.50, LocalDate.now());
        Product product2=new Product("Pampilho", 3.50, LocalDate.of(2026, 10, 21));
        CinnamonRoll cr1=new CinnamonRoll("Cinnamon Roll", 4.99, LocalDate.now(), Topping.CARAMEL);
        Coffee cf1=new Coffee("Caramel Machiatto", 3.49, LocalDate.now(), false);
        Coffee cf2=new Coffee("Vanilla Coffee", 2.99, LocalDate.now(), true);

        // Adding products to the Bakery
        bakery.add(product1);
        bakery.add(product2);
        bakery.add(cr1);
        bakery.add(cf1);
        bakery.add(cf2);

        // Printing
        bakery.printProducts();
        System.out.println("--------------------");
        bakery.printExpiredProducts();
        System.out.println("--------------------");
        System.out.printf("Total products: %d", bakery.getTotalNumberOfProducts());
    }
}
