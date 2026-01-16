package Pay;

public class NaverPay implements PaymentMethod {
    private int balance = 0;
    private final String userId;

    public NaverPay(String userId, int balance){
        this.userId = userId;
        this.balance = balance;
    }

    @Override
    public void pay(int payAmount) {
        if (balance >= payAmount) {
            System.out.println("네이버페이(" + userId +")로 " + payAmount + "원 결제");
            balance -= payAmount;
        }else{
            System.out.println("잔액 부족");
        }
    }

    @Override
    public void refund(int payAmount) {
        System.out.println("네이버페이(" + userId +")로 " + payAmount + "원 환불");
        balance += payAmount;
    }

    @Override
        public int getBalance() {
        return balance;
    }

}
