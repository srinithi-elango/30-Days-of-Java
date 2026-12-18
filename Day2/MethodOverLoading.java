/**
 * MethodOverLoading
 */
public class MethodOverLoading {
    
    static float generatebill(){
        float price=5;
        int quantity=3;
        System.out.println("printed inside function");
        System.out.println("Total :"+(price*quantity));
        return price*quantity;
    }
    static void generatebill(float tax){
        float price=5;
        int quantity=3;
        float sub_tot=price*quantity;
        float tax_amt=sub_tot*tax;
        float total= (price*quantity)+tax_amt;
        System.out.println("total after added tax: "+total);
        
    }


    public static void main(String[] args) {
        System.out.println("printed outside method :"+generatebill());
        generatebill(0.12f);

        
    }
}