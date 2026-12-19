class Bank_account{
    private int accno;
    private String accholder;
    private int balance;

    public void setAccno(int accno){
        this.accno=accno;
    }
    public void setAccholder(String accholder){
        this.accholder=accholder;
    }
    public void setBalance(int balance){
        this.balance=balance;
    }
    public int getAccno(){
        return this.accno;
    }
    public String getAccholder(){
        return this.accholder;
    }
    public int getBalance(){
        return this.balance;
    }
    void deposit(int amount){
        balance+=amount;
        System.out.println("Your updated balance after deposit: "+balance);

    }
    void withdraw(int amount){
        if(balance>=amount){
            balance-=amount;
            System.out.println("Your updated balance after withdrawal : "+balance);

        }
        else{
            System.out.println("Insufficient balance to withdraw...");
        }
    }

}

public class Assignment2_bank {
    public static void main(String [] args){
        Bank_account b1=new Bank_account();
        b1.setAccno(1234567890);
        b1.setAccholder("Srinithi");
        b1.setBalance(3000);
        System.out.println("Account number : "+b1.getAccno());
        System.out.println("Acount holder : "+b1.getAccholder());
        System.out.println("Balance : "+b1.getBalance());
        b1.deposit(2000);
        b1.withdraw(80000);

    }
    
}
