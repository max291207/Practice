INCOMPLETE FEATURES: add TRANSACTION ID and PAYMENT MODE to output 


LEARNINGS: checking if object is interface type(instanceof) and type-casting objects



for (PaymentMode mode : paymentmodes){
    if(mode instanceof Refundable refundableMode){ 
        System.out.println(refundableMode.requestRefund());
    }
}
    -refundableMode is a object made of Refundable type with the same data as mode
    -you can also do if(mode instanceof Refundable)
     but need to add "Refundable refundableMode = (Refundable)mode" type casting
        