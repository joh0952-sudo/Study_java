package Pay;

public interface PaymentMethod {
    void pay(int amount);
    void refund(int amount);
    int getBalance();
}
