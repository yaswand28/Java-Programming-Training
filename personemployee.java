interface student{
    void study();
}
interface employee{
    void work();
}
class person implements student,employee{
    String name;
    person(String name){
        this.name=name;
    }
    public void study(){
        System.out.println(name+" is studing");
    }
    public void work(){
        System.out.println(name+" is working");
    }
}
public class personemployee {
    public static void main(String[] args){
        person p=new person("Ravi");
        p.study();
        System.out.println();
        p.work();
    }
}