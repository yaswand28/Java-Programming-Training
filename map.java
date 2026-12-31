import java.util.*;
public class map{
    public static void main(String[] args){
        Map<Integer, String> students = new HashMap<>();
        students.put(101,"abc");
        students.put(102,"xyz");
        students.put(103,"aaa");
        students.put(104,"bbb");

        System.out.println("Display all students records");
        for(Map.Entry<Integer, String> entry : students.entrySet()){
            System.out.println(entry.getKey() + " = " + entry.getValue());

        }
    }
} 
