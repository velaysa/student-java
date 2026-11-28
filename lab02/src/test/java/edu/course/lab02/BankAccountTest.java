package edu.course.lab02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void successfulWithdrawal() {
        BankAccount account = new BankAccount(1000);
        account.withdraw(300);
        assertEquals(700, account.getBalance());
    }

    @Test
    void insufficientBalance() {
        BankAccount account = new BankAccount(1000);

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(1500));

        assertEquals(1000, account.getBalance());
    }

    @Test
    void successfulDeposit() {
        BankAccount account = new BankAccount(1000);
        account.deposit(500);
        assertEquals(1500, account.getBalance());
    }

    @Test
    void negativeInitialBalance() {
        assertThrows(IllegalArgumentException.class,
                () -> new BankAccount(-100));
    }

    @Test
    void invalidDeposit() {
        BankAccount account = new BankAccount(1000);

        assertThrows(IllegalArgumentException.class,
                () -> account.deposit(0));

        assertThrows(IllegalArgumentException.class,
                () -> account.deposit(-100));
    }

    @Test
    void invalidWithdrawal() {
        BankAccount account = new BankAccount(1000);

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(0));

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(-100));
    }

    @Test
    void balanceOverflow() {
        BankAccount account = new BankAccount(Integer.MAX_VALUE);

        assertThrows(IllegalArgumentException.class,
                () -> account.deposit(1));

        assertEquals(Integer.MAX_VALUE, account.getBalance());
    }
}
