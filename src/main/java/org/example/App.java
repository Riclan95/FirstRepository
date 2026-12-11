package org.example;


import HomeWork_M1.Immutable_Class;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class App
{
    public static void main(String[] args) {
        Animal a = new Dog();
    }


}

class Animal {
    public void sound() {
        System.out.println("Animal");
    }
}

class Dog extends Animal {
    public void sound() {
        System.out.println("Dog");
    }
    public void sound(int times) {
        System.out.println("Dog " + times);
    }
}