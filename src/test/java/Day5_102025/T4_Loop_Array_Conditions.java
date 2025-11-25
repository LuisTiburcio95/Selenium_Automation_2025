package Day5_102025;

public class T4_Loop_Array_Conditions {
    public static void main(String[] args) {

        // create a linear Array of fruits
        String[] fruits = new String[]{"Grape","Orange","Banana","Apple"};

        //loop through entire linear Array but print only when the fruit is grape or apple
        for(int i = 0; i < fruits.length; i++){

            if(fruits[i] == "Grape"){
                System.out.println("Fruit is " + fruits[i]);

            }// end of if

            else if(fruits[i] == "Apple"){
                System.out.println("Fruit is " + fruits[i]);

            }// end of else if
        } // end of loop
    }// end of main
}// end of class
