
/* import java.util.Scanner;
public class Lasagna{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("What is your favourite color? ");
        String message=sc.nextLine();
        System.out.println(message);
        System.out.println(message);
    }
} */

/* import java.util.Scanner;

public class Lasagna {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("What is your name?");
        String msg = sc.nextLine();
        System.out.println("Hello " + msg);

    }
} */

/* import java.util.Scanner;

public class Lasagna {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("In which city do you live in?");
        String msg = sc.nextLine();
        System.out.println("I live in " + msg);
    }
}
 */

import java.util.Scanner;

public class Lasagna {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("What is your name? ");
        String name = sc.nextLine();
        
        System.out.println("What is your age? ");
        int age = sc.nextInt();
        sc.nextLine();
        
        System.out.println("Which city do you live in? ");
        String city = sc.nextLine();
        
        System.out.println("My name is " + name);
        System.out.println("I am " + age + " years old");
        System.out.println("I Live in " + city);

    }

}