package org.example;

public class Pencil implements Writer {
    public Pencil(){
        System.out.println("Pencil contructor is running");
    }

    @Override
    public void write() {
        System.out.println("pencil is used");
    }
}
