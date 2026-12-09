abstract class PaymentMode{

    int amount;
    String paymentID;

    PaymentMode(int amount, String paymentID){
        this.amount = amount;
        this.paymentID = paymentID;
    }

    @Override
    public abstract String toString();
}