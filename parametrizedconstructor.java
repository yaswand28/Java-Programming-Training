class ssstudent {
    String name;
    int age;
    ssstudent (String n,int a){
        name = n;
        age = a;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args) {
        ssstudent s1 = new ssstudent("ABC",30);
        ssstudent s2 = new ssstudent("DEF", 20);
        s1.display();
        s2.display();
    }
}


