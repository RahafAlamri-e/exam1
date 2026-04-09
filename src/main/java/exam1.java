import java.util.Scanner;

public class exam1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Q1
        System.out.println("===Largest Number===");
        System.out.println("please enter first number: ");
        int num1 = input.nextInt();

        System.out.println("please enter second number: ");
        int num2 = input.nextInt();

        System.out.println("please enter third number: ");
        int num3 = input.nextInt();

        int largest = num1;
        if (num2 > largest){
            largest = num2;
        }
        if (num3 > largest){
            largest = num3;
        }

        System.out.println("the largest number is: " + largest);
        System.out.println("------------------------------");


        // Q2
        System.out.println("\n===Print letter at the given index===");
        System.out.println("Please Enter text: ");
        input.nextLine();
        String text = input.nextLine();

        System.out.println("Please enter index: ");
        int index = input.nextInt();

        while (index > text.length()-1) {
            System.out.println("Please enter number between 0 and " + (text.length()-1));
            index = input.nextInt();
        }

        System.out.println("The letter in the given index is: " + text.charAt(index));
        System.out.println("------------------------------");


        // Q3
        System.out.println("\n===Sum of all entered numbers===");
        int enteredNum;
        int sum = 0;
        do {
            System.out.println("Please enter the number or enter 0 to stop: ");
            enteredNum = input.nextInt();
            sum += enteredNum;
        } while (enteredNum != 0);

        System.out.println("The sum of all entered numbers is: " + sum);
        System.out.println("------------------------------");


        // Q4
        System.out.println("\n===Determine whether each number in array is positive or negative===");
        int[] arr = {10, -21, 30, 31, -25};

        for(int a: arr){
            if (a > 0){
                System.out.println(a + " is a positive number");
            } else {
                System.out.println(a + " is a negative number");
            }
        }
        System.out.println("------------------------------");


        // Q5
        System.out.println("\n===Find the shortest word in array===");
        String[] word = {"Tuwaiq", "Bootcamp", "Student", "JAVA"};

        int shortest = word[0].length();
        String lessWord = word[0];
        for (int i = 0; i < word.length; i++){
            if (word[i].length() < shortest) {
                shortest = word[i].length();
                lessWord = word[i];
            }
        }

        System.out.println("The shortest word is: " + lessWord);
        System.out.println("------------------------------");

    }
}
