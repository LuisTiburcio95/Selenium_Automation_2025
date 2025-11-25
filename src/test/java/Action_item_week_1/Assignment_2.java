package Action_item_week_1;

import java.util.ArrayList;

public class Assignment_2 {
    public static void main(String[] args) {

        //create ArrayList with 3 regions
        ArrayList <String> region = new ArrayList<>();
        region.add("Northwest");
        region.add("Midwest");
        region.add("Southwest");

        //pint out the first and last value from region list
        System.out.println(" The first value is " + region.get(0) + " the last value is " + region.get(2));

        //create ArrayList with 3 values for areaCode
        ArrayList <Integer> areaCode = new ArrayList<>();
        areaCode.add(212);
        areaCode.add(217);
        areaCode.add(480);

        //print out the second and the third value from areaCode list
        System.out.println(" The second value is " + areaCode.get(1) + " and the third value is " + areaCode.get(2));

        //print out the size of region list
        System.out.println(" The size of region is " + region.size());

    }// end of main
}// end of class

