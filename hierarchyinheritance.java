class animal {
    void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog extends animal{
    void bark(){
        System.out.println("Dog is barking");
    }       
}
class Cat extends animal{
    void meow(){
        System.out.println("Cat is Meowing");
    }
}
public class hierarchyinheritance{
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        d.eat();
        d.bark();
        c.meow();
    }
}

