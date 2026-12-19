package loan;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(ConsoleColors.BLUE + ConsoleColors.BOLD
                + "\n========================================"
                + "\n       SMART FINANCE - LOAN SYSTEM"
                + "\n========================================"
                + ConsoleColors.RESET);

        LoanOperations operations = new LoanOperations(sc);

        operations.start();

        sc.close();
    }
}