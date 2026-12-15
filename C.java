/* /*
 * /* /* public class C {
 * public static void main(String[] args) {
 * String str = "hello";
 * str = str + " Java";
 * System.out.println(str);
 * 
 * String s = "hello";
 * s.toUpperCase();
 * System.out.println(s);
 * s = s.toUpperCase();
 * System.out.println(s);
 * 
 * }
 * 
 * }
 */

/*
 * public class C{
 * public static void main(String[] args){
 * String s1="java";
 * String s2="java";
 * System.out.println(s1==s2);
 * System.out.println(s1.equals(s2));
 * 
 * }
 * }
 */

/*
 * public class C {
 * public static void main(String[] args) {
 * StringBuilder s = new StringBuilder("hello");
 * s.append(" java");
 * System.out.println(s);
 * }
 * }
 */

/* class C {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Hello");
        s.append("java");
        System.out.println("StringBuffer:" + s);
    }
} */

/* import java.util.Scanner;
class C{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        while(true){
            System.out.println("Insert positive integers");
            int number=Integer.valueOf(scanner.nextLine());
            if(number<0){
                System.out.println("Unfit number! Try again");
                continue;
            }
            System.out.println("Your input was: "+number);
        }
    }
} */

/* import java.util.Scanner;
class C{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        while(true)
        {
            System.out.println("Enter a number: ");
            int number=Integer.valueOf(scanner.nextLine());

            if(number<0){
                System.out.println("Unfit number! Try again");
                continue;
            }
            if(number==0){
                break;

            }
            System.out.println(number*number);
        }
        System.out.println("Program terminated");

    }
} */

/* import java.util.Scanner;

class C {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            int number = Integer.valueOf(scanner.nextLine());

            if (number == 0) {
                break;
            } else if (number < 0) {
                System.out.println("Unfit number! Try again");
                continue;
            }

            System.out.println(number * number);
        }

        scanner.close();
    }
} */
/* import java.util.Scanner;

class C {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int ones = 0;
        while (true) {
            System.out.println("Give a number (end with 0): ");
            int number = Integer.valueOf(scanner.nextLine());
            if (number == 0) {
                break;
            }
            if (number == 1) {
                ones = ones + 1;
            }

        }
        System.out.println("Number of ones entered: " + ones);
    }
} */

/*     import java.util.Scanner;
    class C {
        public static void main(String[] args){
            Scanner scanner=new Scanner(System.in);
            int count=0;
            while(true){
                System.out.println("Give a number: ");
                int number=Integer.valueOf(scanner.nextLine());
                if(number==0){
                    break;
                }
                count=count+1;

        }
        System.out.println("Number of numbers: "+count);
        scanner.close();
    }
    
} */

/* import java.util.Scanner;

class C {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0;
        while (true) {
            System.out.println("Give a number:");
            int number = Integer.valueOf(scanner.nextLine());
            if (number == 0) {
                break;
            }
            if (number < 0) {
                count = count + 1;
            }
        }
        System.out.println("Number of negative numbers: " + count);
        scanner.close();
    }
}
 */

import java.util.Scanner;

class C {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int numberOfPositives = 0;
        int numberOfNegatives = 0;
        int sumOfPositives = 0;
        int sumOfNegatives = 0;
        while (true) {
            System.out.println("Give a number(0 to stop): ");
            int number = Integer.valueOf(reader.nextLine());
            if (number == 0) {
                break;
            }
            if (number > 0) {
                numberOfPositives++;
                sumOfPositives += number;
            } else {
                numberOfNegatives++;
                sumOfNegatives += number;
            }
        }
        System.out.println("Number of positive numbers: " + numberOfPositives);
        System.out.println("Number of negative numbers: " + numberOfNegatives);
        if (numberOfPositives + numberOfNegatives > 0) {
            double percentageOfPositives = 100.0 * numberOfPositives / (numberOfPositives + numberOfNegatives);
            System.out.println("Percentage of positive numbers: " + percentageOfPositives);
        }
        if (numberOfPositives > 0) {
            double positiveAverage = (double) sumOfPositives / numberOfPositives;
            System.out.println("Average of positive numbers: " + positiveAverage);
        }
        if (numberOfNegatives > 0) {
            double negativeAverage = (double) sumOfNegatives / numberOfNegatives;
            System.out.println("Average of negative numbers: " + negativeAverage);
        }
        reader.close();

    }
}