import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        //1. number Squared
        System.out.print("Input number: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Incorrect input, try again: ");
            scanner.nextLine();
        }
        int number = scanner.nextInt();
        System.out.printf("1. The square of the number %d is equal to %d", number, numberSquared(number));
        scanner.nextLine();
        System.out.println("\n");


        //2. cylinder Volume
        System.out.print("Input the radius of the cylinder: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Incorrect input, try again: ");
            scanner.nextLine();
        }
        double radius = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Input the height of the cylinder: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Incorrect input, try again: ");
            scanner.nextLine();
        }
        double height = scanner.nextDouble();
        System.out.printf("2. The volume of the cylinder with radius %.2f and height %.2f is equal to %.2f",
                radius, height, cylinderVolume(radius, height));
        scanner.nextLine();
        System.out.println("\n");


        //3. sum of all elements
        int[] array = {10,20,30,40,50};
        System.out.println("3. Array of numbers: " + Arrays.toString(array));
        System.out.println("The sum of all numbers is " + sumAllElements(array));
        System.out.println("\n");


        //4. line reverse
        System.out.print("4. Input line: ");
        String line = scanner.nextLine();
        System.out.print("Line in reverse order: " + lineReverse(line));
        System.out.println("\n");


        //5. power of a number
        System.out.print("5. Input value a: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Incorrect input, try again: ");
            scanner.nextLine();
        }
        int a = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Input value b: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Incorrect input, try again: ");
            scanner.nextLine();
        }
        int b = scanner.nextInt();
        System.out.printf("Result %d^%d is %d", a, b, powerNumber(a, b));
        scanner.nextLine();
        System.out.println("\n");


        //6. Output lines a specified number of times
        System.out.print("6. Input an integer: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Incorrect input, try again: ");
            scanner.nextLine();
        }
        int count = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Input text string: ");
        String text = scanner.nextLine();
        outputLinesSpecifiedNumberOfTimes(count, text);
        scanner.close();
    }



    private static int numberSquared(int number) {
        return number * number;
    }

    private static double cylinderVolume(double radius, double height) {
        return 3.14 * radius * radius * height;
    }

    private static int sumAllElements(int[] array) {
        int sum = 0;
        for (int number : array){
            sum += number;
        }
        return sum;
    }

    private static String lineReverse(String line){
        //return new StringBuilder(line).reverse().toString();
        int lengthArr = line.length();
        char[] oldLine = line.toCharArray();
        String newLine = "";
        for (int i = lengthArr - 1; i >= 0; i--) {
            newLine += oldLine[i];
        }
        return newLine;
    }

    private static int powerNumber(int a, int b){
        int result = 1;
        for (int i = 0; i < b; i++) {
            result *= a;
        }
        return result;
    }

    private static void outputLinesSpecifiedNumberOfTimes(int count, String line){
        for (int i = 0; i < count; i++) {
            System.out.println(line);
        }
    }
}
