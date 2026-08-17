package com.itheima.wst.methodReference;

import com.itheima.wst.classDrmo.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class FunctionTest1 {
    public static void main(String[] args) {
        ArrayList<String> l1=new ArrayList<>();
        Collections.addAll(l1,"张三-13","李四-14","王五-15");

        List<Student> res= l1.stream()
                .map(Student::new)
                .collect(Collectors.toList());
        System.out.println(res);
    }
}
