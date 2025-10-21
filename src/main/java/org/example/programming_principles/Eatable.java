package org.example.programming_principles;

interface Worker {
    void work();
}

interface Eater {
    void eat();
}


class Programmer implements Worker {
    @Override
    public void work() {
        System.out.println("Программист пишет код");
    }
}

