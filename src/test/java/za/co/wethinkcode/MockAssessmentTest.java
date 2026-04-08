package za.co.wethinkcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MockAssessmentTest {

    @Test
    void shouldCountUppercaseLetters() {
        assertEquals(2, MockAssessment.countUppercase("JaVa"));
    }

    @Test
    void shouldReturnZeroForNullString() {
        assertEquals(0, MockAssessment.countUppercase(null));
    }

    @Test
    void shouldReturnFizzForMultiplesOfThree() {
        assertEquals("Fizz", MockAssessment.fizzMini(9));
    }

    @Test
    void shouldReturnBuzzForMultiplesOfFive() {
        assertEquals("Buzz", MockAssessment.fizzMini(10));
    }

    @Test
    void shouldReturnFizzBuzzForMultiplesOfThreeAndFive() {
        assertEquals("FizzBuzz", MockAssessment.fizzMini(15));
    }

    @Test
    void shouldReturnNumberAsStringOtherwise() {
        assertEquals("7", MockAssessment.fizzMini(7));
    }

    @Test
    void shouldSumArrayValues() {
        assertEquals(10, MockAssessment.sumArray(new int[]{1, 2, 3, 4}));
    }

    @Test
    void shouldReturnZeroForNullArray() {
        assertEquals(0, MockAssessment.sumArray(null));
    }

    @Test
    void shouldBuildAccountSummary() {
        BankAccount account = new BankAccount("Thando", 250.5);
        assertEquals("Thando has R250.50", MockAssessment.getBankAccountSummary(account));
    }

    @Test
    void shouldHandleNullAccount() {
        assertEquals("No account", MockAssessment.getBankAccountSummary(null));
    }
}
