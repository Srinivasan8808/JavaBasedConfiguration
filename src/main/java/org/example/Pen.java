package org.example;

public class Pen implements Writer{
    public Pen(){
        System.out.println("Pen constructor is running");
    }

    @Override
    public void write() {
        System.out.println("pen is used");
    }
}
