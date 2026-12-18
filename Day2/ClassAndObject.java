public class ClassAndObject {
    static class student{
        int rollno;
        String name;
        String dept;
        float cgpa;
        String grade;

        void details(){
            System.out.println("\n\nSTUDENT DETAILS\n\n");
            System.out.println("Rollno : "+rollno);
            System.out.println("Name : "+name);
            System.out.println("Department : "+dept);
            System.out.println("CGPA : "+cgpa);
            System.out.println("Grade : "+grade);

        }

    }
    public static void main(String[] args) {
        student s1= new student();
        s1.name="Anu";
        s1.rollno=01;
        s1.dept="AIDS";
        s1.grade="A";
        s1.cgpa=9.5f;

        s1.details();
        
    }
}
