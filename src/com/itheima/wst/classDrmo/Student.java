package com.itheima.wst.classDrmo;

public class Student {
    String name;
    int age;
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Student(String s){
        this.name=s.split("-")[0];
        this.age=Integer.parseInt(s.split("-")[1]);
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
