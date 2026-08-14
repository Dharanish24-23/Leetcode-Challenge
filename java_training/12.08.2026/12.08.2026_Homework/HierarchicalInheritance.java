package day4;

class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {

    void meow() {
        System.out.println("Cat meows");
    }
}

class Cow extends Animal {

    void moo() {
        System.out.println("Cow moos");
    }
}

public class HierarchicalInheritance {

    public static void main(String[] args) {

        Dog dog = new Dog();
        Cat cat = new Cat();
        Cow cow = new Cow();

        System.out.println("Dog:");
        dog.eat();
        dog.bark();

        System.out.println("\nCat:");
        cat.eat();
        cat.meow();

        System.out.println("\nCow:");
        cow.eat();
        cow.moo();
    }
}