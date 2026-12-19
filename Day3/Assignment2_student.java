class Student{
    int rollno;
    String name;
    int age;
    float cgpa;

    Student(int rollno,String name, int age, float cgpa)
    {
        this.rollno=rollno;
        this.name=name;
        this.age=age;
        this.cgpa=cgpa;
    }
    void display_details(){
        System.out.println("STUDENT DETAILS");
        System.out.println("Rollno : "+rollno);
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
        System.out.println("CGPA : "+cgpa);

    }

}
class Assignment2_student{
    public static void main(String [] args){
        Student s1=new Student(01,"Anu",18,7.5f);
        Student s2=new Student(02,"Bavana",17,8.5f);
        Student s3=new Student(03,"Srinithi",18,8.5f);
        s1.display_details();
        s2.display_details();
        s3.display_details();

    }
}