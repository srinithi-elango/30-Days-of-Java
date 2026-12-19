class Employee{
    int id;
    String name;
    float salary;

    void display(){
        System.out.println("Id : "+id);
        System.out.println("Name : "+name);
        System.out.println("Salary : "+salary);
    }
}
class SDE extends Employee{
    
}
class Sales extends Employee{

}
class Marketing extends Employee{

}


public class Inheritance {
    public static void main(String[] args) {
        // Employee e1=new Employee();
        // e1.id=01;
        // e1.name="Srinithi";
        // e1.salary=20000.00f;
        // e1.display();
        SDE e1=new SDE();
        e1.id=01;
        e1.name="Srinithi";
        e1.salary=20000.00f;
        e1.display();
        
    }
    
}
