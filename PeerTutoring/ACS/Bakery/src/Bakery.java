public class Bakery {
    private static final int MAX_PRODUCTS=10;

    private final Product[] products;
    private int nextFreeIndex;

    // Constructor
    public Bakery() {
        products = new Product[MAX_PRODUCTS];
        nextFreeIndex = 0;
    }
    // Getters
    public int getTotalNumberOfProducts() {
        return nextFreeIndex;
    }

    // Methods
    public boolean add(Product product) {
        if(product==null || nextFreeIndex>=MAX_PRODUCTS){
            return false; // Array is full or nothing was added
        }
        products[nextFreeIndex]=product;
        nextFreeIndex++;
        return true;
    }

    public void printProducts() {
        System.out.println("Bakery Products:");
        // Loop only to nextFreeIndex: the rest of the array is still null
        for(int i=0;i<nextFreeIndex;i++){
            System.out.println("Product " + (i + 1) + ": " + products[i]);
        }
    }

    public void printExpiredProducts() {
        boolean foundExpired=false;
        System.out.println("Bakery Expired Products:");
        for(int i=0;i<nextFreeIndex;i++){
            if(products[i].isExpired()){
                System.out.println("Product " + (i + 1) + ": " + products[i]);
                foundExpired=true;
            }
        }

        if(!foundExpired){
            System.out.println("No expired products found!");
        }
    }
}
