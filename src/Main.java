import java.util.Scanner;

void main() {
    final int monthly = 12;

    Scanner scanner = new Scanner(System.in);

    double principal;
    double monthlyContribution;
    double annualRate;
    int years;

    IO.print("What is the principal amount?: ");
    principal = scanner.nextDouble();
    IO.print("what is your monthly payment?: ");
    monthlyContribution = scanner.nextDouble();
    IO.print("What is the annual rate?: ");
    annualRate = scanner.nextDouble();
    IO.print("How many years invested?: ");
    years = scanner.nextInt();

    double interest = principal * Math.pow((double) 1 + (annualRate / monthly), (double) monthly * years)
            + monthlyContribution * ((Math.pow((double) 1 + (annualRate / monthly), (double) monthly * years) - 1) / (annualRate / monthly));
    double totalInvested = principal + (years * monthly * monthlyContribution);
    double earnings = interest - totalInvested;

    System.out.printf("\nThe total amount after %d years is: € %.2f\n", years, interest);
    System.out.printf("The total amount invested is: € %.2f\n", totalInvested);
    System.out.printf("The total earned is: € %.2f\n", earnings);

    scanner.close();
}