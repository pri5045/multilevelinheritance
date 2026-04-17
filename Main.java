// Base class
class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

// Intermediate class
class Mammal extends Animal {
    void walk() {
        System.out.println("Mammal is walking");
    }
}

// Derived class
class Dog extends Mammal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();

        // Methods from all levels
        d.eat();   // from Animal
        d.walk();  // from Mammal
        d.bark();  // from Dog
    }
}
