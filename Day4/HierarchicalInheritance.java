class Programmer{
    int empid;
    String empname;
    int phone;
}
class Senior extends Programmer{
    int year_of_experience;
    void display(){
        System.out.println("Employee id : "+empid+"\nEmployee name : "+empname+"\nPhone : "+phone+"\nYear of experience : "+year_of_experience);
}

    }
    
class Intern extends Programmer{
    int no_of_projects;
    void display(){
        System.out.println("Employee id : "+empid+"\nEmployee name : "+empname+"\nPhone : "+phone+"\nNo of projects : "+no_of_projects);
}

    }
     

class HierarchicalInheritance
{
    
    public static void main(String [] args){
        Senior s1= new Senior();
        s1.empid=1;
        s1.empname="Srinithi";
        s1.phone=1234056789;
        s1.display();
        Intern i1=new Intern();
        i1.empid=2;
        i1.empname="Dhinesh";
        i1.phone=98765473;
        i1.display();





    }
}