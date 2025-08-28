package org.example;


public class Student {
    private Writer writer;

    public int getRno() {
        return rno;
    }

    public void setRno(int rno) {
        this.rno = rno;
    }

    public Writer getWriter() {
        return writer;
    }

    public void setWriter(Writer writer) {
        this.writer = writer;
    }

    private int rno;
    public void show(){
        System.out.println("Project works perfectly");
    }
    public void writeExam(){
        writer.write();
    }
    public Student(){
        System.out.println("Student constructor is craeted");
    }
}
