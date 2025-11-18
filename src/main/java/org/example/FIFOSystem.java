package org.example;





import java.util.LinkedList;

abstract class FIFOSystem {
    private int order;
    protected String name;

    public FIFOSystem(String name) {
        this.name = name;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public int getOrder() {
        return order;
    }

    public boolean isOlderThan(FIFOSystem other) {
        return this.order < other.order;
    }

    public String getName() {
        return name;
    }
}

class Dog extends FIFOSystem {
    public Dog(String name) {
        super(name);
    }
}

class Cat extends FIFOSystem {
    public Cat(String name) {
        super(name);
    }
}

// The shelter logic still lives here
class FIFOSystemManager {
    private LinkedList<Dog> dogs = new LinkedList<>();
    private LinkedList<Cat> cats = new LinkedList<>();
    private int order = 0;

    public void enqueue(FIFOSystem animal) {
        animal.setOrder(order++);

        if (animal instanceof Dog) {
            dogs.addLast((Dog) animal);
        } else if (animal instanceof Cat) {
            cats.addLast((Cat) animal);
        }
    }

    public FIFOSystem dequeueAny() {
        if (dogs.isEmpty()) return dequeueCat();
        if (cats.isEmpty()) return dequeueDog();

        Dog oldestDog = dogs.peek();
        Cat oldestCat = cats.peek();

        if (oldestDog.isOlderThan(oldestCat)) {
            return dequeueDog();
        } else {
            return dequeueCat();
        }
    }

    public Dog dequeueDog() {
        return dogs.isEmpty() ? null : dogs.poll();
    }

    public Cat dequeueCat() {
        return cats.isEmpty() ? null : cats.poll();
    }
}
