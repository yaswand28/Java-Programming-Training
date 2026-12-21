class student1 {
    private int marks = 90;
    public void displayMarks(){
        System.out.println("Student mark:" + marks);
    }
    public static void main(String[] args) {
        student1 s1 = new student1();
        s1.displayMarks();
    }
}
