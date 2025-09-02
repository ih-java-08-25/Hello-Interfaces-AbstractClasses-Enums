package interfaceclass;

public class MobileWalletPayment implements PaymentMethod {
    private String phoneModel;

    MobileWalletPayment(String phoneModel) {
        this.phoneModel = phoneModel;
    }

    public String getPhoneModel() {
        return phoneModel;
    }

    public void setPhoneModel(String phoneModel) {
        this.phoneModel = phoneModel;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount + " of eur with phone model " + phoneModel);
    }
}
