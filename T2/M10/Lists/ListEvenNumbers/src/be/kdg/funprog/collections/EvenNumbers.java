package be.kdg.funprog.collections;

import java.util.*;

// Make a class be.kdg.funprog.collections.EvenNumbers with a main method
public class EvenNumbers {
    public static void main(String[] args) {
        Random rand = new Random();
        List<Integer> numberList=new ArrayList<>();
        Iterator<Integer> it;

        // Make a List numberList with 20 random numbers between 1 and 50 (both inclusive)
        for(int i=0;i<20;i++) {
            numberList.add(rand.nextInt(1, 51));
        }

        // Print the list without using a loop
        System.out.println(numberList);

        // Copy the list to an array numberArray
        Integer[] numberArray=numberList.toArray(new Integer[20]);

        // Print the array using a for-each loop
        for(int number:numberArray) {
            System.out.print(number+" ");
        }
        System.out.println();

        // Copy the array to a new List evenNumbers
        List <Integer> evenNumbers=new ArrayList<>(Arrays.asList(numberArray));

        // Remove all odd numbers from evenNumbers.
        // evenNumbers.removeIf(integer -> integer % 2 != 0); - Easier solution
        it=evenNumbers.iterator();
        while(it.hasNext()) {
            if(it.next()%2!=0) {
                it.remove();
            }
        }

        // Print evenNumbers and verify that your program works correctly.
        Collections.sort(evenNumbers); // Sorting the "evenNumbers" array - EXTRA
        System.out.println(evenNumbers);

    }
}
