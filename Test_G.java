package com.tka.jan21;

import java.util.Scanner;

class Test_G {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter amount:");
        int balance = sc.nextInt();

        Gpay obj = new SBI();   

        try {
            obj.paynow(balance);
        } catch (BalanceLowException e) {
            e.printStackTrace();
        }
    }
}
