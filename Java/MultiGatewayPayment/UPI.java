class UPI extends PaymentMode implements Refundable{

    UPI(int amount, String paymentID){
        super(amount, paymentID);
        this.name = "UPI";
        this.transactionFee = 0;
    }
    @Override
    public String toString(){
        return amount + " Transferred. Rs. 0 Transaction Fee.";
    }

    public String requestRefund(){
        return amount + "Refunded. 100% money Refunded.";
    }
}