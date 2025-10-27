import java.util.Scanner;

public class LoanEligibilityChecker {

    public static String[] checkEligibility(String name, int age, double income, int creditScore, double existingDebt, double loanAmount) {
        double minIncome = 20000.0;
        int minCreditScore = 650;
        double maxDebtRatio = 0.4;

        if (age < 18)
            return new String[]{"Not Eligible", "Applicant must be at least 18 years old"};

        if (income < minIncome)
            return new String[]{"Not Eligible", "Income below minimum threshold"};

        if (creditScore < minCreditScore)
            return new String[]{"Not Eligible", "Credit score too low"};

        if ((existingDebt / income) >= maxDebtRatio)
            return new String[]{"Not Eligible", "Debt-to-income ratio too high"};

        return new String[]{"Eligible", "Meets all eligibility criteria"};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("----- Loan Eligibility Checker -----");

        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Monthly Income (in INR): ");
        double income = sc.nextDouble();

        System.out.print("Enter Credit Score: ");
        int creditScore = sc.nextInt();

        System.out.print("Enter Existing Debt (in INR): ");
        double existingDebt = sc.nextDouble();

        System.out.print("Enter Requested Loan Amount (in INR): ");
        double loanAmount = sc.nextDouble();
