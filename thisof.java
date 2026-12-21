class Studentthisof {
    String name = "ABC";
    void display(){
        System.out.println(name);
    }
    void show(Studentthisof s){
        s.display();
    }
    void callDisplay(){
        show(this);
    }
    public static void main(String[] args){
        Studentthisof s1 = new Studentthisof();
        s1.display();
    }
}
