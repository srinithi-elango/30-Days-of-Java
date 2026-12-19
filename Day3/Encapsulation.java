class student{
    private int id;
    private String name;
    private String email;
    private String password;

    public void setId(int id){
        this.id=id;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public void setPassword(String password){
        this.password=password;
    }
    public int getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public String getEmail(){
        return this.email;
    }
    public String getPassword(){
        return this.password;
    }
    

    void display(){
        System.out.println("Id : "+id);
        System.out.println("Name : "+name);
        System.out.println("Email : "+email);
        System.out.println("Password : "+password);
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        student s1=new student();
        s1.setId(01);
        s1.setEmail("srinithi18.dev@gmail.com");
        s1.setName("srinithi");
        s1.setPassword("9600950151");
        System.err.println(s1.getEmail());
        System.err.println(s1.getPassword());
        System.err.println(s1.getName());
        System.err.println(s1.getId());
        s1.display();
        
    }
}
