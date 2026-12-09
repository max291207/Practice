public class Main{
    public static void main(String[] args){

        PaymentMode[] paymentmodes = { 
            new CreditCard(500, "001"),
            new UPI(1000, "002"),
            new Crypto(1500, "003")    
        };

        for(PaymentMode mode : paymentmodes){
            System.out.println(mode);
        }
        System.out.println();

        for (PaymentMode mode : paymentmodes){
            if(mode instanceof Refundable refundableMode){ 
                //refundableMode is a object made of Refundable type with the same data as mode
                //you can also do "Refundable refundableMode = (Refundable)mode"  instead of mentioning
                System.out.println(refundableMode.requestRefund());
            }
            else{
                System.out.println("Cannot refund with " + mode.name + " transactions.");
            }
        }
    }
}