package interfaceclass;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        /*interfaces.CreditCardPayment cardPayment = new interfaces.CreditCardPayment("42424242");
        interfaces.MobileWalletPayment mobilePayment = new interfaces.MobileWalletPayment("Android");

        System.out.println("-----Paying with my card payment-------");
        cardPayment.pay(12);
        System.out.println("-----Paying with my card payment-------");
        mobilePayment.pay(452);*/

        System.out.println("-----Paying with my card payment-------");
        ArrayList<CreditCardPayment> cardPayments = new ArrayList<>();
        cardPayments.add(new CreditCardPayment("42424242"));

        for (CreditCardPayment cardPayment : cardPayments){
            cardPayment.pay(12);
        }

        System.out.println("-----Paying with my card payment-------");
        ArrayList<MobileWalletPayment> mobilePayments = new ArrayList<>();
        mobilePayments.add(new MobileWalletPayment("Android"));

        for (MobileWalletPayment mobilePayment : mobilePayments){
            mobilePayment.pay(12);
        }

        System.out.println("------Paying using my paymentMethod array list-------");
        // FLEXIBILITY
        // polymorphism --> I can fill my arrayList of PaymentMethods with any class than impl. this interface
        ArrayList<PaymentMethod> methods = new ArrayList<>();
        methods.add(new CreditCardPayment("123456789"));
        methods.add(new MobileWalletPayment("iPhone"));

        for (PaymentMethod method : methods){
            method.pay(13.13);
        }
    }
}
