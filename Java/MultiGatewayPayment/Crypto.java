class Crypto extends PaymentMode{

    Crypto(int amount, String paymentID){
        super(amount, paymentID);
        this.name = "Crypto";
        transactionFee = 150;
    }

    @Override
    public String toString(){
        return (amount + 150) + "Transfered. Flat 150rs Transaction Fee.";
    }
}