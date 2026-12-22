class Animal{
    void sound(){
        System.out.println("Animal makes Sound.");
    }
}

class Dog extends Animal{
    void sound(){
        System.out.println("Dog is barking.");
    }
}

public class overriding {
    public static void main(String[] args) {
        Animal obj1 = new Animal();
        Animal obj2 = new Dog();
        obj1.sound();
        obj2.sound();
    }
}
