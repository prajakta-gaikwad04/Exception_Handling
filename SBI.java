package com.tka.jan21;

public class SBI extends Gpay {

    @Override
    void paynow(int balance) throws BalanceLowException {

        if (balance < 1000) {
            throw new BalanceLowException("Balance is less than 1000");
        } else {
            System.out.println("Payment successful via SBI");
        }
    }
}
