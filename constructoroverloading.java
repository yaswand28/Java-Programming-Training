class studentss {
    String name;
    int age;
    String department;
    studentss(){
        name = "Unknown";
        age = 0;
        department = "Not Assign";
    }
    studentss(String n){
        name = n;
        age = 20;
        department = "CS";
    }
    studentss (String n,int a){
        name = n;
        age = a;
        department = "AI-DS";
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(department);
    }
    public static void main(String[] args) {
        studentss s1 = new studentss();
        studentss s2 = new studentss("Surya");
        studentss s3 = new studentss("Surya",9);
        s1.display();
        s2.display();
        s3.display();
    }
}
