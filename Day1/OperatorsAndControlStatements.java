package Day1;

class OperatorsAndControlStatements{
    public static void main(String[] args) {

    // Topic 5: arithmetic operators

    int a= 100;
    int b= 5;
    System.out.println("ARITHMETIC OPERATORS\n\n");
    System.out.println("a: "+a);
    System.out.println("b: "+b);
    System.out.println("a+b: "+(a+b));
    System.out.println("a-b: "+(a-b));
    System.out.println("a*b: "+(a*b));
    System.out.println("a/b: "+(a/b));
    System.out.println("a%b: "+(a%b));
    System.out.println("a++: "+(a++));
    System.out.println("a--: "+(a--));

    // Topic 6: relational operators
    System.out.println("\n\nRELATIONAL OPERATORS\n\n ");
    System.out.println("a==b: "+(a==b));
    System.out.println("a!=b: "+(a!=b));
    System.out.println("a>b: "+(a>b));
    System.out.println("a<b: "+(a<b));
    System.out.println("a>=b: "+(a>=b));
    System.out.println("a<=b: "+(a<=b));

    //Topic 7: logical operators
    System.out.println("\n\nLOGICAL OPERATORS\n\n");
    boolean c=true;
    boolean d=false;
    System.out.println("c&&d: "+(c&&d));
    System.out.println("c||d: "+(c||d));
    System.out.println("!c: "+(!c));

    //control statement
    //if statement 
    System.out.println("\n\nIF STATEMENT - voting eligibility\n\n");
    int age=21;
    if (age>=18){
        System.out.println("Eligible to vote");
    }

    //if-else statement
    System.out.println("\n\n IF-ELSE STATEMENT - odd or even\n\n");
    int num= 23;
    if(num%2==0){
        System.out.println("Even");
    }
    else{
        System.out.println("Odd");
    }

    //else-if laddeer
    System.out.println("\n\n ELSE-IF LADDER - grade\n\n");
    int mark=86;

    if(mark>=90 && mark<=100){
        System.out.println("grade: A");
    }
    else if(mark>=80 && mark<=89){
        System.out.println("grade: B");
    }
    else if(mark>=70 && mark<=79){
        System.out.println("grade: C");
    }
    else if(mark>=0 && mark<70){
        System.out.println("Fail");
    }
    else{
        System.out.println("Invalid mark");
    }

    //Nested if
    System.out.println("\n\nNESTED IF - voting with citizenship\n\n");
    int voter_age=18;

    boolean citizen=true;

    if (voter_age>=18){
        if(citizen){
            System.out.println("VOTE");
        }
        else{
            System.out.println("Not eligible - citizenship required");
        }
    }
    else{
        System.out.println("Not eligible - age requirement");
    }

    //for loop
    System.out.println("\n\nFOR LOOP- 1 to 10 even only\n\n");
    for(int i=0;i<=10;i+=2){
        System.out.println(i+" ");
    }

    //while loop
    System.out.println("\n\nWHILE LOOP - N to 1\n\n");
    int N=10;
    while(N>=1){
        System.out.println(N);
        N--;
    }

    //do-while loop
    System.out.println("\n\nDO-WHILE LOOP- two table\n\n");
    int L=1;
    do {
        System.out.println("2*"+L+"="+(2*L));
        L++;
    } while (L<=10);

    //continue statement
    System.out.println("\n\nCONTINUE STATEMENT\n\n");
    for (int h=0;h<=10;h++){

        if(h%2==0){
            continue;
        }
        System.out.println(h);

    }

    //break
    System.out.println("\n\nBREAK STATEMENT\n\n");
    int o=0;
    while(o<10)
    {
        if(o==5){
            break;
        }
        System.out.println(o);
        o++;
    }

    }
}
