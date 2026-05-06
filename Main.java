//Main.java

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
       ArrayList<Animal> animals = new ArrayList<> ();
       
       animals.add(new Animal());
       animals.add(new Dog());
       animals.add(new Cat());

       for(Animal a : animals) {
        a.makeSound();
       }
    }
}

//Animal.java

public class Animal {
    public void makeSound() {
        System.out.println("Generic Animal Sound");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("");
    }
}

class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("");
    }
}
