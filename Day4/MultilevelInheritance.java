class Animal{
    int no_of_legs;
    static void can_walk(boolean b){
        if(b){
            System.out.println("it can walk");
        }
        else{
            System.out.println("it cannot walk");
        }

    }
}
class Mammal extends Animal{
    String species_name;
    String food_habbit;
    void display(){
        System.out.println("No of legs :"+no_of_legs+"\nSpecies name : "+species_name+"\nFood habbit : "+food_habbit);
    }
    
}
class Dog extends Mammal{
    String name;
    String breed;
    String colour;
    void display(){
        System.out.println("Name : "+name+"\nBreed : "+breed+"\nColour : "+colour+"\nNo of legs :"+no_of_legs);
    }
}

class MultilevelInheritance{
    public static void main(String [] args){
        Mammal m1= new Mammal();
        m1.no_of_legs=4;
        m1.can_walk(true);
        m1.species_name="Panthera leo";
        m1.food_habbit="Carnivorous";
        m1.display();
        Dog d1=new Dog();
        d1.no_of_legs=4;
        d1.name="Shadow";
        d1.breed="Golden retriever";
        d1.colour="Brown";
        d1.display();

    }
}