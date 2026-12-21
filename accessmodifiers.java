class EMployee {
    private int salary = 30000;
    int age = 20;
    protected String dept = "IT";
    public String name = "xyz";
    public void displayDetails(){
        System.out.println(salary);
        System.out.println(age);
        System.out.println(dept);
        System.out.println(name);
    }
    public static void main(String[] args) {
        EMployee e = new EMployee();
        e.displayDetails();
        System.out.println("Name:" + e.name);
        System.out.println("Age:" + e.age);
        System.out.println("Department:" + e.dept);
    }
}
