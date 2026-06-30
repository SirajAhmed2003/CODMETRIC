import java.util.Scanner;
public class Calculator{
    public static void main(String arhs[]) {
        Scanner ob = new Scanner(System.in);
        int a, b, num;

        do {
            System.out.println("Calculator");
            System.out.println("1.Addition");
            System.out.println("2.Subtraction");
            System.out.println("3.Multiplication");
            System.out.println("4.Division");
            System.out.println("0.Exit");

            System.out.println("Select Number");
            num = ob.nextInt();
            switch (num) {
                case 1: {
                    System.out.println("Addition");
                    System.out.println("Enter value 1");
                    a = ob.nextInt();
                    System.out.println("Enter value 2");
                    b = ob.nextInt();
                    System.out.println("Addition is " + (a + b));
                    break;
                }
                case 2: {
                    System.out.println("Subtraction");
                    System.out.println("Enter value 1");
                    a = ob.nextInt();
                    System.out.println("Enter value 2");
                    b = ob.nextInt();
                    System.out.println("Subtraction is " + (a - b));
                    break;
                }
                case 3: {
                    System.out.println("Multiply");
                    System.out.println("Enter value 1");
                    a = ob.nextInt();
                    System.out.println("Enter value 2");
                    b = ob.nextInt();
                    System.out.println("Multiply is " + a * b);
                    break;
                }
                case 4: {
                    System.out.println("Division");
                    System.out.println("Enter value 1");
                    a = ob.nextInt();
                    System.out.println("Enter value 2");
                    b = ob.nextInt();
                    if (b == 0) {
                        System.out.println("Zero can't divide");
                    } else {
                        System.out.println("Division is " + a / b);
                    }
                    break;
                }
                default: {
                    System.out.println("This number can't be exits");
                }
            }
        } while (num != 0);
        System.out.println("Exits");
    }
}