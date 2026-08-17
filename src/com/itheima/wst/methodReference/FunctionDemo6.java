package com.itheima.wst.methodReference;

import com.itheima.wst.classDrmo.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FunctionDemo6 {
    public static void main(String[] args) {
        //引用构造方法
        ArrayList<String> l1=new ArrayList<>();
        Collections.addAll(l1,"张三-12","王五-14","李四-15");

        //匿名内部类
        /*List<Student> res= l1.stream()
                .map(new Function<String, Student>() {
                    @Override
                    public Student apply(String s) {
                        return new Student(s.split("-")[0],Integer.parseInt(s.split("-")[1]) );
                    }
                })
                .collect(Collectors.toList());*/

        //引用构造方法
        List<Student> res=l1.stream()
                        .map(Student::new)           //根据需求使用原有或者新建一个构造方法
                                .collect(Collectors.toList());

        System.out.println(res);
    }
}
