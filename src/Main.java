/**
*****************************************************************************************************
* By writing your name in the space provided below, you are honouring the CIS academic honesty pledge 
* “I have neither given nor received unauthorized aid on this piece of work.”
* NAME: Quentin
*****************************************************************************************************
*/

public class Main {

    public static void main(String[] args) {

    }

    // 1. add
    public static int add(int num1, int num2) {
        return (num1 + num2);
    }
    // 2. add
    public static int add(int num1, int num2, int num3, int num4) {
        return add((add(num1, num2)), (add( num3, num4)));
    }
    // 3. morningGreeting
    public static String morningGreeting(String name) {
        return ("早上好, " + name + "!");
    }
    // 4. afternoonGreeting
    public static String afternoonGreeting(String name) {
        return ("下午好, " + name + "!");
    }
    // 5. triple
    public static String triple(String s1) {
        String triple = s1+s1+s1;
        System.out.println(triple);
        return triple;
        }
    // 6. half
    public static double half(int number){
        return (double) number/2;
        }
    // 7. roundPositiveValueToNearestInteger
    public static int roundPositiveValueToNearestInteger(double n){
        return (int) (n+0.5);
        }
    // 8. roundNegativeValueToNearestInteger
    public static int roundNegativeValueToNearestInteger (double n){
        return (int) (n-0.5);
        }
}
