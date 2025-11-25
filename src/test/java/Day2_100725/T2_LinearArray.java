package Day2_100725;

public class T2_LinearArray {
    public static void main(String[] args) {


    //Declare String Linear Array of Countries
        String[] countries = new String[]{"USA","Canada", "China"};

        //Declare integer Linear Array of random numbers
        int[] numbers = new int[]{22,33,50};

        //print out canada and china from countries array //Array always start from 0
        System.out.println("The country is " + countries[1] + " and last country is " + countries[2]);

        //Print out the first and the last integer from the numbers array
        System.out.println("The first is " + numbers[0] + " The last number is " + numbers[2]);

    }//end of main

}// end of class
