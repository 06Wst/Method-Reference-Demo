package com.itheima.wst.methodReference;

import com.itheima.wst.classDrmo.Student;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.Function;

public class FunctionTest3 {
    public static void main(String[] args) {
        ArrayList<Student> l1 = new ArrayList<>();
        Collections.addAll(l1, new Student("张三", 13), new Student("李四", 14), new Student("王五", 15));

        String[] arr=l1.stream()
                .map(new Function<Student, String>() {
                    @Override
                    public String apply(Student student) {
                        return student.getName()+"-"+student.getAge();
                    }
                })
                .toArray(String[]::new);
        System.out.println(Arrays.toString(arr));
    }
}
