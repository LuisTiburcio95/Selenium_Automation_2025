package Day5_102025;

public class T3_Multiple_Conditions {
    public static void main(String[] args) {

    //Declare three integer variables
    int a = 30;
    int b = 20;
    int c = 10;

    //Using multiple conditions verify when a+b is grater than c or equal to c
    if(a + b > c) {
        System.out.println("A + B is greater than C");
    } else if(a + b < c) {
        System.out.println("A + B is less than C");
    } else {
        System.out.println("A + B is equal to C");

    }// end of else
    }// end of main
}// end of class
