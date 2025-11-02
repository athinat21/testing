package com.testing.fundamental.advanced;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class AccountTest {

    @Test
    public void whenValidTransfer_thenBalanceUpdatedCorrectly(){
        //given
        Account sender = new Account(1000.0, "123456789RRRR1234567891234", "Anna");
        Account recipient = new Account(500.0,"12345678cRRRR1234567891234", "Tom");

        //when
        boolean success = sender.transfer(recipient, 200.0);

        //then
        assertThat(success).isTrue();
        assertThat(sender.getBalance()).isEqualTo(800.00);
        assertThat(recipient.getBalance()).isEqualTo(700.00);
    }

    @Test
    public  void whenInvalidTransfer_amountGreaterThanBalance(){
        //given
        Account sender = new Account(1000.0, "123456789RRRR1234567891234", "Anna");
        Account recipient = new Account(500.0,"12345678cRRRR1234567891234", "Tom");

        //when
        boolean success = sender.transfer(recipient, 1200);

        //then
        assertThat(success).isFalse();
        assertThat(sender.getBalance()).isEqualTo(1000.0);
        assertThat(recipient.getBalance()).isEqualTo(500.0);

    }

    @Test
    public  void whenTransferFails_InvalidAccountNumber(){
        //given
        Account sender = new Account(1000.0, "123RRRR1234567891234", "Anna");
        Account recipient = new Account(500.0,"12345678cRRRR1234567891234", "Tom");

        boolean success = sender.transfer(recipient, 200.0);

        assertThat(success).isFalse();
    }
}
