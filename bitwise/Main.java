import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
/*
------&------ | ------|------ | ------^------
F-----F-----F | F-----F-----F | F-----F-----F
F-----V-----F | F-----V-----V | F-----V-----V
V-----F-----F | V-----F-----V | V-----F-----V
V-----V-----V | V-----V-----V | V-----V-----F
*/
        Scanner sc = new Scanner(System.in);
        System.out.println("Type a number: ");

        int mask = 0b100000;
        int n = sc.nextInt();

        if ((n & mask) != 0) {
            System.out.println("6th bit is true!");
        } else {
            System.out.println("6th bit is false!");
        }
        sc.close();
    }
}