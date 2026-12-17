public class methodpractice1 {
    String name;
    int rollno;
    int mark;
    void displayName(){
        System.out.println("Student Name: " + name);
    }
    void displayrollno(){
        System.out.println("Roll no: " + rollno);
    }
    void displaymark(){
        System.out.println("Mark :" + mark);
    }
            public static void main(String[] args) {
                methodpractice1 s1 = new methodpractice1();
                s1.name = "Doomsday Surya";
                s1.displayName();
                s1.rollno = 103;
                s1.displayrollno();
                s1.mark = 75;
                s1.displaymark();
        }
}
