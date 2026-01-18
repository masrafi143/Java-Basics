import java.util.Arrays;
import java.util.Scanner;

public class JavaBasics {
    public static int Add(int a, int b){
        return a+b;
    }
    public static void main() {
        String name = "Mohammad Masrafi";
        System.out.println(name.charAt(0));
        String name2 = name.replace('r', 'R');
        String name3 = name.substring(9,16);
        System.out.println(name);
        System.out.println(name2);
        System.out.println(name3);

        int [] marks1 = {10, 20, 30};
        int[] marks = new int[3];
        marks[0]=15;
        marks[1]=10;
        marks[2]=20;
        System.out.println("Before sort: ");
        for(int i=0; i<3; i++){
            System.out.println(marks[i]);
        }
        System.out.println("After sort: ");
        //sorting
        Arrays.sort(marks);
        for(int i=0; i<3; i++){
            System.out.println(marks[i]);
        }

        //type casting
        double price = 100.100;
        double fPrice = price + 10;  //implicit casting
        System.out.println("double final price: " + fPrice);

        int p = 10;
        int fp = p + (int)10.10;  //explicit casting
        System.out.println("int final price: "+fp);

        final float PI = 3.1416F; //final-> const

        //operators
        /*
         * Arithmatic(+, -, *, /),
         * Assignment(=),
         * Logical(&&, ||),
         * Comparision(>, <, ==)
         * Unary (++, --)
         * */


        //math-class
        System.out.println("Max: " + Math.max(5,6));
        System.out.println("Min: " + Math.min(5,6));
        System.out.println("Random: " + (int)(Math.random()*100));

        //taking input
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name: ");
        //String namee = sc.next();  //one word
        String namee2 = sc.nextLine(); //multiple word
        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("Enter your cgpa: ");
        float cgpa = sc.nextFloat();

        System.out.println("Your name: " + name);
        System.out.println("Your age: " + age);
        System.out.println("Your cgpa: " + cgpa);


        //Comparison Operators
        System.out.println("Enter your age to check eligibility of vote: ");
        int age1= sc.nextInt();
        if(age1>18){
            System.out.println("Can vote");
        } else {
            System.out.println("Cant vote");
        }

        //logical-operator
        boolean isAdult = true;
        if(age>18 && age1>25){
            System.out.println("Adult and can vote");
        } else{
            System.out.println("Not adult and cant vote");
        }

        //Loops
        int i=1;
        while(i<=3){
            System.out.println("while loop " + i);
            i++;
        }
        int j=1;
        do{
            System.out.println("do while loop "+ j);
            j++;
        } while(j<=3);

        //try-catch exception handling
        int[] mark1 = {98, 97, 95};
        try{
            System.out.println(mark1[5]);
        } catch (Exception exception){
            //do something after catching
        }
        System.out.println("after try-catch");

        //function/methods
        System.out.println("add function: " + Add(5,10));
    }
}
