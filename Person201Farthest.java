/*
Author: Evie Harrison
Person201Farthest loops through the people in the person201[] 
to find the distance between them. If the distance is greater 
than the value of max, that value is stored in max and the 
people are stored in person a and person b. This continues to 
loop through the array, finding the people with the maximum distance 
between them
 */

public class Person201Farthest {
    public static void main(String[] args) throws Exception {
        String file = "data/foodlarge.txt";
        double max = 0;
        Person201 a = null;
        Person201 b = null;
        // TODO: finish this method
        Person201[] people = Person201Utilities.readFile(file);
        // For loop that goes through the people array
        for (int i = 0; i < people.length; i++) {
            for (int j = i + 1; j < people.length; j++) {
                Person201 p1 = people[i];
                Person201 p2 = people[j];
                // Distance between p1 and p2 using Person201Utilities
                double d = Person201Utilities.distance(p1, p2);
                // Checks if d is greater than max, if so, stores that value in max
                if (d > max) {
                    max = d;
                    a = p1;
                    b = p2;
                }
            }
        }

        System.out.printf("farthest distance is %3.2f between %s and %s\n", max, a.name(), b.name());
    }

}
