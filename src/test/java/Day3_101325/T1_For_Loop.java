package Day3_101325;

import java.util.ArrayList;

public class T1_For_Loop {
    public static void main(String[] args) {

        //create an ArrayList of cities
        ArrayList<String>cities = new ArrayList<>();
        cities.add("Brooklyn");
        cities.add("Queens");
        cities.add("Manhattan");
        cities.add("Bronx");
        cities.add("Staten Island");

        //iterate through the entire list of cities and print out eah one
        for (int i=0; i < cities.size(); i++){
            System.out.println(" City is " + cities.get(i));

        } // end of loop
    }// end of main
}// end of class
