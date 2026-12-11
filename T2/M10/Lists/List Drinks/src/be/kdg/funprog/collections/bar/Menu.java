package be.kdg.funprog.collections.bar;

import java.util.ArrayList;
import java.util.List;

public class Menu {
    private List<Drink> drinks=new ArrayList<>();

    // Methods
    public void addDrink(Drink drink) {
        drinks.add(drink);
    }
}
