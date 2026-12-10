package be.kdg.funprog.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class Names {
    public static void main(String[] args) {
        // Make a List and add 5 names (Strings) to it: Albert, Henry, Josephine, Annabelle and Ashraf
        List<String> names=new ArrayList<>();
        names.add("Albert");
        names.add("Henry");
        names.add("Josephine");
        names.add("Anabelle");
        names.add("Ashraf");

        // Print out the first and last name in the list
        // System.out.printf("First name: %s\n", names.get(0));
        System.out.printf("First name: %s\n", names.getFirst());
        // System.out.printf("Last name: %s\n", names.get(4));
        System.out.printf("Last name: %s\n", names.getLast());

        // Print all names, using a for-each loop
        System.out.println();
        System.out.println("Printing all names:");
        for(Iterator<String> iterator=names.iterator(); iterator.hasNext();){
            System.out.printf("%s\n", iterator.next());
        }
        System.out.println();

        // Check if the name "Georgie" is present in the list and print out the result of the test.
        String lookUpName="Georgie";
        boolean isNameInList=names.contains(lookUpName);

        System.out.printf("Looking for %s in the names list...\n", lookUpName);
        if(isNameInList)
            System.out.printf("%s is in the names list.\n", lookUpName);
        else
            System.out.printf("%s is not in the names list.\n", lookUpName);

        // Remove all names starting with A from the list
        Iterator<String> it=names.iterator();
        System.out.println();
        System.out.println("Removing names starting with A from the list...");
        while(it.hasNext()){
            if(it.next().startsWith("A"))
                it.remove();
        }
        System.out.println(names);
    }
}
