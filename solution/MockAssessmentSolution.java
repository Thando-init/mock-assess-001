package za.co.wethinkcode;

public class MockAssessmentSolution {

    public static int countUppercase(String word) {
        if (word == null) {
            return 0;
        }

        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (Character.isUpperCase(c)) {
                count++;
            }
        }
        return count;
    }

    public static String fizzMini(int n) {
        if (n % 3 == 0 && n % 5 == 0) {
            return "FizzBuzz";
        } else if (n % 3 == 0) {
            return "Fizz";
        } else if (n % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(n);
    }

    public static int sumArray(int[] numbers) {
        if (numbers == null) {
            return 0;
        }

        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    public static String getBankAccountSummary(BankAccount account) {
        if (account == null) {
            return "No account";
        }
        return account.getOwnerName() + " has R" + String.format("%.2f", account.getBalance());
    }
}
