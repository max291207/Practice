abstract class PaymentMode{

    int amount;
    String paymentID;
    String name;
    double transactionFee;

    PaymentMode(int amount, String paymentID){
        this.amount = amount;
        this.paymentID = paymentID;
    }

    @Override
    public String toString(){
        return "Transfered Rs." + (amount+transactionFee) +" through "+name+" Sucessfully." 
        + "\nTransactionID: " +paymentID+ "\n";
    }
}