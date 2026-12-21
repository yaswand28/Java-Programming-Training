class sstudent {
    String name;
    int age;
    sstudent (){
        name = "ABC";
        age = 30;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args) {
        sstudent s1 = new sstudent();
        s1.display();
    }
}

