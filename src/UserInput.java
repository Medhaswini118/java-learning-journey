import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);            // standard input fromkeyboard
        System.out.print("Enter your name : ");       //take input from user
        String name = sc.nextLine();                    //read input


        System.out.print("enter your age : ");
        int age = sc.nextInt();

        /* we cannot add nextLine() after nextInt().
first we have to clear the scanner class by adding nextLine() after nextInt().
nextInt() reads only the number, whereas nextLine() reads the entire line, including spaces.
So, we use an extra nextLine() after nextInt() to consume the leftover Enter key.*/

        sc.nextLine();

        System.out.print("Are you a student (True/False) : ");
        boolean isStudent = sc.nextBoolean();

        sc.nextLine();

        System.out.print("Enter your fav color : ");
        String color = sc.nextLine();

        System.out.print("What's your favourite dessert ? ");
        String dessert = sc.next();                      //next() doesn't read the whitespaces


        System.out.println("Hello, " + name);           //print the result with input
        System.out.println("Your age is "+ age );
        if(isStudent){
            System.out.println("You are a student!");

        }else{
            System.out.println("You are not a student!");
        }
        System.out.println("Your fav color is "+ color);
        System.out.println("fav dessert : "+ dessert);

        sc.close();
    }
}
