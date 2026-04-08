package za.co.wethinkcode;

public class MockAssessment {

    // ============================
    // TODO: Question 1
    // ============================
    public static int countUppercase(String word) {
        if (word == null) {
            return 0;
        }

        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            // TODO: count uppercase letters only
            if (Character.isLowerCase(c)) {
                count++;
            }
        }
        return count;
    }

    // ============================
    // TODO: Question 2
    // ============================
    public static String fizzMini(int n) {
        // TODO: fix the logic order and conditions
        if (n % 3 == 0) {
            return "Fizz";
        } else if (n % 5 == 0) {
            return "Buzz";
        } else if (n % 3 == 0 && n % 5 == 0) {
            return "FizzBuzz";
        }
        return String.valueOf(n);
    }

    // ============================
    // TODO: Question 3
    // ============================
    public static int sumArray(int[] numbers) {
        if (numbers == null) {
            return 0;
        }

        int total = 0;
        // TODO: fix this loop so it sums every number in the array
        for (int i = 0; i < numbers.length - 1; i++) {
            total += numbers[i];
        }
        return total;
    }

    // ============================
    // TODO: Question 4
    // ============================
    public static String getBankAccountSummary(BankAccount account) {
        if (account == null) {
            return "No account";
        }
        // TODO: format exactly as "Name has R250.50"
        return account.getOwnerName() + " has " + account.getBalance();
    }
}
