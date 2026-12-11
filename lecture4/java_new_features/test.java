package java_new;
package java_new_features;

import java.util.*;
import java.util.function.Predicate;

public class q2 {
    public static void main(String[] args) {

        Predicate<Collection<?>> p = c -> c.isEmpty();

        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = Arrays.asList(1, 2, 3);

        System.out.println(p.test(list1)); // true
        System.out.println(p.test(list2)); // false
    }
}















write a simple java program to display the message "hello" on the console 
also use all major eclipse sequneces incliding newline tab backslash double qoute single quote
carriage returns the program should demonstrate the basic structure 
of a java application incliding the main method and syso function for output