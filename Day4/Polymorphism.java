// two type of polymorphism    i) method overloading   ii)method overriding 
class Student{
    int id;
    String name;
    String dept;
    float fees;

    void display(){
        System.out.println("Student details");
    }
    void display(int id,String name,String dept,float fees){
        this.id=id;
        this.name=name;
        this.dept=dept;
        this.fees=fees;

        System.out.println("Id : "+id+"\nName : "+name+"\nDepartment : "+dept+"\nFees amount : "+fees);
    }
    
}



public class Polymorphism {
    public static void main(String [] args){
        Student s1= new Student();
        s1.display();
        s1.display(1,"anu","IT",345678.0987f);
        

    }
    
}
