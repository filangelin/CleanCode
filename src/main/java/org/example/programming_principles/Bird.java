package org.example.programming_principles;

abstract class Bird {
}

abstract class FlyingBird extends Bird {
    public void fly() {
        System.out.println("Птица летит");
    }
}

class Penguin extends Bird {
}