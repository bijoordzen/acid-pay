import com.acidpay.payment.Payment;

public class HelloWorld {
 public static void main (String[] args){
    Payment payment = new Payment();
    String result = payment.process();
    System.out.println(result);
 }
}