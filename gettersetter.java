class gettersetter {
    private String name;
    private int marks;

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
     public void setMarks(int marks){
        if (marks > 0 && marks <= 100){
            this.marks = marks;
        }else{
            System.out.println("Invalid Marks");
        }
    }
    public int getMarks(){
        return marks;
    }
    public static void main(String[] args) {
        gettersetter s1 = new gettersetter();
        s1.setName("Doomsday Surya");
        s1.setMarks(69);
        System.out.println(s1.getName());
        System.out.println (s1.getMarks());
    }
}

