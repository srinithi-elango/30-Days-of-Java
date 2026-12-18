
class Method{
    static void student()
    {
        System.out.println("\n\nMETHOD WITHOUT PARAMETERS AND WITHOUT NO RETURN TYPE");
        String name="srinithi";
        String department="aids";
        String college="kangeyam institue of technology";
        System.out.println("\nSTUDENT DETAILS\n");
        System.out.println("\nname: "+name+"\ndepartment: "+department+"\ncollege: "+college);


    }
    static void employee(int a,String b,String c,float d){
        System.out.println("\n\nMETHOD PARAMETERS AND WITHOUT NO RETURN TYPE");
        System.out.println("\nEMPLOYEE DETAILS\n");
        System.out.println("Employee id: "+a);
        System.out.println("Employee name: "+b);
        System.out.println("Designation: "+c);
        System.out.println("Salary: "+d);


    }
    static float bill(){
        System.out.println("\n\nMETHOD NO PARAMETERS AND WITH RETURN TYPE");
        float units=150;
        double cost=5.50;
        return (float) (units*cost);
    }
    static float discount(int original,double discount_percent){
        System.out.println("\n\nMETHOD PARAMETERS AND WITH RETURN TYPE");
        float dis = (float) (original*discount_percent);
        return original-dis;
        
    }

    public static void main(String[] args) {
        student();
        employee(101, "arun", "software developer" , 25000);
        System.out.println("Electricity bill: "+bill());
        System.out.println("Final price: "+discount(2000, 15.0));


    }
}