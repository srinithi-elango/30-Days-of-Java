 class Employee{
        int id;
        String name;
        String dept;
        double salary;
        int age;

        public Employee() {
            System.out.println("Constructor created");
        }

        // Employee(int i,String s){
        //     id=i;
        //     name=s;

        // }
         Employee(int id,String name,String dept, double salary, int age){
            this.id=id;
            this.name=name;
            this.age=age;
            this.dept=dept;
            this.salary=salary;

        }
        void display(){
            System.out.println("Name : "+name);
            System.out.println("Id : "+id);
            System.out.println("Age : "+age);
            System.out.println("Department : "+dept);
            System.out.println("Salary : "+salary);

        }

        
    }

public class Constructor {
   

    public static void main(String[] args) {
        
        Employee e1=new Employee();
        Employee e2=new Employee(1, "anu","electrical",20000000.3986768,45);
    
        
        e2.display();
        
        
    }
    
}
