package interfaceclass;

public class CreditCardPayment implements PaymentMethod {
    private String cardNumber;

    CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    CreditCardPayment(){
        cardNumber = "1234";
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    // annotation to say this method adds logic or overwrites another one
    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount + " of eur with card " + cardNumber);
    }
}
