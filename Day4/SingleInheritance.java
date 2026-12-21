class Person{
    int id;
    String name;
    int age;

    void display(){
        System.out.println("id : "+id+"\nName : "+name+"\nAge : "+age);
    }

}
class Dancer extends Person{
    String dancetype;

}

class SingleInheritance{
    public static void main(String [] args){
        Dancer d1=new Dancer();
        d1.id=1;
        d1.name="Anu";
        d1.age=16;
        d1.display();
        

    }
}