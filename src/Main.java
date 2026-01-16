import Pay.CreditCard;
import Pay.KakaoPay;
import Pay.PaymentMethod;

public class Main {

    public static void main(String[] args) {
//        PaymentMethod card = new CreditCard("9999-1234");
//        card.pay(15000);
//        card.refund(5000);

        PaymentMethod kakao = new KakaoPay("user123", 100000);  // 초기 잔액 10만원
        kakao.pay(30000);      // 잔액: 70000
        kakao.pay(80000);      // "잔액 부족"
        kakao.refund(10000);   // 잔액: 80000
        System.out.println("잔액" + kakao.getBalance() + "원");  // 80000
    }
}
