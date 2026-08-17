package com.itheima.wst.methodReference;

import com.itheima.wst.classDrmo.Student;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.Function;

public class FunctionTest2 {
    public static void main(String[] args) {
        ArrayList<Student> l1 = new ArrayList<>();
        Collections.addAll(l1, new Student("张三", 13), new Student("李四", 14), new Student("王五", 15));
        System.out.println(l1);

        //匿名内部类写法
        /*String[] arr=l1.stream()
                .map(new Function<Student, String>() {
                    @Override
                    public String apply(Student student) {
                        return student.getName();
                    }
                })
                .toArray(String[]::new);*/

        //引用方法
        String[] arr = l1.stream()
                .map(Student::getName)          //引用类的成员方法
                .toArray(String[]::new);          //引用数组的构造方法
        System.out.println(Arrays.toString(arr));
    }
}
