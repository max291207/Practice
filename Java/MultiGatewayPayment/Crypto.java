class Crypto extends PaymentMode{

    Crypto(int amount, String paymentID){
        super(amount, paymentID);
    }

    @Override
    public String toString(){
        return (amount + 150) + "Transfered. Flat 150rs Transaction Fee.";
    }
}