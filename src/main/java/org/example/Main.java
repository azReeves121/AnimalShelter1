package org.example;

public class Main {
    public static void main(String[] args) {
        FIFOSystemManager fifo = new FIFOSystemManager();

        fifo.enqueue(new Dog("Rex"));
        fifo.enqueue(new Cat("Milo"));
        fifo.enqueue(new Dog("Buddy"));
        fifo.enqueue(new Cat("Luna"));

        System.out.println(fifo.dequeueAny().getName());
        System.out.println(fifo.dequeueCat().getName());
        System.out.println(fifo.dequeueDog().getName());
    }
}
