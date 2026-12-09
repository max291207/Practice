class CreditCard extends PaymentMode implements Refundable{
    double transactionFee;
    CreditCard(int amount, String paymentID){
        super(amount, paymentID);
        this.transactionFee = amount*(2.0/100); 
    }


    @Override
    public String toString(){
        return (amount + transactionFee) + "Transferred sucessfully. Transaction Fee : " + transactionFee;
    }

    public String requestRefund(){
        return (amount + transactionFee - 50) + "Refunded Sucessfully. Deducted flat 50rs.";
    }
}
