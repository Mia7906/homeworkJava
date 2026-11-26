import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest {

    private Account acc;

    @BeforeEach
    void setUp() {
        acc = new Account(100);
    }

    @Test
    void deposit_increasesBalance() {
        acc.deposit(50);
        assertEquals(150, acc.balance());
    }

    @Test
    void withdraw_reducesBalance() {
        acc.withdraw(30);
        assertEquals(70, acc.balance());
    }

    @Test
    void withdraw_moreThanBalance_throws() {
        assertThrows(IllegalStateException.class,
                () -> acc.withdraw(500));
    }

    @Test
    void deposit_zero_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> acc.deposit(0));
    }

    @Test
    void withdraw_negativeAmount_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> acc.withdraw(-10));
    }

    @Test
    void withdraw_entireBalance() {
        acc.withdraw(100);
        assertEquals(0, acc.balance());
    }



}