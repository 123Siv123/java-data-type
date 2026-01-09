import java.util.*;

interface hi {
    void hello();
}

public class Main implements hi {

    public void hello() {
        System.out.println("helloooo");
    }

    public static void main(String[] args) {

        System.out.println("Enter two value");
        Scanner scan = new Scanner(System.in);

        int a = scan.nextInt();
        int b = scan.nextInt();

        String str = "Hello";
        int[] arr = {1, 2, 3};

        System.out.println("a=" + a);
        System.out.println("b=" + b);
        System.out.println(str);
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);

        Main inter = new Main();
        inter.hello();
    }
}
