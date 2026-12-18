public class EmployeeData {
    static class details{
        int id;
        String email;
        String name;
        String address;
        long phone;
        String dept;

        void print_details(){
            
            System.out.println("Employee details\n\n");
            System.out.println("Employee id : "+id);
            System.out.println("Email : "+email);
            System.out.println("Name : "+name);
            System.out.println("Address : "+address);
            System.out.println("Phone : "+phone);
            System.out.println("Department : "+dept);
        }
        void is_login(boolean a){
            if (a) 
                {
                     System.out.println(a);

                }
            else{
                 System.out.println(!a);
            }
            
           

        }
    }
    public static void main(String[] args) {
        
    }
}
