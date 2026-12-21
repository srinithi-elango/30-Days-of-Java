interface Payment{
    void modeOfPayment();
    void displayMessage();
}
class UPI implements Payment{
    @Override
    public void modeOfPayment(){
        System.out.println("UPI payment");
    }
    @Override
    public void displayMessage(){
        System.out.println("Payment done by UPI");
    }
}
class Credit implements Payment{

    @Override
    public void modeOfPayment() {
        System.out.println("Credit card payment");
    }

    @Override
    public void displayMessage() {
        System.out.println("Payment  done by credit card");
    }

}
class Debit implements Payment{

    @Override
    public void modeOfPayment() {
        System.out.println("Debit card payment");
    }

    @Override
    public void displayMessage() {
        System.out.println("Payment  done by debit card");
    }

}



class Abstraction2{
    public static void main(String [] args){
        UPI upi = new UPI();
        upi.modeOfPayment();
        upi.displayMessage();
        Debit d1 = new Debit();
        d1.modeOfPayment();
        d1.displayMessage();
        Credit c1 = new Credit();
        c1.modeOfPayment();
        c1.displayMessage();

    }
}