package Pay;

public class CreditCard implements PaymentMethod {
    private int balance = 0;
    private final String cardNumber;

    public CreditCard(String cardNumber, int balance) {
        this.cardNumber = cardNumber;
        this.balance = balance;
    }

    @Override
    public void pay(int payAmount) {
        if (balance >= payAmount) {
            System.out.println("신용카드(" + cardNumber +")로 " + payAmount + "원 결제");
            balance -= payAmount;
        }else{
            System.out.println("잔액 부족");
        }
    }

    @Override
    public void refund(int payAmount) {
        System.out.println("신용카드(" + cardNumber +")로 " + payAmount + "원 환불");
        balance += payAmount;
    }

    @Override
    public int getBalance() {
        return balance;
    }


}
