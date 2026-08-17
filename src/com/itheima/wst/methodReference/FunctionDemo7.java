package com.itheima.wst.methodReference;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;

public class FunctionDemo7 {
    public static void main(String[] args) {
        ArrayList<String> l1=new ArrayList<>();
        Collections.addAll(l1,"asd","asfg","girjog","gdoil");

        //匿名内部类
        l1.stream()
                .map(new Function<String, String>() {
                    @Override
                    public String apply(String s) {
                        return s.toUpperCase();
                    }
                })
                .forEach(s-> System.out.print(s+" "));
        System.out.println();

        //使用类名引用成员方法
        /*
        此处的toUpperCase无参数，不符合方法引用的条件，为什么可以呢？

         */
        l1.stream()
                .map(String::toUpperCase)
                .forEach(s-> System.out.print(s+" "));
        System.out.println();


    }
}
